#!/usr/bin/env python3
"""从游戏内容 JSON、语言文件与 StatusEffects 提取生成全模组编号 ID 与中文语义速查总表。"""

from __future__ import annotations

import json
import pathlib
import re

ROOT = pathlib.Path(__file__).resolve().parents[2]
CONTENT_DIR = ROOT / "src" / "main" / "resources" / "content"
LANG_DIR = ROOT / "src" / "main" / "lang" / "zh_cn"
STATUS_EFFECTS_FILE = ROOT / "src" / "main" / "java" / "net" / "yvanchuxiuzhen" / "system" / "combat" / "api" / "StatusEffects.java"
OUT_FILE = ROOT / "docs" / "reference" / "id-dictionary.md"


def escape_cell(text: object) -> str:
    if text is None:
        return "—"
    s = str(text).replace("\r", " ").replace("\n", " ").replace("|", "\\|").strip()
    return s if s else "—"


def load_zh_lang() -> dict[str, str]:
    merged: dict[str, str] = {}
    for path in sorted(LANG_DIR.glob("*.json")):
        merged.update(json.loads(path.read_text("utf-8")))
    return merged


def load_status_effect_constants() -> dict[str, str]:
    text = STATUS_EFFECTS_FILE.read_text("utf-8")
    return {
        m.group(2): m.group(1)
        for m in re.finditer(r'public static final String (\w+)\s*=\s*"([^"]+)";', text)
    }


def strip_ns(raw_id: str) -> str:
    return raw_id.split(":", 1)[1] if ":" in raw_id else raw_id


def lookup_item_name(lang: dict[str, str], raw_id: str) -> str:
    path = strip_ns(raw_id)
    for prefix in ("item.yvanchuxiuzhen.", "block.yvanchuxiuzhen."):
        name = lang.get(prefix + path)
        if name:
            return name
    return "—"


def lookup_effect_name(lang: dict[str, str], raw_id: str) -> str:
    path = strip_ns(raw_id)
    if ":" not in raw_id or raw_id.startswith("yvanchuxiuzhen:"):
        return lang.get(f"effect.yvanchuxiuzhen.{path}") or lang.get(f"effect.minecraft.{path}") or path
    return raw_id


def format_effects_section(lang: dict[str, str], constants: dict[str, str]) -> list[str]:
    rows = []
    for path in sorted(CONTENT_DIR.glob("*/effects.json")):
        sys_name = path.parent.name
        for entry in json.loads(path.read_text("utf-8")):
            eid = entry["id"]
            const_name = f"`StatusEffects.{constants[eid]}`" if eid in constants else "—"
            zh_name = lang.get(f"effect.yvanchuxiuzhen.{eid}", "—")
            desc = lang.get(f"effect.yvanchuxiuzhen.{eid}.description", "—")
            rows.append((eid, const_name, zh_name, entry.get("category", "—"), sys_name, str(entry.get("color", "—")), desc))
    rows.sort(key=lambda r: r[0])
    lines = [
        f"## 1. 状态效果与毒药（共 {len(rows)} 项）",
        "",
        "来源：`src/main/resources/content/*/effects.json` 与 `StatusEffects.java`。",
        "",
        "| 效果 ID | Java 语义常量 | 中文名称 | 分类 | 所属系统 | 颜色值 | 效果说明 |",
        "| --- | --- | --- | --- | --- | --- | --- |",
    ]
    for r in rows:
        lines.append(f"| `{escape_cell(r[0])}` | {r[1]} | {escape_cell(r[2])} | {escape_cell(r[3])} | `{escape_cell(r[4])}` | {escape_cell(r[5])} | {escape_cell(r[6])} |")
    lines.append("")
    return lines


def format_materials_section(lang: dict[str, str]) -> list[str]:
    defs = json.loads((CONTENT_DIR / "material" / "definitions.json").read_text("utf-8"))
    lines = [
        f"## 2. 炼器与炼丹材料（共 {len(defs)} 项）",
        "",
        "来源：`src/main/resources/content/material/definitions.json`。",
        "",
        "| 物品 ID | 中文名称 | 附加属性明细 | 特殊效果 / 附魔明细 |",
        "| --- | --- | --- | --- |",
    ]
    for entry in defs:
        item_id = entry["item_id"]
        zh_name = lookup_item_name(lang, item_id)
        attrs = ", ".join(f"{a['name']}:{a['value']}" for a in entry.get("attribute_entries", []))
        specs = ", ".join(
            f"{strip_ns(s['name']) if s.get('namespace', 'yvanchuxiuzhen') == 'yvanchuxiuzhen' else s.get('namespace') + ':' + s['name']}:{s['value']}"
            for s in entry.get("special_effect_entries", [])
        )
        lines.append(f"| `{escape_cell(item_id)}` | {escape_cell(zh_name)} | {escape_cell(attrs)} | {escape_cell(specs)} |")
    lines.append("")
    return lines


def format_fulu_section(lang: dict[str, str]) -> list[str]:
    items = json.loads((CONTENT_DIR / "fulu" / "items.json").read_text("utf-8"))
    recipes = json.loads((CONTENT_DIR / "fulu" / "drawing_recipes.json").read_text("utf-8"))
    lines = [
        f"## 3. 符箓道具与画符配方（道具 {len(items)} 项，画符配方 {len(recipes)} 项）",
        "",
        "来源：`src/main/resources/content/fulu/items.json` 与 `drawing_recipes.json`。",
        "",
        "### 3.1 符箓系统道具表",
        "",
        "| 物品 ID | 中文名称 | 工厂标识 | 说明 / Tooltip |",
        "| --- | --- | --- | --- |",
    ]
    for entry in items:
        iid = entry["id"]
        zh_name = lookup_item_name(lang, iid)
        factory = entry.get("factory", "—")
        tip = "；".join(entry.get("tooltip", []))
        lines.append(f"| `{escape_cell(iid)}` | {escape_cell(zh_name)} | `{escape_cell(factory)}` | {escape_cell(tip)} |")
    lines.extend([
        "",
        "### 3.2 画符配方表",
        "",
        "| 成品 ID | 中文名称 | 头笔 (head) | 心笔 (core) | 灵墨消耗 (ink) |",
        "| --- | --- | --- | --- | --- |",
    ])
    for r in recipes:
        iid = r["item"]
        zh_name = lookup_item_name(lang, iid)
        lines.append(f"| `{escape_cell(iid)}` | {escape_cell(zh_name)} | {r['head']} | {r['core']} | {r['ink']} |")
    lines.append("")
    return lines


def format_equipment_section(lang: dict[str, str]) -> list[str]:
    items = json.loads((CONTENT_DIR / "equipment" / "items.json").read_text("utf-8"))
    armors = json.loads((CONTENT_DIR / "equipment" / "armor_materials.json").read_text("utf-8"))
    lines = [
        f"## 4. 法宝、武器与护甲（物品 {len(items)} 项，护甲材质 {len(armors)} 套）",
        "",
        "来源：`src/main/resources/content/equipment/items.json` 与 `armor_materials.json`。",
        "",
        "### 4.1 装备、武器与法宝物品表",
        "",
        "| 物品 ID | 中文名称 | 工厂类型 | 子类 / 护甲材质 | 排序 / 备注 |",
        "| --- | --- | --- | --- | --- |",
    ]
    for entry in items:
        iid = entry["id"]
        zh_name = lookup_item_name(lang, iid)
        factory = entry.get("factory", "—")
        sub = "—"
        if "armor" in entry:
            sub = f"{entry['armor'].get('material', '')} ({entry['armor'].get('slot', '')})"
        elif "tool" in entry:
            sub = entry["tool"].get("kind", "tool")
        tip = "；".join(entry.get("tooltip", []))
        note = f"order={entry.get('order', '—')}" + (f"；{tip}" if tip else "")
        lines.append(f"| `{escape_cell(iid)}` | {escape_cell(zh_name)} | `{escape_cell(factory)}` | {escape_cell(sub)} | {escape_cell(note)} |")
    lines.extend([
        "",
        "### 4.2 护甲材质表",
        "",
        "| 材质 ID | 防御 [头,胸,腿,脚] | 附魔度 | 韧性 | 击退抗性 | 贴图 / 动态 |",
        "| --- | --- | --- | --- | --- | --- |",
    ])
    for mat in armors:
        lines.append(
            f"| `{escape_cell(mat['id'])}` | `{mat.get('defense', [])}` | {mat.get('enchantability', '—')} | "
            f"{mat.get('toughness', '—')} | {mat.get('knockback', '—')} | `{escape_cell(mat.get('texture', '—'))}` ({'动态' if mat.get('animated') else '静态'}) |"
        )
    lines.append("")
    return lines


def format_herbs_section(lang: dict[str, str]) -> list[str]:
    herbs = json.loads((CONTENT_DIR / "liandan" / "herbs.json").read_text("utf-8"))
    lines = [
        f"## 5. 灵草药材（共 {len(herbs)} 项）",
        "",
        "来源：`src/main/resources/content/liandan/herbs.json`（方块形态药材自动回退 `block.yvanchuxiuzhen.*` 名称）。",
        "",
        "| 物品 / 方块 ID | 中文名称 | 药性效果明细 |",
        "| --- | --- | --- |",
    ]
    for h in herbs:
        iid = h["item_id"]
        zh_name = lookup_item_name(lang, iid)
        effs = "；".join(
            f"{lookup_effect_name(lang, e['name'])}(`{strip_ns(e['name'])}`: 等级{e.get('level_op', '')}{e.get('level', '')}, 时长{e.get('time_op', '')}{e.get('time', '')})"
            for e in h.get("effects", [])
        )
        lines.append(f"| `{escape_cell(iid)}` | {escape_cell(zh_name)} | {escape_cell(effs)} |")
    lines.append("")
    return lines


def format_entities_section(lang: dict[str, str]) -> list[str]:
    rows = []
    for path in sorted(CONTENT_DIR.glob("*/entities.json")):
        sys_name = path.parent.name
        for entry in json.loads(path.read_text("utf-8")):
            eid = entry["id"]
            zh_name = lang.get(f"entity.yvanchuxiuzhen.{eid}", "—")
            hitbox = f"{entry.get('width', '?')}×{entry.get('height', '?')}"
            rows.append((eid, zh_name, entry.get("category", "—"), sys_name, hitbox))
    rows.sort(key=lambda r: (r[3] != "creature", r[0]))
    lines = [
        f"## 6. 妖兽、鬼怪与模组实体（共 {len(rows)} 项，含 `creature` 妖兽/鬼怪及各系统功能实体）",
        "",
        "来源：`src/main/resources/content/*/entities.json`。",
        "",
        "| 实体 ID | 中文名称 | 原版实体分类 | 所属系统 | 碰撞箱 (宽×高) |",
        "| --- | --- | --- | --- | --- |",
    ]
    for r in rows:
        lines.append(f"| `{escape_cell(r[0])}` | {escape_cell(r[1])} | {escape_cell(r[2])} | `{escape_cell(r[3])}` | {escape_cell(r[4])} |")
    lines.append("")
    return lines


def format_techniques_section() -> list[str]:
    techs = json.loads((CONTENT_DIR / "gongfa" / "techniques.json").read_text("utf-8"))
    lines = [
        f"## 7. 功法典籍（共 {len(techs)} 项）",
        "",
        "来源：`src/main/resources/content/gongfa/techniques.json`。",
        "",
        "| 表号 (list) | 签号 (roll) | 功法名称 | 品阶 / 体质要求 | 绑定物品 ID | 简介 |",
        "| --- | --- | --- | --- | --- | --- |",
    ]
    for t in techs:
        req = f"{t.get('grade_text', '—')} / {t.get('body', '无')}"
        lines.append(
            f"| {t.get('list', '—')} | {t.get('roll', '—')} | {escape_cell(t.get('name', '—'))} | "
            f"{escape_cell(req)} | `{escape_cell(t.get('item', '—'))}` | {escape_cell(t.get('intro', '—'))} |"
        )
    lines.append("")
    return lines


def format_dungeons_section(lang: dict[str, str]) -> list[str]:
    dungeons = json.loads((CONTENT_DIR / "dungeon" / "dungeons.json").read_text("utf-8"))
    lines = [
        f"## 8. 副本秘境（共 {len(dungeons)} 项）",
        "",
        "来源：`src/main/resources/content/dungeon/dungeons.json`。",
        "",
        "| 副本 ID | 副本名称 | 时限 (秒) | 奖励条目数 | 代表奖励物 |",
        "| --- | --- | --- | --- | --- |",
    ]
    for d in dungeons:
        rewards = d.get("rewards", [])
        sample = []
        seen = set()
        for r in rewards:
            custom = r.get("custom_name") or lookup_item_name(lang, r.get("item_id", ""))
            label = f"{custom}×{r.get('count', 1)}"
            if label not in seen:
                seen.add(label)
                sample.append(label)
            if len(sample) >= 4:
                break
        lines.append(
            f"| `{escape_cell(d.get('id', '—'))}` | {escape_cell(d.get('name', '—'))} | {d.get('time_limit', '—')} | "
            f"{len(rewards)} | {escape_cell('、'.join(sample))} |"
        )
    lines.append("")
    return lines


def format_shops_section() -> list[str]:
    shops = json.loads((CONTENT_DIR / "economy" / "shop_catalogs.json").read_text("utf-8"))
    lines = [
        f"## 9. 商店名录（共 {len(shops)} 项）",
        "",
        "来源：`src/main/resources/content/economy/shop_catalogs.json`。",
        "",
        "| 商铺 ID | 商铺名称 | 店主名称 | 商品数 | 货币类型 | 商铺简介 |",
        "| --- | --- | --- | --- | --- | --- |",
    ]
    for s in shops:
        info = s.get("info", {})
        products = s.get("products", [])
        currencies = sorted({p.get("currency", "—") for p in products if p.get("currency")})
        lines.append(
            f"| `{escape_cell(s.get('id', '—'))}` | {escape_cell(info.get('store_name', '—'))} | "
            f"{escape_cell(info.get('owner_name', '—'))} | {len(products)} | {escape_cell('、'.join(currencies))} | {escape_cell(info.get('description', '—'))} |"
        )
    lines.append("")
    return lines


def main() -> None:
    lang = load_zh_lang()
    constants = load_status_effect_constants()
    out = [
        "---",
        "topic: id-dictionary",
        "role: data",
        "status: current",
        "updated: 2026-11-28",
        "---",
        "",
        "# 全模组编号 ID 与中文语义速查总表",
        "",
        "本表由 `python -B -X utf8 tools/docs/build_id_dictionary.py` 从 `src/main/resources/content/`、`src/main/lang/zh_cn/` 与 [StatusEffects](../../src/main/java/net/yvanchuxiuzhen/system/combat/api/StatusEffects.java) 自动提取生成。为保证贴图、模型与结构兼容，注册 ID 本身维持编号命名不变，代码侧统一通过语义常量与本速查表查阅对应含义。",
        "",
    ]
    out.extend(format_effects_section(lang, constants))
    out.extend(format_materials_section(lang))
    out.extend(format_fulu_section(lang))
    out.extend(format_equipment_section(lang))
    out.extend(format_herbs_section(lang))
    out.extend(format_entities_section(lang))
    out.extend(format_techniques_section())
    out.extend(format_dungeons_section(lang))
    out.extend(format_shops_section())
    OUT_FILE.parent.mkdir(parents=True, exist_ok=True)
    OUT_FILE.write_text("\n".join(out), encoding="utf-8", newline="\n")
    print(f"Wrote {OUT_FILE.relative_to(ROOT).as_posix()} ({len(out)} lines)")


if __name__ == "__main__":
    main()
