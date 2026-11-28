#!/usr/bin/env python3
"""将 content/*/blocks.json 的 1.18.2 material 与 fallback_drop 一次性升级为 1.21.1 原生属性并生成标准 data/yvanchuxiuzhen/loot_table/blocks/*.json。"""

from __future__ import annotations

import json
import pathlib

ROOT = pathlib.Path(__file__).resolve().parents[2]
CONTENT_DIR = ROOT / "src" / "main" / "resources" / "content"
LOOT_DIR = ROOT / "src" / "main" / "resources" / "data" / "yvanchuxiuzhen" / "loot_table" / "blocks"

# 1.18.2 Material -> (map_color, ignited_by_lava, replaceable, push_reaction)
MATERIALS = {
    "WOOD": ("WOOD", True, False, "NORMAL"),
    "PLANT": ("PLANT", False, False, "DESTROY"),
    "STONE": ("STONE", False, False, "NORMAL"),
    "GLASS": ("NONE", False, False, "NORMAL"),
    "METAL": ("METAL", False, False, "NORMAL"),
    "LEAVES": ("PLANT", True, False, "DESTROY"),
    "FIRE": ("NONE", False, True, "DESTROY"),
    "CLAY": ("CLAY", False, False, "NORMAL"),
    "DIRT": ("DIRT", False, False, "NORMAL"),
    "REPLACEABLE_WATER_PLANT": ("WATER", False, True, "DESTROY"),
    "REPLACEABLE_PLANT": ("PLANT", False, True, "DESTROY"),
    "TOP_SNOW": ("SNOW", False, True, "DESTROY"),
    "WOOL": ("WOOL", True, False, "NORMAL"),
}

FACTORY_REPLACEMENTS = {
    "economy:spirit_stone_ore": "block",
    "material:ore_with_fallback": "block",
    "plant:fallback_block": "block",
    "plant:fallback_flower": "flower",
    "plant:fallback_double": "double_plant",
    "plant:fallback_leaves": "plant:fruit_tree_leaves",
    "plant:air_fallback_leaves": "plant:fruit_tree_leaves",
    "plant:fallback_waterlogged": "block",
    "plant:chongshicao": "flower",
}


def resolve_item_id(block_id: str, raw_item: str) -> str:
    if raw_item == "self":
        return f"yvanchuxiuzhen:{block_id}"
    return raw_item if ":" in raw_item else f"yvanchuxiuzhen:{raw_item}"


def build_loot_table(block_id: str, drop: dict, double_slab: bool, drop_lower: bool) -> dict:
    item_id = resolve_item_id(block_id, drop["item"])
    count = int(drop.get("count", 1))
    if item_id == "minecraft:air":
        return {"type": "minecraft:block", "pools": []}
    if double_slab:
        return {
            "type": "minecraft:block",
            "pools": [
                {
                    "rolls": 1.0,
                    "bonus_rolls": 0.0,
                    "entries": [
                        {
                            "type": "minecraft:item",
                            "name": item_id,
                            "functions": [
                                {
                                    "function": "minecraft:set_count",
                                    "count": 2.0,
                                    "add": False,
                                    "conditions": [
                                        {
                                            "condition": "minecraft:block_state_property",
                                            "block": f"yvanchuxiuzhen:{block_id}",
                                            "properties": {"type": "double"},
                                        }
                                    ],
                                },
                                {"function": "minecraft:explosion_decay"},
                            ],
                        }
                    ],
                }
            ],
        }
    conditions = [{"condition": "minecraft:survives_explosion"}]
    if drop_lower:
        conditions.append(
            {
                "condition": "minecraft:block_state_property",
                "block": f"yvanchuxiuzhen:{block_id}",
                "properties": {"half": "lower"},
            }
        )
    entry: dict = {"type": "minecraft:item", "name": item_id}
    if count != 1:
        entry["functions"] = [
            {"function": "minecraft:set_count", "count": float(count), "add": False}
        ]
    return {
        "type": "minecraft:block",
        "pools": [
            {
                "rolls": 1.0,
                "bonus_rolls": 0.0,
                "conditions": conditions,
                "entries": [entry],
            }
        ],
    }


def upgrade_row(row: dict) -> tuple[dict, dict | None]:
    block_id = row["id"]
    mat_name = row.pop("material")
    default_color, ignited, replaceable, default_push = MATERIALS[mat_name]

    factory = row["factory"]
    if factory in FACTORY_REPLACEMENTS:
        row["factory"] = FACTORY_REPLACEMENTS[factory]

    if "map_color" not in row:
        row["map_color"] = default_color
    if ignited:
        row["ignited_by_lava"] = True
    if replaceable:
        row["replaceable"] = True
    if "push_reaction" not in row and default_push != "NORMAL":
        row["push_reaction"] = default_push

    fallback = row.pop("fallback_drop", None)
    double_slab = bool(row.pop("double_slab_drops_two", False))
    drop_lower = bool(row.pop("drop_lower_only", False))

    lt_path = LOOT_DIR / f"{block_id}.json"
    loot_data = None
    if fallback is not None and not lt_path.exists():
        loot_data = build_loot_table(block_id, fallback, double_slab, drop_lower)

    # Preserve clean field order
    head_keys = ("id", "factory", "map_color", "sound", "ignited_by_lava", "replaceable")
    ordered = {k: row[k] for k in head_keys if k in row}
    for k, v in row.items():
        if k not in ordered:
            ordered[k] = v
    return ordered, loot_data


def main() -> None:
    LOOT_DIR.mkdir(parents=True, exist_ok=True)
    generated = 0
    preserved_existing = 0
    updated_files = 0
    total_blocks = 0

    for bf in sorted(CONTENT_DIR.glob("*/blocks.json")):
        rows = json.loads(bf.read_text("utf-8"))
        new_rows = []
        for row in rows:
            total_blocks += 1
            lt_exists = (LOOT_DIR / f"{row['id']}.json").exists()
            had_fallback = "fallback_drop" in row
            upgraded, loot_data = upgrade_row(row)
            new_rows.append(upgraded)
            if loot_data is not None:
                (LOOT_DIR / f"{upgraded['id']}.json").write_text(
                    json.dumps(loot_data, ensure_ascii=False, indent=2) + "\n",
                    encoding="utf-8",
                    newline="\n",
                )
                generated += 1
            elif had_fallback and lt_exists:
                preserved_existing += 1
        lines = ["["]
        for idx, r in enumerate(new_rows):
            comma = "," if idx + 1 < len(new_rows) else ""
            lines.append(json.dumps(r, ensure_ascii=False, separators=(",", ":")) + comma)
        lines.append("]")
        bf.write_text("\n".join(lines) + "\n", encoding="utf-8", newline="\n")
        updated_files += 1

    print(
        f"Upgraded {updated_files} blocks.json files ({total_blocks} blocks); "
        f"generated {generated} loot tables, preserved {preserved_existing} existing custom loot tables."
    )


if __name__ == "__main__":
    main()
