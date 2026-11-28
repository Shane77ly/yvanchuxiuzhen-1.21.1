---
topic: id-dictionary
role: data
status: current
updated: 2026-11-28
---

# 全模组编号 ID 与中文语义速查总表

本表由 `python -B -X utf8 tools/docs/build_id_dictionary.py` 从 `src/main/resources/content/`、`src/main/lang/zh_cn/` 与 [StatusEffects](../../src/main/java/net/yvanchuxiuzhen/system/combat/api/StatusEffects.java) 自动提取生成。为保证贴图、模型与结构兼容，注册 ID 本身维持编号命名不变，代码侧统一通过语义常量与本速查表查阅对应含义。

## 1. 状态效果与毒药（共 77 项）

来源：`src/main/resources/content/*/effects.json` 与 `StatusEffects.java`。

| 效果 ID | Java 语义常量 | 中文名称 | 分类 | 所属系统 | 颜色值 | 效果说明 |
| --- | --- | --- | --- | --- | --- | --- |
| `duyao_01` | `StatusEffects.POISON_DUANCHANG` | 断肠 | HARMFUL | `combat` | -10066432 | 每五秒钟受到（效果等级*4）点真实伤害。 |
| `duyao_02` | `StatusEffects.POISON_LUOCHA` | 罗刹 | HARMFUL | `combat` | -10092442 | 每十秒钟减少（效果等级*100）点精力值。 |
| `duyao_03` | `StatusEffects.POISON_LEIGONGTENG` | 雷公藤 | HARMFUL | `combat` | -6724096 | 【瞬时效果】瞬间受到（效果等级^2*3）点真实伤害。 |
| `duyao_04` | `StatusEffects.POISON_HEDINGHONG` | 鹤顶红 | HARMFUL | `combat` | -6750208 | 每十秒钟受到4点真实伤害，但每一级效果等级都会让间隔时间减少一秒。比如三级鹤顶红，就是每隔七秒造成4点真实伤害。 |
| `duyao_05` | `StatusEffects.POISON_ZHANGQI` | 瘴气 | HARMFUL | `combat` | -16751002 | 每二秒钟受到（效果等级*瘴气累积）点真实伤害。瘴气持续时间内，会清除掉很多正面效果，同时“瘴气累积”会随着时间越来越多，所以造成的真实伤害也会越来越大，不过简单的修炼就可以把体内淤积的瘴气清除掉。 |
| `duyao_06` | `StatusEffects.POISON_HANXIAOBANBUDIAN` | 含笑半步颠 | HARMFUL | `combat` | -10079488 | 每次走路就会爆体造成100点凋零伤害。（注：可以通过游泳、跳跃等方式避免） |
| `duyao_07` | `StatusEffects.POISON_YIRISANGMINGSAN` | 一日丧命散 | HARMFUL | `combat` | -10092442 | 效果持续时间内灵力会瞬间降低至1点，并且自然灵力恢复也会被限制，一日（1200秒）之后瞬间暴毙。如果药水效果持续时间不足一日，则不用担心暴毙的风险。 |
| `duyao_08` | `StatusEffects.POISON_PISHUANG` | 砒霜 | HARMFUL | `combat` | -11383728 | 每一秒都会受到（效果等级*2）点真实伤害。 |
| `duyao_09` | `StatusEffects.POISON_FANMUBIE` | 番木鳖 | HARMFUL | `combat` | -6724096 | 效果持续时间内，降低（效果等级*10）点生命上限。 |
| `duyao_10` | `StatusEffects.POISON_FENGDU` | 蜂毒 | HARMFUL | `combat` | -13421773 | 【瞬时效果】瞬间受到（效果等级*4）点真实伤害，并且3秒内无法移动，还会伴随1秒的颤抖。 |
| `duyao_11` | `StatusEffects.POISON_QINGTENG` | 青藤毒 | HARMFUL | `combat` | -16751053 | 每一秒都会受到（效果等级）点真实伤害，并流失（效果等级*10）点灵力。 |
| `duyao_12` | `StatusEffects.POISON_HANDU` | 寒毒 | HARMFUL | `combat` | -16764007 | 时不时会颤抖一下，并且会累积冷冻值。 |
| `duyao_13` | `StatusEffects.POISON_CHILIAN` | 赤炼毒 | HARMFUL | `combat` | -6750208 | 每二秒钟受到（效果等级*4）点真实伤害。 |
| `duyao_14` | `StatusEffects.POISON_LAODU` | 烙毒 | HARMFUL | `combat` | -6724096 | 每六十秒，受到（效果等级*20）点真实伤害。 |
| `duyao_15` | `StatusEffects.POISON_SHEWEN` | 蛇纹毒 | HARMFUL | `combat` | -10066330 | 每五秒钟，受到最大生命值的百分之（效果等级）点真实伤害。 |
| `duyao_16` | `StatusEffects.POISON_HUODU` | 火毒 | HARMFUL | `combat` | -10092442 | 受到的火属性攻击时，额外承受百分之（效果等级*10）的伤害量。 |
| `duyao_17` | `StatusEffects.POISON_BAOZI` | 孢子 | HARMFUL | `combat` | -16751053 | 每五秒钟，在以下列表中随机获得一种持续5秒的负面状态。列表：缓慢、中毒、霉运、发光、虚弱、失明、隐身 |
| `duyao_18` | `StatusEffects.POISON_JIANXUEFENGHOU` | 见血封喉 | HARMFUL | `combat` | -10066330 | 受到物理攻击时会受到额外（效果等级*4）点伤害，如果在流血状态下，则会加快流血速度。 |
| `duyao_19` | `StatusEffects.POISON_DUEDAN` | 毒厄丹 | HARMFUL | `combat` | -6750055 | 受到该毒素的动物会非常难受，然后在一段时间后，动物将变成僵尸。 |
| `duyao_20` | `StatusEffects.POISON_SHIDU` | 尸毒 | HARMFUL | `combat` | -13952725 | 一种附骨之毒，每次感染此毒都会永久叠加一层尸毒累积，每四秒受到（效果等级+尸毒累积）点真实伤害。不过不用担心，尸毒累积可以通过治疗类效果轻松驱除。 |
| `duyao_21` | `StatusEffects.POISON_MANTUOLUO` | 曼陀罗 | HARMFUL | `combat` | -11990421 | 每二秒受到（效果等级*12）点阴属性法术伤害，同时向周围扩散自己的病毒和自己正在承受的其它病毒。“伤害吸收”效果可以防止自身受到感染。 |
| `effect_001` | `StatusEffects.STUN` | 眩晕 | HARMFUL | `combat` | -16764058 | 视角会不停旋转，失去方向感 |
| `effect_002` | `StatusEffects.SILENCE` | 沉默 | HARMFUL | `combat` | -10066330 | 仅针对模组内实体和玩家，一段时间内无法释放火焰、法宝和技能。 |
| `effect_003` | `StatusEffects.PAIN` | 剧痛 | HARMFUL | `combat` | -3407872 | 每隔4秒震动一下视角，效果等级越高，每次震动的震动次数越多。 |
| `effect_004` | `StatusEffects.BLEED` | 流血 | HARMFUL | `combat` | -3407872 | 每隔一段时间就会减少2点血量，无视任何防御。效果等级越高，流血间隔越短。一些血道魔修，会制作专门放血的刀，在吸血石上给生灵放血。可以用瞬间治疗快速愈合伤口，以达到止血的目的。 |
| `effect_005` | `StatusEffects.WEAKNESS` | 无力 | HARMFUL | `combat` | -10066432 | 主手的物品将掉落在地上。 |
| `effect_006` | `StatusEffects.TREMOR` | 发抖 | HARMFUL | `combat` | -16764058 | 会让生物不停颤抖，等级越高颤抖幅度越大。 |
| `effect_007` | `StatusEffects.HEAVY_WOUND` | 重伤 | HARMFUL | `combat` | -10092493 | 短时间内降低血量上限，减少（效果等级*4）点血量，同时血量暂时无法通过“血量恢复”属性来恢复。 |
| `effect_008` | `StatusEffects.PERM_HEALTH` | 永久生命 | BENEFICIAL | `combat` | -39322 | 【瞬时效果】增加（效果等级）次可为血量上限加点的机会，但不会增加分配的属性点，也不是直接增加血量上限。 |
| `effect_009` | `StatusEffects.PERM_ATTACK` | 永久物理攻击 | BENEFICIAL | `combat` | -103 | 【瞬时效果】增加（效果等级）次可为物理攻击加点的机会，但不会增加分配的属性点，也不是直接增加物理攻击。 |
| `effect_010` | `StatusEffects.POWER_REGEN` | 灵力恢复 | BENEFICIAL | `combat` | -13369396 | 每隔一秒，恢复（（效果等级+1）*10）点灵力。 |
| `effect_011` | `StatusEffects.INSTANT_POWER` | 瞬间灵力恢复 | BENEFICIAL | `combat` | -13369396 | 【瞬时效果】瞬间恢复（效果等级^2*100）点灵力。 |
| `effect_012` | `StatusEffects.PERM_POWER_MAX` | 永久灵力上限提升 | BENEFICIAL | `combat` | -13369396 | 【瞬时效果】增加（效果等级）次可为灵力上限加点的机会，但不会增加分配的属性点，也不是直接增加灵力上限。 |
| `effect_013` | `StatusEffects.MANA_BOOST` | 法术伤害提高 | BENEFICIAL | `combat` | -10053121 | 一定时间内，增加法术攻击造成的伤害（效果等级^2）点。 |
| `effect_014` | `StatusEffects.PERM_MANA_BOOST` | 永久法术伤害提高 | BENEFICIAL | `combat` | -10053121 | 【瞬时效果】增加（效果等级）次可为法术攻击加点的机会，但不会增加分配的属性点，也不是直接增加法术攻击。 |
| `effect_015` | `StatusEffects.EXP_BOOST` | 提高修为 | BENEFICIAL | `combat` | -103 | 一定时间内，缓慢增加修为。每隔两秒增加(((效果等级+1)*5)^2)点修为。会受到修为吸收率影响而上下波动。 |
| `effect_016` | `StatusEffects.INSTANT_EXP` | 瞬间提高修为 | BENEFICIAL | `combat` | -103 | 【瞬时效果】瞬间增加（（效果等级*20）^2）点修为。会受到修为吸收率的影响而上下波动。 |
| `effect_017` | `StatusEffects.SOUL_REGEN` | 精力恢复 | BENEFICIAL | `combat` | -10027162 | 每隔一秒，恢复（（效果等级+1）*10）点精力。 |
| `effect_018` | `StatusEffects.INSTANT_SOUL` | 瞬间精力恢复 | BENEFICIAL | `combat` | -10027162 | 【瞬时效果】瞬间恢复（效果等级^2*100）点精力。 |
| `effect_019` | `StatusEffects.PERM_SOUL` | 永久精力提高 | BENEFICIAL | `combat` | -10027162 | 【瞬时效果】增加（效果等级）次可为精力上限加点的机会，但不会增加分配的属性点，也不是直接增加精力上限。 |
| `effect_020` | `StatusEffects.SOUL_DAMAGE_BOOST` | 精力伤害提高 | BENEFICIAL | `combat` | -10027162 | 一定时间内，增加精神攻击造成的伤害（效果等级^2）点。 |
| `effect_021` | `StatusEffects.PERM_SOUL_DAMAGE` | 永久精力伤害提高 | BENEFICIAL | `combat` | -10027162 | 【瞬时效果】增加（效果等级）次可为精神攻击加点的机会，但不会增加分配的属性点，也不是直接增加精神攻击。 |
| `effect_022` | `StatusEffects.THUNDER_RESIST` | 雷劫抗性 | BENEFICIAL | `combat` | -103 | 渡劫时，可以减少（效果等级）点雷劫伤害，并增加（效果等级^2）点雷属性防御。 |
| `effect_023` | `StatusEffects.YANG_SCORCH` | 阳火炙烤 | HARMFUL | `yihuo` | -3381760 | 每秒造成（效果等级*8）点的火属性法术伤害，一般由异火中的阳火造成这种伤害。如果同时拥有“阴火灼烧”效果则会爆炸，对一定区域内的敌人造成大量伤害并清除这两种效果。 |
| `effect_024` | `StatusEffects.YIN_BURN` | 阴火灼烧 | HARMFUL | `yihuo` | -16764007 | 每秒造成（效果等级*8）点的火属性法术伤害，一般由异火中的阴火造成这种伤害。 |
| `effect_025` | `StatusEffects.CULTIVATION_BOOST` | 修炼加持 | BENEFICIAL | `xiulian` | -10027060 | 在此状态下修炼，可以获得更多修为。 |
| `effect_026` | `StatusEffects.BODY_CULTIVATION_BOOST` | 炼体修炼加持 | BENEFICIAL | `xiulian` | -154 | — |
| `effect_027` | `StatusEffects.SOUL_CULTIVATION_BOOST` | 炼魂修炼加持 | BENEFICIAL | `xiulian` | -39169 | — |
| `effect_028` | `StatusEffects.FOOD_STAPLE` | 食用主食 | BENEFICIAL | `cooking` | -13210 | 如果在拥有“食用主食”、“食用菜肴”、“食用汤水”时，食用糕点，则会获得增益效果“幸运”。 |
| `effect_029` | `StatusEffects.FOOD_DISH` | 食用菜肴 | BENEFICIAL | `cooking` | -13210 | 如果在拥有“食用主食”、“食用菜肴”、“食用汤水”时，食用糕点，则会获得增益效果“幸运”。 |
| `effect_030` | `StatusEffects.FOOD_SOUP` | 食用汤水 | BENEFICIAL | `cooking` | -13210 | 如果在拥有“食用主食”、“食用菜肴”、“食用汤水”时，食用糕点，则会获得增益效果“幸运”。 |
| `effect_031` | `StatusEffects.BIGU` | 辟谷 | BENEFICIAL | `cooking` | -13210 | 在此状态下不会感到饥饿。 |
| `effect_032` | `StatusEffects.ILLUSION_SOUND` | 幻音 | HARMFUL | `combat` | -6750208 | 不断有敌对生物的声音在周围响起。 |
| `effect_033` | `StatusEffects.STIFF` | 僵直 | HARMFUL | `combat` | -10092544 | 僵直状态下，无法进行任何操作，不能释放技能也无法进行普攻。 |
| `effect_034` | `StatusEffects.FLEE` | 逃跑 | NEUTRAL | `combat` | -13382656 | 妖兽在被连续击打数次后，会尝试逃跑，拉开与攻击者的距离。 |
| `effect_035` | `StatusEffects.NO_FLY` | 禁空 | HARMFUL | `skill` | -10066330 | 禁空状态下，无法飞行。 |
| `effect_036` | `StatusEffects.MERCY` | 手下留情 | BENEFICIAL | `combat` | -154 | 效果时间内，受到的非真实伤害都会为该实体保留最少1滴血量。 |
| `effect_037` | `StatusEffects.CREATURE_LEVEL_UP` | 妖兽升级 | BENEFICIAL | `creature` | -6723841 | 仅对妖兽有效，在此期间内，增加妖兽战胜敌人后的经验获取，每级增加20%的额外经验。 |
| `fulutexiao_18` | — | 被控制 | HARMFUL | `fulu` | -10092442 | — |
| `fulutexiao_41` | — | 五雷轰顶 | HARMFUL | `fulu` | -6711040 | — |
| `huxiangtunshi` | — | 蛊虫吞噬 | NEUTRAL | `guchong` | -13210 | 只对蛊虫有效，当蛊虫获得此效果时，会主动寻找同类并吞噬同类，从而获得高额修为帮助升级。 |
| `skill_arrow_0601` | — | 内爆 | HARMFUL | `skill` | -16777216 | — |
| `skill_arrowxinruzhishui` | — | 心如止水 | BENEFICIAL | `skill` | -13210 | — |
| `skill_tree_03` | — | 飞花开启自动追踪 | BENEFICIAL | `skill` | -39169 | — |
| `skilleffect_01` | `StatusEffects.SKILL_CD_GOLD` | 金系技能冷却 | NEUTRAL | `skill` | -256 | — |
| `skilleffect_02` | `StatusEffects.SKILL_CD_WATER` | 水系技能冷却 | NEUTRAL | `skill` | -10053121 | — |
| `skilleffect_03` | `StatusEffects.SKILL_CD_WOOD` | 木系技能冷却 | NEUTRAL | `skill` | -10027162 | — |
| `skilleffect_04` | `StatusEffects.SKILL_CD_FIRE` | 火系技能冷却 | NEUTRAL | `skill` | -39322 | — |
| `skilleffect_05` | `StatusEffects.SKILL_CD_EARTH` | 土系技能冷却 | NEUTRAL | `skill` | -39169 | — |
| `skilleffect_06` | `StatusEffects.SKILL_CD_YINYANG` | 阴阳技能冷却 | NEUTRAL | `skill` | -1 | — |
| `skilleffect_07` | `StatusEffects.IN_COMBAT` | 战斗状态 | NEUTRAL | `skill` | -39322 | — |
| `skilleffect_08` | `StatusEffects.SUPER_ARMOR` | 霸体状态 | BENEFICIAL | `skill` | -13312 | 霸体状态下，受到攻击不会把施法状态打断，也不会被击退。 |
| `skilleffect_09` | `StatusEffects.SEAL` | 施法中，无法移动 | NEUTRAL | `skill` | -1 | 施法时，本体无法移动也无法释放其它法术。 |
| `skillwind_04` | — | 飞行消耗减少 | BENEFICIAL | `skill` | -3342388 | — |
| `yaoshou_036heizexiaoguo` | — | 黑泽 | BENEFICIAL | `creature` | -1 | 在你周围的敌人，会持续获得缓慢效果，且此效果等级越高，缓慢效果等级也就越高。 |
| `yaoshou_037leibaoxiaoguo` | — | 雷暴环境 | BENEFICIAL | `creature` | -1 | 在你身边生成一片雷暴区域，在此区域会持续随机位置落雷，对命中的敌人造成雷属性法术伤害。 |
| `yaoshou_053baofengxve` | — | 暴风雪 | BENEFICIAL | `creature` | -1 | 会以你为中心，产生暴风雪，在此范围内的敌人将持续受到冰冻效果的影响。 |

## 2. 炼器与炼丹材料（共 225 项）

来源：`src/main/resources/content/material/definitions.json`。

| 物品 ID | 中文名称 | 附加属性明细 | 特殊效果 / 附魔明细 |
| --- | --- | --- | --- |
| `yvanchuxiuzhen:cailiao_001` | 厚毛皮 | heanum:1, powernum:1 | icedef:1, minecraft:feather_falling:1, minecraft:protection:1, waterdef:1 |
| `yvanchuxiuzhen:cailiao_002` | 上等皮毛 | heanum:1, powernum:1 | icedef:1, dawn:1, minecraft:unbreaking:1, golddef:1 |
| `yvanchuxiuzhen:cailiao_003` | 黑熊皮 | heanum:1, powernum:1 | attdef:1, minecraft:feather_falling:1, minecraft:protection:1, treedef:1 |
| `yvanchuxiuzhen:cailiao_004` | 柔软毛皮 | heanum:1, powernum:1 | minecraft:feather_falling:1, powerup:1, dawn:1, minecraft:mending:1 |
| `yvanchuxiuzhen:cailiao_005` | 石化皮 | heanum:1, powernum:1 | minecraft:projectile_protection:1, minecraft:blast_protection:1, minecraft:thorns:1, soildef:1 |
| `yvanchuxiuzhen:cailiao_006` | 火鼠皮 | heanum:1, powernum:1 | minecraft:fire_protection:1, firedef:1, dodge:1, manadef:1 |
| `yvanchuxiuzhen:cailiao_007` | 荆棘之皮 | heanum:1, powernum:1 | minecraft:thorns:1, golddef:1, colddown:1, minecraft:thorns:1 |
| `yvanchuxiuzhen:cailiao_008` | 虎斑皮 | heanum:1, powernum:1 | colddown:1, breakfree:1, manadef:1, dodge:1 |
| `yvanchuxiuzhen:cailiao_009` | 孕灵真皮 | heanum:1, powernum:1 | powerup:1, manadef:1, colddown:1, powerup:1 |
| `yvanchuxiuzhen:cailiao_010` | 烈焰皮革 | heanum:1, powernum:1 | firearmor:1, minecraft:unbreaking:1, firedef:1, firearmor:1 |
| `yvanchuxiuzhen:cailiao_011` | 灵兽山皮 | heanum:1, powernum:1 | minecraft:unbreaking:1, colddown:1, powerup:1, minecraft:unbreaking:1 |
| `yvanchuxiuzhen:cailiao_012` | 青文蛇皮 | heanum:1, powernum:1 | colddown:1, minecraft:soul_speed:1, powerup:1, minecraft:feather_falling:1 |
| `yvanchuxiuzhen:cailiao_013` | 火纹皮 | heanum:1, powernum:1 | firearmor:1, firedef:1, minecraft:blast_protection:1, minecraft:fire_protection:1 |
| `yvanchuxiuzhen:cailiao_014` | 清风皮 | heanum:1, powernum:1 | flyingskill:2, breakfree:1, dawn:1, colddown:1 |
| `yvanchuxiuzhen:cailiao_015` | 蛟龙皮 | heanum:1, powernum:1 | minecraft:protection:1, minecraft:depth_strider:1, minecraft:respiration:1, minecraft:mending:1 |
| `yvanchuxiuzhen:cailiao_016` | 青玄真皮 | heanum:1, powernum:1 | powerup:1, minecraft:unbreaking:1, waterdef:1, manadef:1 |
| `yvanchuxiuzhen:cailiao_017` | 繁纹皮 | heanum:1, powernum:1 | manadef:1, dodge:1, powerup:1, minecraft:unbreaking:1 |
| `yvanchuxiuzhen:cailiao_018` | 应龙皮 | heanum:1, powernum:1 | attdef:1, manadef:1, flying:1, minecraft:protection:1 |
| `yvanchuxiuzhen:cailiao_019` | 白虎皮毛 | heanum:1, powernum:1 | dodge:1, breakfree:1, minecraft:unbreaking:1, minecraft:protection:1 |
| `yvanchuxiuzhen:cailiao_020` | 狰狞斑纹皮 | heanum:1, powernum:1 | souldef:1, dodge:1, powerup:1, minecraft:thorns:1 |
| `yvanchuxiuzhen:cailiao_021` | 硬壳 | powernum:1, attdefnum:1 | minecraft:projectile_protection:1, attdef:1, minecraft:unbreaking:1, minecraft:protection:1 |
| `yvanchuxiuzhen:cailiao_022` | 厚甲 | powernum:1, attdefnum:1, armnum:1 | minecraft:unbreaking:1, attdef:1, minecraft:fire_protection:1 |
| `yvanchuxiuzhen:cailiao_023` | 霸王硬壳 | powernum:1, attdefnum:1, armnum:1 | minecraft:unbreaking:1, minecraft:protection:1, golddef:1 |
| `yvanchuxiuzhen:cailiao_024` | 磐石甲 | powernum:1, attdefnum:1, armnum:1 | soildef:1, minecraft:projectile_protection:1, guard:1 |
| `yvanchuxiuzhen:cailiao_025` | 旋纹壳 | powernum:1, attdefnum:1 | manadef:1, waterdef:1, breakfree:1, minecraft:protection:1 |
| `yvanchuxiuzhen:cailiao_026` | 玄真甲 | powernum:1, attdefnum:1 | basalt:1, treedef:1, minecraft:protection:1, waterdef:1 |
| `yvanchuxiuzhen:cailiao_027` | 骨刺 | attnum:1, mananum:1 | qishi:1, minecraft:sharpness:1, shuxingatt_12:1, ghost:1 |
| `yvanchuxiuzhen:cailiao_028` | 蛟龙骨 | attnum:1, mananum:1 | shuxingatt_02:1, minecraft:knockback:1, minecraft:sharpness:1, lingwen:1 |
| `yvanchuxiuzhen:cailiao_029` | 沙海巨骨 | attnum:1, mananum:1 | minecraft:mending:1, liuyan:1, minecraft:sharpness:1, minecraft:unbreaking:1 |
| `yvanchuxiuzhen:cailiao_030` | 应龙骨 | attnum:1, mananum:1 | shuxingatt_01:1, minecraft:knockback:1, shuxingatt_11:1, longdignified:1 |
| `yvanchuxiuzhen:cailiao_031` | 金红之鳞 | attdefnum:1, manadefnum:1 | golddef:1, minecraft:depth_strider:1, minecraft:blast_protection:1, firedef:1 |
| `yvanchuxiuzhen:cailiao_032` | 青鳞 | attdefnum:1, manadefnum:1 | treedef:1, dawn:1, minecraft:respiration:1, waterdef:1 |
| `yvanchuxiuzhen:cailiao_033` | 暗金鳞 | attdefnum:1, manadefnum:1 | soildef:1, breakfree:1, minecraft:protection:1, golddef:1 |
| `yvanchuxiuzhen:cailiao_034` | 水纹鳞 | attdefnum:1, manadefnum:1 | waterdef:1, powerup:1, icearmor:1, firedef:1 |
| `yvanchuxiuzhen:cailiao_035` | 赤鱬鳞 | attdefnum:1, manadefnum:1 | firedef:1, colddown:1, minecraft:fire_protection:1, soildef:1 |
| `yvanchuxiuzhen:cailiao_036` | 青龙鳞 | attdefnum:1, manadefnum:1 | manadef:1, dodge:1, flying:1, attdef:1 |
| `yvanchuxiuzhen:cailiao_037` | 灵猫尾 | attnum:1, mananum:1, spenum:1 | shuxingatt_07:1, yvnxvan:1, manaatt:1 |
| `yvanchuxiuzhen:cailiao_038` | 幻灵针 | attnum:1, mananum:1 | manaatt:1, minecraft:sharpness:1, lingtikiller:1, chenmo:1 |
| `yvanchuxiuzhen:cailiao_039` | 白狼毛 | manadefnum:1, spenum:1 | powerup:1, colddown:1, minecraft:mending:1 |
| `yvanchuxiuzhen:cailiao_040` | 蜂针 | attnum:1, soulnum:1 | beepoison:1, shuxingatt_03:1, jvtong:1, beepoison:1 |
| `yvanchuxiuzhen:cailiao_041` | 箭猪刺 | attnum:1 | shuxingatt_05:1, minecraft:sharpness:1, pojia:1, critical:1 |
| `yvanchuxiuzhen:cailiao_042` | 火毒针 | mananum:1, soulnum:1 | firepoison:1, jvtong:1, critical:1, firepoison:1 |
| `yvanchuxiuzhen:cailiao_043` | 瑞丽狐尾 | manadefnum:1, spenum:1 | breakfree:1, charm:1, manadef:1, charm:1 |
| `yvanchuxiuzhen:cailiao_044` | 光羽 | mananum:1, spenum:1 | fluorescence:1, qingyv:1, fluorescence:1, minecraft:flame:1 |
| `yvanchuxiuzhen:cailiao_045` | 白羽 | manadefnum:1, spenum:1 | flying:1, flyingskill:1, treedef:1, minecraft:mending:1 |
| `yvanchuxiuzhen:cailiao_046` | 云羽 | attdefnum:1, manadefnum:1 | minecraft:feather_falling:1, attdef:1, flyingskill:1, minecraft:feather_falling:1 |
| `yvanchuxiuzhen:cailiao_047` | 彩羽 | manadefnum:1, spenum:1 | flying:1, lightdef:1, charm:1, minecraft:feather_falling:1 |
| `yvanchuxiuzhen:cailiao_048` | 虫翅 | manadefnum:1, spenum:1 | breakfree:1, jet:1, minecraft:feather_falling:1, dodge:1 |
| `yvanchuxiuzhen:cailiao_049` | 流苏长羽 | mananum:1, spenum:1, spenum:1 | shuxingatt_03:1, critical:1, haoyu:1 |
| `yvanchuxiuzhen:cailiao_050` | 黄金之羽 | mananum:1, spenum:1 | shuxingatt_01:1, minecraft:power:1, qingyv:1, minecraft:flame:1 |
| `yvanchuxiuzhen:cailiao_051` | 紫翼翅 | manadefnum:1, spenum:1 | jet:1, treedef:1, flying:1, jet:1 |
| `yvanchuxiuzhen:cailiao_052` | 穿空翅 | manadefnum:1, spenum:1 | dodge:1, colddown:1, jet:1, winddef:1 |
| `yvanchuxiuzhen:cailiao_053` | 穿云翅 | manadefnum:1, spenum:1 | flying:1, dawn:1, flying:1, powerup:1 |
| `yvanchuxiuzhen:cailiao_054` | 七彩天青羽 | mananum:1, spenum:1 | zhongshang:1, yvnxvan:1, jvtong:1, chenmo:1 |
| `yvanchuxiuzhen:cailiao_055` | 熠光天羽 | mananum:1, spenum:1 | minecraft:flame:1, yvnxvan:1, fluorescence:1, manaatt:1 |
| `yvanchuxiuzhen:cailiao_056` | 玄阳金羽 | mananum:1, spenum:1 | critical:1, shuxingatt_01:1, liuyan:1, critical:1 |
| `yvanchuxiuzhen:cailiao_057` | 神鸟尾羽 | mananum:1, spenum:1 | phoenix:1, manaatt:1, critical:1, phoenix:1 |
| `yvanchuxiuzhen:cailiao_058` | 神鸟双翅 | manadefnum:1, spenum:1 | flying:1, flyingskill:1, jet:1, winddef:1 |
| `yvanchuxiuzhen:cailiao_059` | 鹏翼 | manadefnum:1, spenum:1 | flying:1, winddef:1, powerup:1, jet:1 |
| `yvanchuxiuzhen:cailiao_060` | 狼牙 | attnum:1, mananum:1 | zhongshang:1, shuxingatt_07:1, minecraft:sharpness:1, critical:1 |
| `yvanchuxiuzhen:cailiao_061` | 毒牙 | attnum:1, mananum:1 | redrefining:1, zhongshang:1, minecraft:knockback:1, redrefining:1 |
| `yvanchuxiuzhen:cailiao_062` | 嗜血尖牙 | attnum:1, mananum:1 | vampire:1, sawtooth:1, zhongshang:1, vampire:1 |
| `yvanchuxiuzhen:cailiao_063` | 王者长牙 | attnum:1, mananum:1 | minecraft:sweeping_edge:1, minecraft:sharpness:1, minecraft:knockback:1, pojia:1 |
| `yvanchuxiuzhen:cailiao_064` | 瑞鸣之牙 | attnum:1, mananum:1 | minecraft:smite:1, liuqing:1, minecraft:knockback:1, chenmo:1 |
| `yvanchuxiuzhen:cailiao_065` | 绝世獠牙 | attnum:1, mananum:1 | minecraft:looting:1, jvtong:1, manaatt:1, haoyu:1 |
| `yvanchuxiuzhen:cailiao_066` | 冰川象牙 | attnum:1, mananum:1 | shuxingatt_09:1, minecraft:knockback:1, chenmo:1, manaatt:1 |
| `yvanchuxiuzhen:cailiao_067` | 锯齿 | attnum:1, mananum:1 | sawtooth:1, jvtong:1, zhongshang:1, sawtooth:1 |
| `yvanchuxiuzhen:cailiao_068` | 金刚利齿 | attnum:1, mananum:1 | minecraft:sharpness:1, minecraft:unbreaking:1, tigerdignified:1, minecraft:sharpness:1 |
| `yvanchuxiuzhen:cailiao_069` | 利爪 | attnum:1, mananum:1 | minecraft:unbreaking:1, minecraft:sharpness:1, jvtong:1, shuxingatt_01:1 |
| `yvanchuxiuzhen:cailiao_070` | 锋锐尖爪 | attnum:1, mananum:1 | shuxingatt_12:1, minecraft:sharpness:1, jvtong:1, coldtoxin:1 |
| `yvanchuxiuzhen:cailiao_071` | 银鹰利爪 | attnum:1, mananum:1 | minecraft:bane_of_arthropods:1, minecraft:looting:1, minecraft:sharpness:1, minecraft:bane_of_arthropods:1 |
| `yvanchuxiuzhen:cailiao_072` | 熊掌 | attnum:1, mananum:1 | minecraft:knockback:1, minecraft:looting:1, shuxingatt_05:1, yvnxvan:1 |
| `yvanchuxiuzhen:cailiao_073` | 虎爪 | attnum:1, mananum:1 | tigerdignified:1, minecraft:sharpness:1, shuxingatt_10:1, minecraft:sweeping_edge:1 |
| `yvanchuxiuzhen:cailiao_074` | 蓝焰虎爪 | attnum:1, mananum:1 | minecraft:fire_aspect:1, minecraft:sharpness:1, shuxingatt_12:1, shuxingatt_04:1 |
| `yvanchuxiuzhen:cailiao_075` | 锐爪 | attnum:1, mananum:1, attspeednum:1 | minecraft:sharpness:1, critical:1, manaatt:1 |
| `yvanchuxiuzhen:cailiao_076` | 狮王硬爪 | attnum:1, mananum:1 | minecraft:unbreaking:1, critical:1, minecraft:sharpness:1, minecraft:unbreaking:1 |
| `yvanchuxiuzhen:cailiao_077` | 神鸟巨爪 | attnum:1, mananum:1, attspeednum:1 | chenmo:1, minecraft:bane_of_arthropods:1, phoenix:1 |
| `yvanchuxiuzhen:cailiao_078` | 灵羚连角 | attnum:1, mananum:1 | yvanchuxitong:chain:1, minecraft:efficiency:1, yvanchuxitong:chain:1, minecraft:fortune:1 |
| `yvanchuxiuzhen:cailiao_079` | 撞山角 | attnum:1, mananum:1 | minecraft:knockback:1, criticalatt:1, yvnxvan:1, shuxingatt_05:1 |
| `yvanchuxiuzhen:cailiao_080` | 引雷角 | attnum:1, mananum:1 | minecraft:channeling:1, shuxingatt_08:1, chenmo:1, minecraft:channeling:1 |
| `yvanchuxiuzhen:cailiao_081` | 荆棘角 | attdefnum:1, manadefnum:1 | minecraft:thorns:1, treedef:1, breakfree:1, minecraft:thorns:1 |
| `yvanchuxiuzhen:cailiao_082` | 火纹长角 | mananum:1, soulnum:1 | minecraft:fire_aspect:1, criticalatt:1, shuxingatt_04:1, firepoison:1 |
| `yvanchuxiuzhen:cailiao_083` | 千枝角 | mananum:1, soulnum:1 | zimu:1, jvtong:1, zhongshang:1, shuxingatt_03:1 |
| `yvanchuxiuzhen:cailiao_084` | 裂山角 | mananum:1, soulnum:1 | shuxingatt_05:1, minecraft:knockback:1, critical:1, minecraft:knockback:1 |
| `yvanchuxiuzhen:cailiao_085` | 独龙角 | mananum:1, soulnum:1 | shuxingatt_04:1, minecraft:looting:1, criticalatt:1, longdignified:1 |
| `yvanchuxiuzhen:cailiao_086` | 赤龙角 | mananum:1, soulnum:1 | shuxingatt_04:1, liuyan:1, longdignified:1, minecraft:knockback:1 |
| `yvanchuxiuzhen:cailiao_087` | 花瓣 | mananum:1, soulnum:1 | liuqing:1, shuxingatt_03:1, soulatt:1, sinomeninevine:1 |
| `yvanchuxiuzhen:cailiao_088` | 花枝 | attnum:1, mananum:1 | shuxingatt_03:1, minecraft:smite:1, minecraft:knockback:1, shuxingatt_11:1 |
| `yvanchuxiuzhen:cailiao_089` | 发酵苹果 | mananum:1, soulnum:1 | kailing:1, chenmo:1, sinomeninevine:1, kailing:1 |
| `yvanchuxiuzhen:cailiao_090` | 灵木 | attnum:1, mananum:1 | minecraft:smite:1, lingtikiller:1, minecraft:knockback:1, minecraft:smite:1 |
| `yvanchuxiuzhen:cailiao_091` | 活木 | heanum:1, powernum:1 | guard:1, treedef:1, dawn:1, lightdef:1 |
| `yvanchuxiuzhen:cailiao_092` | 蜥蜴尾 | heanum:1, attdefnum:1, spenum:1, spenum:1 | jet:1, minecraft:mending:1, flyingskill:1 |
| `yvanchuxiuzhen:cailiao_093` | 鱼鳔 | heanum:1, powernum:1 | minecraft:respiration:1, minecraft:depth_strider:1, minecraft:respiration:1, minecraft:depth_strider:1 |
| `yvanchuxiuzhen:cailiao_094` | 雷囊 | mananum:1, soulnum:1 | shuxingatt_08:1, minecraft:channeling:1, yvnxvan:1, manaatt:1 |
| `yvanchuxiuzhen:cailiao_095` | 粘稠混合物 | heanum:1, mananum:1 | minecraft:unbreaking:1, minecraft:mending:1, minecraft:unbreaking:1, kailing:1 |
| `yvanchuxiuzhen:cailiao_096` | 孢子石 | attnum:1, mananum:1 | spore:1, yvnxvan:1, shuxingatt_03:1, spore:1 |
| `yvanchuxiuzhen:cailiao_097` | 螳螂臂 | attnum:1, spenum:1 | lingtikiller:1, minecraft:looting:1, minecraft:bane_of_arthropods:1, sawtooth:1 |
| `yvanchuxiuzhen:cailiao_098` | 冰钻 | mananum:1, soulnum:1 | shuxingatt_09:1, iceexplosion:1, shuxingatt_02:1, manaatt:1 |
| `yvanchuxiuzhen:cailiao_099` | 碧蓝虎目 | mananum:1, soulnum:1 | shuxingatt_02:1, soulatt:1, yvnxvan:1, tigerdignified:1 |
| `yvanchuxiuzhen:cailiao_100` | 光魂 | mananum:1, soulnum:1 | lingtikiller:1, yvnxvan:1, shuxingatt_06:1, soulatt:1 |
| `yvanchuxiuzhen:cailiao_101` | 顺风耳 | manadefnum:1, souldefnum:1 | sounddef:1, dodge:1, winddef:1, dodge:1 |
| `yvanchuxiuzhen:cailiao_102` | 熔晶石 | attdefnum:1, manadefnum:1 | firearmor:1, minecraft:fire_protection:1, minecraft:thorns:1, firedef:1 |
| `yvanchuxiuzhen:cailiao_103` | 苍痕石 | powernum:1, manadefnum:1, spenum:1 | treedef:1, dodge:1, flyingskill:1 |
| `yvanchuxiuzhen:cailiao_104` | 鬼雾 | mananum:1, soulnum:1 | ghost:1, threaten:1, soulatt:1, ghost:1 |
| `yvanchuxiuzhen:cailiao_105` | 熔晶钳 | attnum:1, mananum:1 | liuyan:1, shuxingatt_04:1, minecraft:fire_aspect:1, liuyan:1 |
| `yvanchuxiuzhen:cailiao_106` | 神鸟玉 | mananum:1, soulnum:1, attspeednum:1, spenum:1 | dodge:1, dodge:1 |
| `yvanchuxiuzhen:cailiao_107` | 辰星石 | manadefnum:1, souldefnum:1 | dawn:1, guard:1, powerup:1, dawn:1 |
| `yvanchuxiuzhen:cailiao_108` | 明光触 | mananum:1, soulnum:1 | fluorescence:1, shuxingatt_06:1, yvnxvan:1, fluorescence:1 |
| `yvanchuxiuzhen:cailiao_109` | 深渊石 | attnum:1, souldefnum:1 | minecraft:luck_of_the_sea:1, minecraft:unbreaking:1, minecraft:lure:1, minecraft:luck_of_the_sea:1 |
| `yvanchuxiuzhen:cailiao_110` | 太阳晶石 | attnum:1, mananum:1 | liuyan:1, shuxingatt_04:1, fluorescence:1, shuxingatt_06:1 |
| `yvanchuxiuzhen:cailiao_111` | 驼峰玉 | heanum:1, jingnum:1 | minecraft:fortune:1, minecraft:efficiency:1, minecraft:mending:1, minecraft:fortune:1 |
| `yvanchuxiuzhen:cailiao_112` | 坚轻石 | attnum:1, spenum:1 | minecraft:silk_touch:1, minecraft:efficiency:1, minecraft:unbreaking:1, minecraft:efficiency:1 |
| `yvanchuxiuzhen:cailiao_113` | 独目 | mananum:1, soulnum:1 | threaten:1, shuxingatt_03:1, yvnxvan:1, soulatt:1 |
| `yvanchuxiuzhen:cailiao_114` | 混乱气息 | soulnum:1, souldefnum:1 | yvanchuxitong:chain:1, minecraft:efficiency:1, yvanchuxitong:chain:1, minecraft:fortune:1 |
| `yvanchuxiuzhen:cailiao_115` | 荒石 | powernum:1, jingnum:1 | chuanshi:1, minecraft:efficiency:1, chuanshi:1, minecraft:fortune:1 |
| `yvanchuxiuzhen:cailiao_116` | 霜霖珠 | powernum:1, manadefnum:1 | minecraft:frost_walker:1, icedef:1, icearmor:1, icedef:1 |
| `yvanchuxiuzhen:cailiao_117` | 无忧玉 | jingnum:1, souldefnum:1 | dodge:1, dawn:1, souldef:1, dodge:1 |
| `yvanchuxiuzhen:cailiao_118` | 雷珠 | powernum:1, manadefnum:1 | discharge:1, thunderdef:1, powerup:1, firedef:1 |
| `yvanchuxiuzhen:cailiao_119` | 混沌魔珠 | mananum:1, spenum:1 | chaos:1, yvnxvan:1, manaatt:1, chaos:1 |
| `yvanchuxiuzhen:cailiao_120` | 何罗鱼肉 | heanum:1, powernum:1 | minecraft:lure:1, minecraft:unbreaking:1, minecraft:lure:1, minecraft:luck_of_the_sea:1 |
| `yvanchuxiuzhen:cailiao_121` | 地核 | heanum:1, attdefnum:1 | guard:1, soildef:1, breakfree:1, guard:1 |
| `yvanchuxiuzhen:cailiao_122` | 鲸鸣之核 | jingnum:1, souldefnum:1 | pool:1, waterdef:1, sounddef:1, pool:1 |
| `yvanchuxiuzhen:cailiao_123` | 麒麟纹珠 | mananum:1, soulnum:1 | lingwen:1, shuxingatt_01:1, confine:1, qiling:1 |
| `yvanchuxiuzhen:cailiao_124` | 应雷珠 | mananum:1, soulnum:1 | minecraft:channeling:1, yvnxvan:1, shuxingatt_08:1, minecraft:channeling:1 |
| `yvanchuxiuzhen:cailiao_125` | 拔山筋 | heanum:1, attnum:1 | minecraft:power:1, minecraft:punch:1, qingyv:1, minecraft:power:1 |
| `yvanchuxiuzhen:cailiao_126` | 福泽宝珠 | powernum:1, mananum:1 | minecraft:fortune:1, chuanshi:1, minecraft:fortune:1, minecraft:efficiency:1 |
| `yvanchuxiuzhen:cailiao_127` | 天感石 | manadefnum:1, souldefnum:1 | dodge:1, minecraft:mending:1, charm:1, breakfree:1 |
| `yvanchuxiuzhen:cailiao_128` | 太虚极星石 | powernum:1, souldefnum:1, spenum:1 | shuxingatt_05:1, starsky:1, thegreatvoid:1 |
| `yvanchuxiuzhen:cailiao_129` | 波涛石 | mananum:1, manadefnum:1 | minecraft:respiration:1, minecraft:aqua_affinity:1, minecraft:respiration:1, minecraft:aqua_affinity:1 |
| `yvanchuxiuzhen:cailiao_130` | 烛火阴目 | mananum:1, soulnum:1 | ghost:1, shuxingatt_07:1, liuyan:1, longdignified:1 |
| `yvanchuxiuzhen:cailiao_131` | 苍龙星辰珠 | mananum:1, spenum:1 | starsky:1, manaatt:1, longdignified:1, starsky:1 |
| `yvanchuxiuzhen:cailiao_132` | 寒脉 | heanum:1, powernum:1 | icearmor:1, icedef:1, colddown:1, icearmor:1 |
| `yvanchuxiuzhen:cailiao_133` | 神鸟尖喙 | attnum:1, spenum:1, attspeednum:1, attspeednum:1 | pojia:1, critical:1 |
| `yvanchuxiuzhen:cailiao_134` | 重明神目 | mananum:1, soulnum:1 | confine:1, threaten:1, chenmo:1, confine:1 |
| `yvanchuxiuzhen:cailiao_135` | 鸾凤魂 | mananum:1, soulnum:1 | phoenix:1, lingtikiller:1, qiling:1, phoenix:1 |
| `yvanchuxiuzhen:cailiao_136` | 神武白羽丹 | attnum:1, mananum:1 | tigerdignified:1, critical:1, nofly:1, tigerdignified:1 |
| `yvanchuxiuzhen:cailiao_137` | 玄阴珠 | powernum:1, mananum:1 | shuxingatt_12:1, soulatt:1, shuxingatt_07:1, threaten:1 |
| `yvanchuxiuzhen:cailiao_138` | 虚空石 | attnum:1, mananum:1 | thegreatvoid:1, chenmo:1, manaatt:1, thegreatvoid:1 |
| `yvanchuxiuzhen:cailiao_139` | 繁星浩宇 | mananum:1, soulnum:1 | haoyu:1, lingwen:1, shuxingatt_07:1, haoyu:1 |
| `yvanchuxiuzhen:cailiao_140` | 冥神珠 | powernum:1, jingnum:1 | ghost:1, summoningspeed:1, iceexplosion:1, qishi:1 |
| `yvanchuxiuzhen:cailiao_141` | 青藤毒素 | mananum:1 | sinomeninevine:1, shuxingatt_03:1, yvnxvan:1, sinomeninevine:1 |
| `yvanchuxiuzhen:cailiao_142` | 寒毒 | mananum:1 | coldtoxin:1, shuxingatt_09:1, confine:1, coldtoxin:1 |
| `yvanchuxiuzhen:cailiao_143` | 赤炼毒素 | mananum:1 | redrefining:1, yvnxvan:1, shuxingatt_04:1, redrefining:1 |
| `yvanchuxiuzhen:cailiao_144` | 烙毒毒素 | mananum:1 | cautery:1, shuxingatt_07:1, jvtong:1, cautery:1 |
| `yvanchuxiuzhen:cailiao_145` | 蛇纹毒素 | mananum:1 | snakevenom:1, shuxingatt_12:1, chenmo:1, snakevenom:1 |
| `yvanchuxiuzhen:cailiao_146` | 火毒毒素 | mananum:1 | firepoison:1, shuxingatt_04:1, zhongshang:1, firepoison:1 |
| `yvanchuxiuzhen:cailiao_161` | 玉石 | powernum:1, mananum:1, soulnum:1, souldefnum:1 | powerup:1, colddown:1 |
| `yvanchuxiuzhen:cailiao_162` | 珲黄玉 | powernum:1, mananum:1, soulnum:1, souldefnum:1 | powerup:1, colddown:1 |
| `yvanchuxiuzhen:cailiao_163` | 翠玉 | powernum:1, mananum:1, soulnum:1, souldefnum:1 | powerup:1, colddown:1 |
| `yvanchuxiuzhen:cailiao_164` | 宝华玉 | powernum:1, mananum:1, soulnum:1, souldefnum:1 | powerup:1, colddown:1 |
| `yvanchuxiuzhen:cailiao_165` | 滴松玉 | powernum:1, mananum:1, soulnum:1, souldefnum:1 | powerup:1, colddown:1 |
| `yvanchuxiuzhen:cailiao_166` | 葳蕤白玉 | powernum:1, mananum:1, soulnum:1, souldefnum:1 | powerup:1, colddown:1 |
| `yvanchuxiuzhen:cailiao_167` | 琼涟玉 | powernum:1, mananum:1, soulnum:1, souldefnum:1 | powerup:1, colddown:1 |
| `yvanchuxiuzhen:cailiao_168` | 璇音美玉 | powernum:1, mananum:1, soulnum:1, souldefnum:1 | powerup:1, colddown:1 |
| `yvanchuxiuzhen:cailiao_169` | 道合墨玉 | powernum:1, mananum:1, soulnum:1, souldefnum:1 | powerup:1, colddown:1 |
| `yvanchuxiuzhen:cailiao_171` | 灵布 | heanum:1, powernum:1, manadefnum:1 | charm:1, powerup:1, dawn:1 |
| `yvanchuxiuzhen:cailiao_172` | 韧麻 | heanum:1, powernum:1, manadefnum:1 | charm:1, powerup:1, dawn:1 |
| `yvanchuxiuzhen:cailiao_173` | 倚罗布 | heanum:1, powernum:1, manadefnum:1 | charm:1, powerup:1, dawn:1 |
| `yvanchuxiuzhen:cailiao_174` | 妆花缎 | heanum:1, powernum:1, manadefnum:1 | charm:1, powerup:1, dawn:1 |
| `yvanchuxiuzhen:cailiao_175` | 龙绡缎 | heanum:1, powernum:1, manadefnum:1 | charm:1, powerup:1, dawn:1 |
| `yvanchuxiuzhen:cailiao_176` | 牵花丝绸 | heanum:1, powernum:1, manadefnum:1 | charm:1, powerup:1, dawn:1 |
| `yvanchuxiuzhen:cailiao_177` | 金丝绒绸 | heanum:1, powernum:1, manadefnum:1 | charm:1, powerup:1, dawn:1 |
| `yvanchuxiuzhen:cailiao_178` | 浣花绫 | heanum:1, powernum:1, manadefnum:1 | charm:1, powerup:1, dawn:1 |
| `yvanchuxiuzhen:cailiao_179` | 千丝锦 | heanum:1, powernum:1, manadefnum:1 | charm:1, powerup:1, dawn:1 |
| `yvanchuxiuzhen:cailiao_181` | 一级妖丹 | — | qiling:1 |
| `yvanchuxiuzhen:cailiao_182` | 二级妖丹 | — | qiling:1 |
| `yvanchuxiuzhen:cailiao_183` | 三级妖丹 | — | qiling:1 |
| `yvanchuxiuzhen:cailiao_184` | 四级妖丹 | — | qiling:1 |
| `yvanchuxiuzhen:cailiao_185` | 五级妖丹 | — | qiling:1 |
| `yvanchuxiuzhen:cailiao_186` | 六级妖丹 | — | qiling:1 |
| `yvanchuxiuzhen:cailiao_187` | 七级妖丹 | — | qiling:1 |
| `yvanchuxiuzhen:cailiao_188` | 八级妖丹 | — | qiling:1 |
| `yvanchuxiuzhen:cailiao_189` | 九级妖丹 | — | qiling:1 |
| `yvanchuxiuzhen:cailiao_190` | 碎灵石 | — | — |
| `yvanchuxiuzhen:cailiao_191` | 一级灵石 | powernum:1, jingnum:1, mananum:1, soulnum:1 | — |
| `yvanchuxiuzhen:cailiao_192` | 二级灵石 | powernum:1, jingnum:1, mananum:1, soulnum:1 | — |
| `yvanchuxiuzhen:cailiao_193` | 三级灵石 | powernum:1, jingnum:1, mananum:1, soulnum:1 | — |
| `yvanchuxiuzhen:cailiao_194` | 四级灵石 | powernum:1, jingnum:1, mananum:1, soulnum:1 | — |
| `yvanchuxiuzhen:cailiao_195` | 五级灵石 | powernum:1, jingnum:1, mananum:1, soulnum:1 | — |
| `yvanchuxiuzhen:cailiao_196` | 六级灵石 | powernum:1, jingnum:1, mananum:1, soulnum:1 | — |
| `yvanchuxiuzhen:cailiao_197` | 七级灵石 | powernum:1, jingnum:1, mananum:1, soulnum:1 | — |
| `yvanchuxiuzhen:cailiao_198` | 八级灵石 | powernum:1, jingnum:1, mananum:1, soulnum:1 | — |
| `yvanchuxiuzhen:cailiao_199` | 九级灵石 | powernum:1, jingnum:1, mananum:1, soulnum:1 | — |
| `yvanchuxiuzhen:cailiao_200` | 血灵晶 | — | — |
| `yvanchuxiuzhen:cailiao_201` | 精铁锭 | attnum:1, attdefnum:1, mananum:1, manadefnum:1, armortoughness:1, attspeednum:1 | — |
| `yvanchuxiuzhen:cailiao_202` | 精钢锭 | attnum:1, attdefnum:1, mananum:1, manadefnum:1, armortoughness:1, attspeednum:1 | — |
| `yvanchuxiuzhen:cailiao_203` | 霜铁锭 | attnum:1, attdefnum:1, mananum:1, manadefnum:1, armortoughness:1, attspeednum:1 | — |
| `yvanchuxiuzhen:cailiao_204` | 霜金锭 | attnum:1, attdefnum:1, mananum:1, manadefnum:1, armortoughness:1, attspeednum:1 | — |
| `yvanchuxiuzhen:cailiao_205` | 寒潭精铁 | attnum:1, attdefnum:1, mananum:1, manadefnum:1, armortoughness:1, attspeednum:1 | — |
| `yvanchuxiuzhen:cailiao_206` | 黑曜合金 | attnum:1, attdefnum:1, mananum:1, manadefnum:1, armortoughness:1, attspeednum:1 | — |
| `yvanchuxiuzhen:cailiao_207` | 湛蓝精金 | attnum:1, attdefnum:1, mananum:1, manadefnum:1, armortoughness:1, attspeednum:1 | — |
| `yvanchuxiuzhen:cailiao_208` | 午银 | attnum:1, attdefnum:1, mananum:1, manadefnum:1, armortoughness:1, attspeednum:1 | — |
| `yvanchuxiuzhen:cailiao_209` | 辉耀庚金 | attnum:1, attdefnum:1, mananum:1, manadefnum:1, armortoughness:1, attspeednum:1 | — |
| `yvanchuxiuzhen:cailiao_211` | 玄铁锭 | attnum:1, attdefnum:1, mananum:1, manadefnum:1attribute | knockbacknum:1:attribute |
| `yvanchuxiuzhen:cailiao_212` | 玄钢锭 | attnum:1, attdefnum:1, mananum:1, manadefnum:1attribute | knockbacknum:1:attribute |
| `yvanchuxiuzhen:cailiao_213` | 陨铁锭 | attnum:1, attdefnum:1, mananum:1, manadefnum:1attribute | knockbacknum:1:attribute |
| `yvanchuxiuzhen:cailiao_214` | 陨钢锭 | attnum:1, attdefnum:1, mananum:1, manadefnum:1attribute | knockbacknum:1:attribute |
| `yvanchuxiuzhen:cailiao_215` | 炙焰铜 | attnum:1, attdefnum:1, mananum:1, manadefnum:1attribute | knockbacknum:1:attribute |
| `yvanchuxiuzhen:cailiao_216` | 山岳银 | attnum:1, attdefnum:1, mananum:1, manadefnum:1attribute | knockbacknum:1:attribute |
| `yvanchuxiuzhen:cailiao_217` | 百炼合金 | attnum:1, attdefnum:1, mananum:1, manadefnum:1attribute | knockbacknum:1:attribute |
| `yvanchuxiuzhen:cailiao_218` | 基质合金 | attnum:1, attdefnum:1, mananum:1, manadefnum:1attribute | knockbacknum:1:attribute |
| `yvanchuxiuzhen:cailiao_219` | 地脉精金 | attnum:1, attdefnum:1, mananum:1, manadefnum:1attribute | knockbacknum:1:attribute |
| `yvanchuxiuzhen:cailiao_220` | — | — | — |
| `yvanchuxiuzhen:cailiao_221` | 大风雷火 | powernum:1, mananum:1 | shuxingatt_04:1, shuxingatt_11:1 |
| `yvanchuxiuzhen:cailiao_222` | 八方炎火 | powernum:1, mananum:1 | shuxingatt_04:1, shuxingatt_11:1 |
| `yvanchuxiuzhen:cailiao_223` | 空爆烈火 | powernum:1, mananum:1 | shuxingatt_04:1, shuxingatt_11:1 |
| `yvanchuxiuzhen:cailiao_224` | 地裂罡火 | powernum:1, mananum:1 | shuxingatt_04:1, shuxingatt_11:1 |
| `yvanchuxiuzhen:cailiao_225` | 万劫烬火 | powernum:1, mananum:1 | shuxingatt_04:1, shuxingatt_11:1 |
| `yvanchuxiuzhen:cailiao_226` | 三昧真火 | powernum:1, mananum:1 | shuxingatt_04:1, shuxingatt_11:1 |
| `yvanchuxiuzhen:cailiao_227` | 修罗炽火 | powernum:1, mananum:1 | shuxingatt_04:1, shuxingatt_11:1 |
| `yvanchuxiuzhen:cailiao_228` | 太清天火 | powernum:1, mananum:1 | shuxingatt_04:1, shuxingatt_11:1 |
| `yvanchuxiuzhen:cailiao_229` | 炎阳精火 | powernum:1, mananum:1 | shuxingatt_04:1, shuxingatt_11:1 |
| `yvanchuxiuzhen:cailiao_230` | — | — | — |
| `yvanchuxiuzhen:cailiao_231` | 幽罗阴火 | powernum:1, mananum:1 | shuxingatt_04:1, shuxingatt_12:1 |
| `yvanchuxiuzhen:cailiao_232` | 紫微星火 | powernum:1, mananum:1 | shuxingatt_04:1, shuxingatt_12:1 |
| `yvanchuxiuzhen:cailiao_233` | 无忧业火 | powernum:1, mananum:1 | shuxingatt_04:1, shuxingatt_12:1 |
| `yvanchuxiuzhen:cailiao_234` | 碧落华火 | powernum:1, mananum:1 | shuxingatt_04:1, shuxingatt_12:1 |
| `yvanchuxiuzhen:cailiao_235` | 凋零魔火 | powernum:1, mananum:1 | shuxingatt_04:1, shuxingatt_12:1 |
| `yvanchuxiuzhen:cailiao_236` | 幽冥地火 | powernum:1, mananum:1 | shuxingatt_04:1, shuxingatt_12:1 |
| `yvanchuxiuzhen:cailiao_237` | 黯无玄火 | powernum:1, mananum:1 | shuxingatt_04:1, shuxingatt_12:1 |
| `yvanchuxiuzhen:cailiao_238` | 太阴浮火 | powernum:1, mananum:1 | shuxingatt_04:1, shuxingatt_12:1 |
| `yvanchuxiuzhen:cailiao_239` | 流星空火 | powernum:1, mananum:1 | shuxingatt_04:1, shuxingatt_12:1 |
| `yvanchuxiuzhen:cailiao_241` | 桃木 | attdefnum:1, attdefnum:1 | minecraft:smite:1, shuxingatt_03:1, lingtikiller:1, minecraft:smite:1 |
| `yvanchuxiuzhen:cailiao_242` | 血桃木 | attdefnum:1, attdefnum:1 | minecraft:smite:1, lingtikiller:1, vampire:1, minecraft:smite:1 |
| `yvanchuxiuzhen:cailiao_243` | 云雷锦 | powernum:1, manadefnum:1 | discharge:1, thunderdef:1, breakfree:1, discharge:1 |

## 3. 符箓道具与画符配方（道具 87 项，画符配方 47 项）

来源：`src/main/resources/content/fulu/items.json` 与 `drawing_recipes.json`。

### 3.1 符箓系统道具表

| 物品 ID | 中文名称 | 工厂标识 | 说明 / Tooltip |
| --- | --- | --- | --- |
| `fuluzhushablock` | 辰砂 | `block_item` | 把辰砂放在磨盘里磨制，可获得朱砂。 |
| `fuluzhushaitem` | 朱砂 | `item` | 辰砂在磨盘里磨制获得。 |
| `fuluhuangzhi` | 黄纸 | `item` | — |
| `fulufuzhi` | 符纸 | `item` | — |
| `motiao_01` | 黄阶墨 | `item` | — |
| `motiao_02` | 玄阶墨 | `item` | — |
| `motiao_03` | 地阶墨 | `item` | — |
| `motiao_04` | 天阶墨 | `item` | — |
| `itemfulu_01` | 风雷符 | `fulu:talisman_01` | 聚集范围内的敌人，并在一段时间后落雷，造成雷属性法术伤害。；符箓品阶越高，造成的伤害越高。 |
| `itemfulu_02` | 流火符 | `fulu:talisman_02` | 向前方持续喷射火焰。；符箓品阶越高，持续时间越长。 |
| `itemfulu_03` | 强压符 | `fulu:talisman_03` | 持续一段时间在周身造成风压，让生物无法靠近。；符箓品阶越高，持续时间越长。 |
| `itemfulu_04` | 血遁符 | `fulu:talisman_04` | 使用后弹飞周围生物，并恢复血量、短暂增加移动速度。；符箓品阶越高，移动速度就越快，恢复的血量也会多一些。 |
| `fulutexiao_05` | 剑气特效 | `fulu:projectile` | — |
| `itemfulu_05` | 剑符 | `fulu:talisman_05` | 射出一道剑气，造成物理伤害。；符箓品阶越高，伤害越高。 |
| `itemfulu_06` | 落雷符 | `fulu:talisman_06` | 一道闪电落在视角位置，造成范围雷属性法术伤害。；符箓品阶越高，伤害越高。 |
| `itemfulu_07` | 爆燃符 | `fulu:talisman_07` | 瞬间引燃前方六格范围内的生物。；符箓品阶越高，引燃等级越高。 |
| `itemfulu_08` | 风压符 | `fulu:talisman_08` | 瞬间推开前方范围的实体并给予点燃和减速。；符箓品阶越高，引燃和减速的持续时间越长。 |
| `itemfulu_09` | 浮空符 | `fulu:talisman_09` | 让前方范围的实体被弹飞升空。；符箓品阶越高，弹射高度越高。 |
| `itemfulu_10` | 百病缠身符 | `fulu:ranged_10` | 让命中的实体随机获得各种负面效果。；符箓品阶越高，实体获得的负面效果数量就越多。 |
| `itemfulu_11` | 遁甲符 | `fulu:talisman_11` | 短时间内为自身增加护盾（伤害吸收）和防御。；符箓品阶越高，护盾越厚。 |
| `itemfulu_12` | 雷暴符 | `fulu:talisman_12` | 让前方持续落雷，造成雷属性法术伤害。；符箓品阶越高，每道雷电的伤害就越高。 |
| `fulutexiao_46` | 火球特效 | `fulu:projectile` | — |
| `itemfulu_46` | 火球符 | `fulu:talisman_46` | 瞬间释放一枚火球，对命中区域造成小范围火属性法术伤害。；符箓品阶越高，伤害越高。 |
| `itemfulu_13` | 分型火球符 | `fulu:talisman_13` | 向前方发射精度不高的多个火球，造成火属性法术伤害。；符箓品阶越高，火球伤害越高。 |
| `itemfulu_14` | 空爆符 | `fulu:talisman_14` | 前方凭空爆炸，造成不会破坏方块的范围伤害。；符箓品阶越高，造成的伤害越高。 |
| `itemfulu_15` | 镇宅符 | `block_item` | 放置后，弹开范围内的实体。 |
| `itemfulu_16` | 替死符 | `item` | 【被动】可以免疫一次死亡并恢复一定血量。；符箓品阶越高，恢复的血量越多。 |
| `itemfulu_17` | 陨星符 | `fulu:talisman_17` | 以自身为中心，召唤一场陨石雨，陨石造成火属性法术伤害。；符箓品阶越高，伤害越高。 |
| `fulutexiao_17` | 陨石特效 | `fulu:projectile` | — |
| `itemfulu_18` | 神傀符 | `fulu:ranged_18` | 以自身精神力控制此符，消耗自身精力，对命中实体施加作用。；此符命中妖兽时，有几率使其驯服于发射符箓的玩家。；妖兽拥有的负面状态越多，驯服的几率越高，特别是被禁锢时。 |
| `itemfulu_19` | 万剑符 | `fulu:talisman_19` | 向前方持续射出多道剑气，造成物理伤害。；符箓品阶越高，伤害越高 |
| `fulutexiao_19` | 剑特效 | `fulu:projectile` | — |
| `itemfulu_20` | 煅生符 | `fulu:ranged_20` | 命中丹炉鼎炉可暂时增加其火力，提高炼制速度。；符箓品阶越高，火力提升越明显。 |
| `itemfulu_21` | 祛病符 | `fulu:talisman_21` | 当负面状态的等级小于符箓品阶*2时清除这个负面状态。；符箓品阶越高，就越能清除高级负面状态。 |
| `itemfulu_22` | 精血符 | `fulu:passive_22` | 【被动】当玩家血量低于10%时触发，立刻恢复一些血量，并给予移速buff。；符箓品阶越高，恢复的血量越多。 |
| `itemfulu_23` | 神护符 | `fulu:passive_23` | 【被动】玩家血量低于10%时触发，为玩家增加速度、力量、防御和护盾。；符箓品阶越高，增加的速度、力量、防御和护盾就越强。 |
| `itemfulu_24` | 狱火符 | `fulu:talisman_24` | 在自身周围形成火焰旋风，对靠近的敌人造成火属性法术伤害。；符箓品阶越高，伤害越高。 |
| `itemfulu_25` | 神行符 | `fulu:talisman_25` | 短暂增加自身移动速度和攻击速度。；符箓品阶越高，增益越高。 |
| `itemfulu_26` | 神压符 | `fulu:talisman_26` | 召唤一只大手向前拍去，造成范围土属性法术伤害。；符箓品阶越高，伤害越高。 |
| `itemfulu_27` | 剑魂符 | `fulu:talisman_27` | 召唤4个剑魂存在10秒，剑魂会对范围内生物造成物理伤害。；符箓品阶越高，剑魂伤害越高。 |
| `itemfulu_28` | 灵光符 | `fulu:ranged_28` | 命中实体使其发光，持续一段时间。；符箓品阶越高，持续时间越长。 |
| `fulutexiao_29` | 丝线特效 | `fulu:projectile` | — |
| `itemfulu_29` | 丝缕缠符 | `fulu:talisman_29` | 命中实体使其减速一大段时间。；符箓品阶越高，减速时间越长。 |
| `itemfulu_30` | 荫翠符 | `fulu:talisman_30` | 催熟前方范围内的植物。 |
| `itemfulu_31` | 颠阴倒阳符 | `fulu:talisman_31` | 加速时间流逝，持续时间一分钟。；符箓品阶越高，时间流逝速度越快。 |
| `fulutexiao_32` | 烈爆特效 | `fulu:projectile` | — |
| `itemfulu_32` | 烈爆符 | `fulu:talisman_32` | 命中地点爆炸，溅射出的部分也会产生爆炸，造成火属性法术伤害。；符箓品阶越高，伤害越高。 |
| `itemfulu_33` | 镇尸符 | `fulu:ranged_33` | 命中目标禁锢其一段时间，对不死族延长三倍效果。；符箓品阶越高，持续时间越久。 |
| `itemfulu_34` | 命轮符 | `fulu:talisman_34` | 命中方块或实体后，持续一段时间对周围生物产生吸力并持续造成暗属性法术伤害。；符箓品阶越高，伤害越高。 |
| `itemfulu_35` | 借命符 | `fulu:ranged_35` | 命中敌人后，让自身的血量百分比与敌人的血量百分比相同，如果自身等级高于敌人，则敌人血量扣除 等级差% 点血量。 |
| `itemfulu_36` | 五鬼搬财符 | `fulu:talisman_36` | 把地下的矿石吸上来并掉落。；符箓品阶越高，吸取的深度越深。 |
| `itemfulu_37` | 轮回符 | `fulu:reincarnation_37` | 右键确认，第四次右键后重入轮回。 |
| `itemfulu_38` | 水龙符 | `fulu:talisman_38` | 在命中位置召唤水龙，造成水属性法术伤害。；符箓品阶越高，伤害越高。 |
| `itemfulu_39` | 龟息符 | `fulu:talisman_39` | 获得一段时间水下呼吸。；符箓品阶越高，持续时间越久。 |
| `itemfulu_40` | 冰盾符 | `fulu:talisman_40` | 对自身使用，使用后对大范围的实体进行嘲讽，同时给予自身高强度的护盾和防御。；符箓品阶越高，护盾越厚。 |
| `itemfulu_41` | 惊庭五雷符 | `fulu:ranged_41` | 命中敌人，敌人将遭遇五轮雷电轰炸。；符箓品阶越高，伤害越高。 |
| `fulutexiao_42` | 黄阶连爆符 | `block_item` | — |
| `itemfulu_42` | 连爆符 | `fulu:explosive_42_item` | 放置后遇到火焰、爆炸、红石就会爆炸。 |
| `fulutexiao_4202` | 玄阶连爆符 | `block_item` | — |
| `fulutexiao_4203` | 地阶连爆符 | `block_item` | — |
| `fulutexiao_4204` | 天阶连爆符 | `block_item` | — |
| `itemfulu_43` | 震山符 | `fulu:talisman_43` | 前方一定范围内方块被破坏掉落。；符箓品阶越高，破坏的范围越大。 |
| `itemfulu_44` | 云灵符 | `fulu:talisman_44` | 召唤一只重甲云灵。；符箓品阶越高，云灵属性越强。 |
| `fulutexiao_45` | 火炮特效 | `fulu:projectile` | — |
| `itemfulu_45` | 炮符 | `fulu:talisman_45` | 符箓犹如炮弹一样射出，造成范围火属性伤害并弹飞周围生物。；符箓品阶越高，伤害越高。 |
| `chuancheng` | 传承之光 | `fulu:inheritance` | — |
| `itemfulu_47` | 连锁附魂符 | `fulu:talisman_47` | 【镐】连锁挖矿，附魔等级越高，连锁范围越大。；主手手持此符，右键对副手的镐子附上连锁采集附魔。 |
| `fushengdan` | 浮生丹 | `fulu:reincarnation_pill` | 服下后重入轮回，重置修炼并清除身上的物品。 |
| `itemfulu_48` | 开灵附魂符 | `fulu:talisman_48` | 【斧、镐、铲、锄】可以让工具拥有自动开采的能力。；主手手持此符，副手拿着工具，然后右键即可对工具附魔。 |
| `itemfulu_49` | 穿石附魂符 | `fulu:talisman_49` | 【镐】提高开采速度，并且可以开采非最底层的基岩。；主手手持此符，副手拿着镐子，然后右键即可对镐子附魔。 |
| `itemfulu_50` | 收纳符 | `item` | 身上携带此符箓时，潜行状态下右键点击妖兽尸体，可以整体封印进符箓中带走。 |
| `itemfulu_5001` | 收纳符 | `fulu:corpse_seal` | 手持此符右键地面，可以放下符箓中的妖兽尸体，然后此符就会消失。 |
| `yanhuiitem` | 烟灰 | `item` | 制作墨条的基础材料；用铁压力板和铁锭，在工作台处制作烧灰架；在烧灰架中放入任意原木，并用打火石点燃；在点燃的烧灰架上方数格高位置放置一个平整底面的方块，就可以收集到烟灰了 |
| `yanhui_01` | 烟灰 | `block_item` | — |
| `yanhui_02` | 烟灰 | `block_item` | — |
| `yanhui_03` | 烟灰 | `block_item` | — |
| `yanhui_04` | 烟灰 | `block_item` | — |
| `yanhui_05` | 烟灰 | `block_item` | — |
| `yanhui_06` | 烟灰 | `block_item` | — |
| `yanhui_07` | 烟灰 | `block_item` | — |
| `yanhui_08` | 烟灰 | `block_item` | — |
| `motiao_0101` | 黄阶墨料坯 | `item` | 墨条的料坯，在工作台处分割成黄阶墨条。；在铁锅或砂锅中制作，配方：；一个壳类或骨类的1到10级妖兽材料；一个皮类或鳞类的1到10级妖兽材料；一个爪类或牙类的1到10级妖兽材料；烟灰三捧以及朱砂三份 |
| `motiao_0201` | 玄阶墨料坯 | `item` | 墨条的料坯，在工作台处与青金石一起分割成玄阶墨条。；在铁锅或砂锅中制作，配方：；一个壳类或骨类的11到20级妖兽材料；一个皮类或鳞类的11到20级妖兽材料；一个爪类或牙类的11到20级妖兽材料；烟灰三捧以及朱砂三份 |
| `motiao_0301` | 地阶墨料坯 | `item` | 墨条的料坯，在工作台处与银元宝一起分割成地阶墨条。；在铁锅或砂锅中制作，配方：；一个壳类或骨类的21到30级妖兽材料；一个皮类或鳞类的21到30级妖兽材料；一个爪类或牙类的21到30级妖兽材料；烟灰三捧以及朱砂三份 |
| `motiao_0401` | 天阶墨料坯 | `item` | 墨条的料坯，在工作台处与金元宝或金锭一起分割成天阶墨条。；在铁锅或砂锅中制作，配方：；一个壳类或骨类的31到40级妖兽材料；一个皮类或鳞类的31到40级妖兽材料；一个爪类或牙类的31到40级妖兽材料；烟灰三捧以及朱砂三份 |
| `huafutai` | 画符台 | `block_item` | — |
| `huafushaohui` | 烧灰架 | `block_item` | — |

### 3.2 画符配方表

| 成品 ID | 中文名称 | 头笔 (head) | 心笔 (core) | 灵墨消耗 (ink) |
| --- | --- | --- | --- | --- |
| `yvanchuxiuzhen:itemfulu_01` | 风雷符 | 1 | 1 | 2 |
| `yvanchuxiuzhen:itemfulu_02` | 流火符 | 1 | 2 | 5 |
| `yvanchuxiuzhen:itemfulu_03` | 强压符 | 1 | 3 | 4 |
| `yvanchuxiuzhen:itemfulu_04` | 血遁符 | 1 | 5 | 2 |
| `yvanchuxiuzhen:itemfulu_05` | 剑符 | 1 | 8 | 2 |
| `yvanchuxiuzhen:itemfulu_06` | 落雷符 | 2 | 1 | 1 |
| `yvanchuxiuzhen:itemfulu_07` | 爆燃符 | 2 | 2 | 4 |
| `yvanchuxiuzhen:itemfulu_08` | 风压符 | 2 | 3 | 2 |
| `yvanchuxiuzhen:itemfulu_46` | 火球符 | 3 | 2 | 1 |
| `yvanchuxiuzhen:itemfulu_09` | 浮空符 | 3 | 3 | 2 |
| `yvanchuxiuzhen:itemfulu_10` | 百病缠身符 | 3 | 4 | 5 |
| `yvanchuxiuzhen:itemfulu_11` | 遁甲符 | 3 | 6 | 4 |
| `yvanchuxiuzhen:itemfulu_12` | 雷暴符 | 4 | 1 | 5 |
| `yvanchuxiuzhen:itemfulu_13` | 分型火球符 | 4 | 2 | 8 |
| `yvanchuxiuzhen:itemfulu_14` | 空爆符 | 4 | 3 | 2 |
| `yvanchuxiuzhen:itemfulu_15` | 镇宅符 | 4 | 4 | 8 |
| `yvanchuxiuzhen:itemfulu_16` | 替死符 | 4 | 5 | 16 |
| `yvanchuxiuzhen:itemfulu_17` | 陨星符 | 4 | 6 | 8 |
| `yvanchuxiuzhen:itemfulu_18` | 神傀符 | 4 | 7 | 4 |
| `yvanchuxiuzhen:itemfulu_19` | 万剑符 | 4 | 8 | 8 |
| `yvanchuxiuzhen:itemfulu_20` | 煅生符 | 5 | 2 | 8 |
| `yvanchuxiuzhen:itemfulu_21` | 祛病符 | 5 | 4 | 8 |
| `yvanchuxiuzhen:itemfulu_22` | 精血符 | 5 | 5 | 10 |
| `yvanchuxiuzhen:itemfulu_23` | 神护符 | 5 | 6 | 10 |
| `yvanchuxiuzhen:itemfulu_24` | 狱火符 | 6 | 2 | 4 |
| `yvanchuxiuzhen:itemfulu_25` | 神行符 | 6 | 3 | 4 |
| `yvanchuxiuzhen:itemfulu_26` | 神压符 | 6 | 6 | 4 |
| `yvanchuxiuzhen:itemfulu_27` | 剑魂符 | 6 | 7 | 4 |
| `yvanchuxiuzhen:itemfulu_19` | 万剑符 | 6 | 8 | 8 |
| `yvanchuxiuzhen:itemfulu_28` | 灵光符 | 7 | 1 | 2 |
| `yvanchuxiuzhen:itemfulu_29` | 丝缕缠符 | 7 | 4 | 2 |
| `yvanchuxiuzhen:itemfulu_30` | 荫翠符 | 7 | 5 | 3 |
| `yvanchuxiuzhen:itemfulu_31` | 颠阴倒阳符 | 7 | 8 | 12 |
| `yvanchuxiuzhen:itemfulu_32` | 烈爆符 | 8 | 2 | 4 |
| `yvanchuxiuzhen:itemfulu_33` | 镇尸符 | 8 | 7 | 6 |
| `yvanchuxiuzhen:itemfulu_34` | 命轮符 | 9 | 3 | 1 |
| `yvanchuxiuzhen:itemfulu_35` | 借命符 | 9 | 4 | 8 |
| `yvanchuxiuzhen:itemfulu_36` | 五鬼搬财符 | 9 | 7 | 2 |
| `yvanchuxiuzhen:itemfulu_37` | 轮回符 | 9 | 8 | 20 |
| `yvanchuxiuzhen:itemfulu_38` | 水龙符 | 10 | 3 | 6 |
| `yvanchuxiuzhen:itemfulu_39` | 龟息符 | 10 | 4 | 4 |
| `yvanchuxiuzhen:itemfulu_40` | 冰盾符 | 10 | 6 | 4 |
| `yvanchuxiuzhen:itemfulu_41` | 惊庭五雷符 | 11 | 1 | 12 |
| `yvanchuxiuzhen:itemfulu_42` | 连爆符 | 11 | 2 | 2 |
| `yvanchuxiuzhen:itemfulu_43` | 震山符 | 11 | 6 | 1 |
| `yvanchuxiuzhen:itemfulu_44` | 云灵符 | 11 | 7 | 4 |
| `yvanchuxiuzhen:itemfulu_45` | 炮符 | 11 | 8 | 4 |

## 4. 法宝、武器与护甲（物品 288 项，护甲材质 34 套）

来源：`src/main/resources/content/equipment/items.json` 与 `armor_materials.json`。

### 4.1 装备、武器与法宝物品表

| 物品 ID | 中文名称 | 工厂类型 | 子类 / 护甲材质 | 排序 / 备注 |
| --- | --- | --- | --- | --- |
| `weaponsword_01` | 精铁剑 | `tool` | sword | order=780 |
| `weaponsword_02` | 精钢剑 | `tool` | sword | order=781 |
| `weaponsword_03` | 寒铁剑 | `tool` | sword | order=782 |
| `weaponsword_04` | 寒锋剑 | `tool` | sword | order=783 |
| `weaponsword_05` | 三才剑 | `tool` | sword | order=784 |
| `weaponsword_06` | 轮回剑 | `tool` | sword | order=785 |
| `weaponsword_07` | 五行八卦剑 | `tool` | sword | order=786 |
| `weaponsword_08` | 阴阳两仪剑 | `tool` | sword | order=787 |
| `weaponsword_09` | 太初合道剑 | `tool` | sword | order=788 |
| `weaponwoodsword_01` | 雕纹木剑 | `tool` | sword | order=789 |
| `weaponwoodsword_02` | 桃木剑 | `tool` | sword | order=790 |
| `weaponwoodsword_03` | 乌木剑 | `tool` | sword | order=791 |
| `weaponwoodsword_04` | 血桃木剑 | `tool` | sword | order=792 |
| `weaponwoodsword_05` | 雷击木剑 | `tool` | sword | order=793 |
| `weaponwoodsword_06` | 心泉剑 | `tool` | sword | order=794 |
| `weaponwoodsword_07` | 回风剑 | `tool` | sword | order=795 |
| `weaponwoodsword_08` | 雀鸣剑 | `tool` | sword | order=796 |
| `weaponwoodsword_09` | 游龙剑 | `tool` | sword | order=797 |
| `weaponepee_01` | 玄铁巨剑 | `tool` | sword | order=798 |
| `weaponepee_02` | 玄钢巨剑 | `tool` | sword | order=799 |
| `weaponepee_03` | 陨铁巨剑 | `tool` | sword | order=800 |
| `weaponepee_04` | 陨钢巨剑 | `tool` | sword | order=801 |
| `weaponepee_05` | 熔融巨剑 | `tool` | sword | order=802 |
| `weaponepee_06` | 山岳巨剑 | `tool` | sword | order=803 |
| `weaponepee_07` | 百炼巨剑 | `tool` | sword | order=804 |
| `weaponepee_08` | 基石巨剑 | `tool` | sword | order=805 |
| `weaponepee_09` | 地脉巨剑 | `tool` | sword | order=806 |
| `flyinginstrument_0101` | 飞叶飞行法器 | `equipment:flyinginstrument_0101` | — | order=923 |
| `flyinginstrument_0201` | 银盘飞行法器 | `equipment:flyinginstrument_0201` | — | order=924 |
| `flyinginstrument_0301` | 花瓣飞行法器 | `equipment:flyinginstrument_0301` | — | order=925 |
| `flyinginstrument_0401` | 飞舟 | `equipment:flyinginstrument_0401` | — | order=926 |
| `flyinginstrument_0501` | 千纸鹤 | `equipment:flyinginstrument_0501` | — | order=927 |
| `flyinginstrument_0601` | 木鱼飞行法器 | `equipment:flyinginstrument_0601` | — | order=928 |
| `flyinginstrument_0701` | 飞毯 | `equipment:flyinginstrument_0701` | — | order=929 |
| `flyinginstrument_0801` | 御风舟 | `equipment:flyinginstrument_0801` | — | order=930 |
| `weaponspear_01` | 红缨枪 | `tool` | sword | order=991 |
| `weaponspear_02` | 决铁枪 | `tool` | sword | order=992 |
| `weaponspear_03` | 湍流枪 | `tool` | sword | order=993 |
| `weaponspear_04` | 寒杀枪 | `tool` | sword | order=994 |
| `weaponspear_05` | 破空枪 | `tool` | sword | order=995 |
| `weaponspear_06` | 陨星枪 | `tool` | sword | order=996 |
| `weaponspear_07` | 甲皇枪 | `tool` | sword | order=997 |
| `weaponspear_08` | 神源枪 | `tool` | sword | order=998 |
| `weaponspear_09` | 混元枪 | `tool` | sword | order=999 |
| `weaponspeedbow_01` | 风语弓 | `equipment:weaponspeedbow_01` | sword | order=1010 |
| `weaponspeedbow_02` | 破风弓 | `equipment:weaponspeedbow_02` | sword | order=1011 |
| `weaponspeedbow_03` | 羚角弓 | `equipment:weaponspeedbow_03` | sword | order=1012 |
| `weaponspeedbow_04` | 月虎弓 | `equipment:weaponspeedbow_04` | sword | order=1013 |
| `weaponspeedbow_05` | 释影弓 | `equipment:weaponspeedbow_05` | sword | order=1014 |
| `weaponspeedbow_06` | 瞬雷弓 | `equipment:weaponspeedbow_06` | sword | order=1015 |
| `weaponspeedbow_07` | 元合弓 | `equipment:weaponspeedbow_07` | sword | order=1016 |
| `weaponspeedbow_08` | 万宝弓 | `equipment:weaponspeedbow_08` | sword | order=1017 |
| `weaponspeedbow_09` | 重明弓 | `equipment:weaponspeedbow_09` | sword | order=1018 |
| `weaponlongbow_01` | 蓝羽长弓 | `equipment:weaponlongbow_01` | sword | order=1019 |
| `weaponlongbow_02` | 湍流长弓 | `equipment:weaponlongbow_02` | sword | order=1020 |
| `weaponlongbow_03` | 硬角长弓 | `equipment:weaponlongbow_03` | sword | order=1021 |
| `weaponlongbow_04` | 冰魔长弓 | `equipment:weaponlongbow_04` | sword | order=1022 |
| `weaponlongbow_05` | 丹鹰长弓 | `equipment:weaponlongbow_05` | sword | order=1023 |
| `weaponlongbow_06` | 诡锥长弓 | `equipment:weaponlongbow_06` | sword | order=1024 |
| `weaponlongbow_07` | 翠鸣长弓 | `equipment:weaponlongbow_07` | sword | order=1025 |
| `weaponlongbow_08` | 金乌长弓 | `equipment:weaponlongbow_08` | sword | order=1026 |
| `weaponlongbow_09` | 辉耀长弓 | `equipment:weaponlongbow_09` | sword | order=1027 |
| `fuchen` | 拂尘 | `equipment:fuchen` | — | order=1028 |
| `weaponhossu_01` | 启灵拂尘 | `tool` | sword | order=1029 |
| `weaponhossu_02` | 聚灵拂尘 | `equipment:weaponhossu_02` | tiered | order=1030 |
| `weaponhossu_03` | 灵桥拂尘 | `equipment:weaponhossu_03` | tiered | order=1031 |
| `weaponhossu_04` | 化露拂尘 | `equipment:weaponhossu_04` | tiered | order=1032 |
| `weaponhossu_05` | 幻烟拂尘 | `equipment:weaponhossu_05` | tiered | order=1033 |
| `weaponhossu_06` | 凌虚拂尘 | `equipment:weaponhossu_06` | tiered | order=1034 |
| `weaponhossu_07` | 皓月拂尘 | `equipment:weaponhossu_07` | tiered | order=1035 |
| `weaponhossu_08` | 残阳拂尘 | `equipment:weaponhossu_08` | tiered | order=1036 |
| `weaponhossu_09` | 太虚拂尘 | `equipment:weaponhossu_09` | tiered | order=1037 |
| `weaponbroadsword_01` | 环首刀 | `tool` | sword | order=1038 |
| `weaponbroadsword_02` | 寒光环首刀 | `tool` | sword | order=1039 |
| `weaponbroadsword_03` | 骤风环首刀 | `tool` | sword | order=1040 |
| `weaponbroadsword_04` | 寂峦环首刀 | `tool` | sword | order=1041 |
| `weaponbroadsword_05` | 冰流环首刀 | `tool` | sword | order=1042 |
| `weaponbroadsword_06` | 飞云环首刀 | `tool` | sword | order=1043 |
| `weaponbroadsword_07` | 火雨环首刀 | `tool` | sword | order=1044 |
| `weaponbroadsword_08` | 皓月环首刀 | `tool` | sword | order=1045 |
| `weaponbroadsword_09` | 灼阳环首刀 | `tool` | sword | order=1046 |
| `fabao_001` | 板砖 | `equipment:fabao_001` | — | order=1047 |
| `fabao_002` | 青石砖 | `equipment:fabao_002` | — | order=1048 |
| `fabao_003` | 毒囊 | `equipment:fabao_003` | — | order=1049 |
| `fabao_004` | 飞蝗石 | `equipment:fabao_004` | — | order=1050 |
| `fabao_005` | 飞刺 | `equipment:fabao_005` | — | order=1051 |
| `fabao_006` | 十字标 | `equipment:fabao_006` | — | order=1052 |
| `fabao_007` | 蝴蝶标 | `equipment:fabao_007` | — | order=1053 |
| `fabao_008` | 飞刀 | `equipment:fabao_008` | — | order=1054 |
| `fabao_010huoyan` | 覆火葫芦火焰 | `equipment:fabao_010huoyan` | — | order=1058 |
| `fabao_010` | 覆火葫芦 | `equipment:fabao_010` | — | order=1059；鼠标右键点击释放存储的火焰，潜行状态下鼠标右键点击吸收前方一定范围的火焰。；法宝等级越高，能吸收的火焰等级也就越高。 |
| `headornaments_01` | 木雕头簪 | `item` | — | order=1060 |
| `headornaments_02` | 烁光头簪 | `item` | — | order=1061 |
| `headornaments_03` | 镶玉头簪 | `item` | — | order=1062 |
| `headornaments_04` | 梅花琉璃簪 | `item` | — | order=1063 |
| `headornaments_05` | 八宝翡翠簪 | `item` | — | order=1064 |
| `headornaments_06` | 金丝明珠簪 | `item` | — | order=1065 |
| `headornaments_07` | 双衔齐飞簪 | `item` | — | order=1066 |
| `headornaments_08` | 晶玉华光簪 | `item` | — | order=1067 |
| `headornaments_09` | 鎏金镶翅簪 | `item` | — | order=1068 |
| `necklaceornaments_01` | 镂空项坠 | `item` | — | order=1069 |
| `necklaceornaments_02` | 衔珠项坠 | `item` | — | order=1070 |
| `necklaceornaments_03` | 玲珑项坠 | `item` | — | order=1071 |
| `necklaceornaments_04` | 银凤镂花项坠 | `item` | — | order=1072 |
| `necklaceornaments_05` | 碧玉藤花项坠 | `item` | — | order=1073 |
| `necklaceornaments_06` | 宝蓝辉璀项坠 | `item` | — | order=1074 |
| `necklaceornaments_07` | 镶宝玲珑项坠 | `item` | — | order=1075 |
| `necklaceornaments_08` | 赤金凤尾项坠 | `item` | — | order=1076 |
| `necklaceornaments_09` | 葳蕤曳光项坠 | `item` | — | order=1077 |
| `handornaments_01` | 美玉手镯 | `item` | — | order=1078 |
| `handornaments_02` | 繁花手镯 | `item` | — | order=1079 |
| `handornaments_03` | 碎霜手镯 | `item` | — | order=1080 |
| `handornaments_04` | 慧心静气镯 | `item` | — | order=1081 |
| `handornaments_05` | 菱花嵌翡镯 | `item` | — | order=1082 |
| `handornaments_06` | 鹊翎金雕镯 | `item` | — | order=1083 |
| `handornaments_07` | 宝玉雕光镯 | `item` | — | order=1084 |
| `handornaments_08` | 玲花镶金镯 | `item` | — | order=1085 |
| `handornaments_09` | 凤翅金鳞镯 | `item` | — | order=1086 |
| `beltornaments_01` | 青云佩 | `item` | — | order=1087 |
| `beltornaments_02` | 双兽纹玉佩 | `item` | — | order=1088 |
| `beltornaments_03` | 鸳鸯同心如意佩 | `item` | — | order=1089 |
| `beltornaments_04` | 青玉镂雕牡丹佩 | `item` | — | order=1090 |
| `beltornaments_05` | 碧玉滕花佩 | `item` | — | order=1091 |
| `beltornaments_06` | 白玉螭纹佩 | `item` | — | order=1092 |
| `beltornaments_07` | 冰花芙蓉佩 | `item` | — | order=1093 |
| `beltornaments_08` | 龙纹祥云佩 | `item` | — | order=1094 |
| `beltornaments_09` | 墨玉镶珠龙纹佩 | `item` | — | order=1095 |
| `shipintai` | 饰品制作台 | `block_item` | — | order=1096 |
| `gongjv_011` | 精铁斧 | `tool` | axe | order=1608 |
| `gongjv_012` | 精钢斧 | `tool` | axe | order=1609 |
| `gongjv_013` | 霜铁斧 | `tool` | axe | order=1610 |
| `gongjv_014` | 霜金斧 | `tool` | axe | order=1611 |
| `gongjv_015` | 寒潭精铁斧 | `tool` | axe | order=1612 |
| `gongjv_016` | 黑曜合金斧 | `tool` | axe | order=1613 |
| `gongjv_017` | 湛蓝精金斧 | `tool` | axe | order=1614 |
| `gongjv_018` | 午银斧 | `tool` | axe | order=1615 |
| `gongjv_019` | 辉耀庚金斧 | `tool` | axe | order=1616 |
| `gongjv_021` | 玄铁镐 | `tool` | pickaxe | order=1617 |
| `gongjv_022` | 玄钢镐 | `tool` | pickaxe | order=1618 |
| `gongjv_023` | 陨铁镐 | `tool` | pickaxe | order=1619 |
| `gongjv_024` | 陨钢镐 | `tool` | pickaxe | order=1620 |
| `gongjv_025` | 炙焰铜镐 | `tool` | pickaxe | order=1621 |
| `gongjv_026` | 山岳银镐 | `tool` | pickaxe | order=1622 |
| `gongjv_027` | 百炼合金镐 | `tool` | pickaxe | order=1623 |
| `gongjv_028` | 基质合金镐 | `tool` | pickaxe | order=1624 |
| `gongjv_029` | 地脉精金镐 | `tool` | pickaxe | order=1625 |
| `gongjv_008` | 采药锄 | `equipment:gongjv_008` | shovel | order=1680；可以采集花草的工具，右键花草使用。 |
| `fabao_011` | 飓风扇 | `equipment:fabao_011` | sword | order=1683；右键吹出一阵强风，吹飞前面范围的敌方实体，并造成法术伤害；潜行右键则直接弹开自身周围的实体，并造成法术伤害。 |
| `fabao_012` | 迷迭扇 | `equipment:fabao_012` | sword | order=1684；右键时前方范围的动物开始发情，潜行右键时使前方范围的敌方实体陷入幻术中。 |
| `fabao_013` | 穿界古镜 | `equipment:fabao_013` | sword | order=1685 |
| `fabao_014` | 明光镜 | `equipment:fabao_014` | — | order=1686；右键释放一束光线，对命中的敌方实体造成光属性法术伤害。潜行右键则对前方敌方实体添加减速状态。 |
| `fabao_015` | 明心镜 | `tool` | sword | order=1687 |
| `clothes_01_helmet` | 小二服装 帽子 | `armor` | clothes_01 (HELMET) | order=1689 |
| `clothes_01_chestplate` | 小二服装 上衣 | `armor` | clothes_01 (CHESTPLATE) | order=1690 |
| `clothes_01_leggings` | 小二服装 裤子 | `armor` | clothes_01 (LEGGINGS) | order=1691 |
| `clothes_01_boots` | 小二服装 布鞋 | `armor` | clothes_01 (BOOTS) | order=1692 |
| `clothes_02_helmet` | 厨师服装 头带 | `armor` | clothes_02 (HELMET) | order=1693 |
| `clothes_02_chestplate` | 厨师服装 上衣 | `armor` | clothes_02 (CHESTPLATE) | order=1694 |
| `clothes_02_leggings` | 厨师服装 裤子 | `armor` | clothes_02 (LEGGINGS) | order=1695 |
| `clothes_02_boots` | 厨师服装 布鞋 | `armor` | clothes_02 (BOOTS) | order=1696 |
| `clothes_03_helmet` | 青衣 发卡 | `armor` | clothes_03 (HELMET) | order=1697 |
| `clothes_03_chestplate` | 青衣 上衣 | `armor` | clothes_03 (CHESTPLATE) | order=1698 |
| `clothes_03_leggings` | 青衣 裤子 | `armor` | clothes_03 (LEGGINGS) | order=1699 |
| `clothes_03_boots` | 青衣 靴子 | `armor` | clothes_03 (BOOTS) | order=1700 |
| `clothes_04_helmet` | 马褂长袍 帽子 | `armor` | clothes_04 (HELMET) | order=1701 |
| `clothes_04_chestplate` | 马褂长袍 马褂 | `armor` | clothes_04 (CHESTPLATE) | order=1702 |
| `clothes_04_leggings` | 马褂长袍 裤子 | `armor` | clothes_04 (LEGGINGS) | order=1703 |
| `clothes_04_boots` | 马褂长袍 靴子 | `armor` | clothes_04 (BOOTS) | order=1704 |
| `clothes_06_helmet` | 南海商盟制式服装 帽子 | `equipment:clothes_06_helmet` | clothes_06 (HELMET) | order=1705 |
| `clothes_06_chestplate` | 南海商盟制式服装 上衣 | `armor` | clothes_06 (CHESTPLATE) | order=1706 |
| `clothes_06_leggings` | 南海商盟制式服装 裤子 | `armor` | clothes_06 (LEGGINGS) | order=1707 |
| `clothes_06_boots` | 南海商盟制式服装 靴子 | `armor` | clothes_06 (BOOTS) | order=1708 |
| `fabao_016` | 采血刀 | `equipment:fabao_016` | sword | order=1767；用此刀攻击生物，使其流血。；只能对没有修为的生物放血。；潜行状态下手持此物右键，即可采集自身的精血。 |
| `jingxve` | 精血 | `equipment:jingxve` | — | order=1773 |
| `fabao_017` | 摄虫网 | `equipment:fabao_017` | — | order=1779 |
| `gongjvshechu` | 开灵 | `equipment:gongjvshechu` | — | order=1882 |
| `clothes_07_helmet` | 夜行衣 蒙面 | `armor` | clothes_07 (HELMET) | order=1890 |
| `clothes_07_chestplate` | 夜行衣 上衣 | `armor` | clothes_07 (CHESTPLATE) | order=1891 |
| `clothes_07_leggings` | 夜行衣 绑腿 | `armor` | clothes_07 (LEGGINGS) | order=1892 |
| `clothes_07_boots` | 夜行衣 靴子 | `armor` | clothes_07 (BOOTS) | order=1893 |
| `clothes_08_helmet` | 斗笠刺客 斗笠 | `equipment:clothes_08_helmet` | clothes_08 (HELMET) | order=1894 |
| `clothes_08_chestplate` | 斗笠刺客 上衣 | `equipment:clothes_08_chestplate` | clothes_08 (CHESTPLATE) | order=1895 |
| `clothes_08_leggings` | 斗笠刺客 绑腿 | `equipment:clothes_08_leggings` | clothes_08 (LEGGINGS) | order=1896 |
| `clothes_08_boots` | 斗笠刺客 靴子 | `equipment:clothes_08_boots` | clothes_08 (BOOTS) | order=1897 |
| `clothes_09_helmet` | 金棕道袍 头冠 | `equipment:clothes_09_helmet` | clothes_09 (HELMET) | order=1898 |
| `clothes_09_chestplate` | 金棕道袍 上衣 | `equipment:clothes_09_chestplate` | clothes_09 (CHESTPLATE) | order=1899 |
| `clothes_09_leggings` | 金棕道袍 长裤 | `equipment:clothes_09_leggings` | clothes_09 (LEGGINGS) | order=1900 |
| `clothes_09_boots` | 金棕道袍 靴子 | `equipment:clothes_09_boots` | clothes_09 (BOOTS) | order=1901 |
| `clothes_10_helmet` | 黄色道士长袍 头冠 | `equipment:clothes_10_helmet` | clothes_10 (HELMET) | order=1902 |
| `clothes_10_chestplate` | 黄色道士长袍 上衣 | `equipment:clothes_10_chestplate` | clothes_10 (CHESTPLATE) | order=1903 |
| `clothes_10_leggings` | 黄色道士长袍 绑腿 | `equipment:clothes_10_leggings` | clothes_10 (LEGGINGS) | order=1904 |
| `clothes_10_boots` | 黄色道士长袍 布鞋 | `equipment:clothes_10_boots` | clothes_10 (BOOTS) | order=1905 |
| `clothes_11_helmet` | 蓝色道士长袍 头冠 | `equipment:clothes_11_helmet` | clothes_11 (HELMET) | order=1906 |
| `clothes_11_chestplate` | 蓝色道士长袍 上衣 | `equipment:clothes_11_chestplate` | clothes_11 (CHESTPLATE) | order=1907 |
| `clothes_11_leggings` | 蓝色道士长袍 绑腿 | `equipment:clothes_11_leggings` | clothes_11 (LEGGINGS) | order=1908 |
| `clothes_11_boots` | 蓝色道士长袍 布鞋 | `equipment:clothes_11_boots` | clothes_11 (BOOTS) | order=1909 |
| `clothes_12_helmet` | 小道士道袍 头冠 | `equipment:clothes_12_helmet` | clothes_12 (HELMET) | order=1910 |
| `clothes_12_chestplate` | 小道士道袍 上衣 | `equipment:clothes_12_chestplate` | clothes_12 (CHESTPLATE) | order=1911 |
| `clothes_12_leggings` | 小道士道袍 绑腿 | `equipment:clothes_12_leggings` | clothes_12 (LEGGINGS) | order=1912 |
| `clothes_12_boots` | 小道士道袍 布鞋 | `equipment:clothes_12_boots` | clothes_12 (BOOTS) | order=1913 |
| `clothes_13_helmet` | 男式棉服 棉帽 | `armor` | clothes_13 (HELMET) | order=1914 |
| `clothes_13_chestplate` | 男式棉服 上衣 | `armor` | clothes_13 (CHESTPLATE) | order=1915 |
| `clothes_13_leggings` | 男式棉服 棉裤 | `armor` | clothes_13 (LEGGINGS) | order=1916 |
| `clothes_13_boots` | 男式棉服 靴子 | `armor` | clothes_13 (BOOTS) | order=1917 |
| `clothes_14_helmet` | 女士棉衣 围巾 | `armor` | clothes_14 (HELMET) | order=1918 |
| `clothes_14_chestplate` | 女士棉衣 棉衣 | `armor` | clothes_14 (CHESTPLATE) | order=1919 |
| `clothes_14_leggings` | 女士棉衣 棉裤 | `armor` | clothes_14 (LEGGINGS) | order=1920 |
| `clothes_14_boots` | 女士棉衣 布鞋 | `armor` | clothes_14 (BOOTS) | order=1921 |
| `clothes_15_helmet` | 寒带狩猎服 棉帽 | `armor` | clothes_15 (HELMET) | order=1922 |
| `clothes_15_chestplate` | 寒带狩猎服 上衣 | `armor` | clothes_15 (CHESTPLATE) | order=1923 |
| `clothes_15_leggings` | 寒带狩猎服 棉裤 | `armor` | clothes_15 (LEGGINGS) | order=1924 |
| `clothes_15_boots` | 寒带狩猎服 靴子 | `armor` | clothes_15 (BOOTS) | order=1925 |
| `clothes_16_chestplate` | 锦红衣 上衣 | `armor` | clothes_16 (CHESTPLATE) | order=1928 |
| `clothes_16_leggings` | 锦红衣 下装 | `armor` | clothes_16 (LEGGINGS) | order=1929 |
| `clothes_17_chestplate` | 素白衣 上衣 | `armor` | clothes_17 (CHESTPLATE) | order=1930 |
| `clothes_17_leggings` | 素白衣 下装 | `armor` | clothes_17 (LEGGINGS) | order=1931 |
| `gongjv_001` | 镰刀 | `equipment:gongjv_001` | axe | order=1932；手持镰刀右键，即可清理大范围杂草。 |
| `fabao_021` | 文王鼓 | `equipment:fabao_021` | — | order=1953 |
| `fabao_022` | 赶仙鞭 | `equipment:fabao_022` | — | order=1954 |
| `armor_02_helmet` | 铁胄甲 头盔 | `equipment:armor_02_helmet` | armor_02 (HELMET) | order=2056 |
| `armor_02_chestplate` | 铁胄甲 胸甲 | `equipment:armor_02_chestplate` | armor_02 (CHESTPLATE) | order=2057 |
| `armor_02_leggings` | 铁胄甲 护腿 | `equipment:armor_02_leggings` | armor_02 (LEGGINGS) | order=2058 |
| `armor_02_boots` | 铁胄甲 靴子 | `equipment:armor_02_boots` | armor_02 (BOOTS) | order=2059 |
| `armor_01_helmet` | 罩甲 头盔 | `equipment:armor_01_helmet` | armor_01 (HELMET) | order=2060 |
| `armor_01_chestplate` | 罩甲 胸甲 | `equipment:armor_01_chestplate` | armor_01 (CHESTPLATE) | order=2061 |
| `armor_01_leggings` | 罩甲 护腿 | `equipment:armor_01_leggings` | armor_01 (LEGGINGS) | order=2062 |
| `armor_01_boots` | 罩甲 靴子 | `equipment:armor_01_boots` | armor_01 (BOOTS) | order=2063 |
| `armor_03_helmet` | 山甲 头盔 | `equipment:armor_03_helmet` | armor_03 (HELMET) | order=2064 |
| `armor_03_chestplate` | 山甲 胸甲 | `equipment:armor_03_chestplate` | armor_03 (CHESTPLATE) | order=2065 |
| `armor_03_leggings` | 山甲 护腿 | `equipment:armor_03_leggings` | armor_03 (LEGGINGS) | order=2066 |
| `armor_03_boots` | 山甲 靴子 | `equipment:armor_03_boots` | armor_03 (BOOTS) | order=2067 |
| `armor_04_helmet` | 漆铜战甲 头盔 | `equipment:armor_04_helmet` | armor_04 (HELMET) | order=2068 |
| `armor_04_chestplate` | 漆铜战甲 胸甲 | `equipment:armor_04_chestplate` | armor_04 (CHESTPLATE) | order=2069 |
| `armor_04_leggings` | 漆铜战甲 护腿 | `equipment:armor_04_leggings` | armor_04 (LEGGINGS) | order=2070 |
| `armor_04_boots` | 漆铜战甲 靴子 | `equipment:armor_04_boots` | armor_04 (BOOTS) | order=2071 |
| `armor_05_helmet` | 银铁战甲 头盔 | `equipment:armor_05_helmet` | armor_05 (HELMET) | order=2072 |
| `armor_05_chestplate` | 银铁战甲 胸甲 | `equipment:armor_05_chestplate` | armor_05 (CHESTPLATE) | order=2073 |
| `armor_05_leggings` | 银铁战甲 护腿 | `equipment:armor_05_leggings` | armor_05 (LEGGINGS) | order=2074 |
| `armor_05_boots` | 银铁战甲 靴子 | `equipment:armor_05_boots` | armor_05 (BOOTS) | order=2075 |
| `armor_06_helmet` | 风林战甲 头盔 | `equipment:armor_06_helmet` | armor_06 (HELMET) | order=2076 |
| `armor_06_chestplate` | 风林战甲 胸甲 | `equipment:armor_06_chestplate` | armor_06 (CHESTPLATE) | order=2077 |
| `armor_06_leggings` | 风林战甲 护腿 | `equipment:armor_06_leggings` | armor_06 (LEGGINGS) | order=2078 |
| `armor_06_boots` | 风林战甲 靴子 | `equipment:armor_06_boots` | armor_06 (BOOTS) | order=2079 |
| `armor_07_helmet` | 金漆山纹甲 头盔 | `equipment:armor_07_helmet` | armor_07 (HELMET) | order=2080 |
| `armor_07_chestplate` | 金漆山纹甲 胸甲 | `equipment:armor_07_chestplate` | armor_07 (CHESTPLATE) | order=2081 |
| `armor_07_leggings` | 金漆山纹甲 护腿 | `equipment:armor_07_leggings` | armor_07 (LEGGINGS) | order=2082 |
| `armor_07_boots` | 金漆山纹甲 靴子 | `equipment:armor_07_boots` | armor_07 (BOOTS) | order=2083 |
| `armor_08_helmet` | 明光甲 头盔 | `equipment:armor_08_helmet` | armor_08 (HELMET) | order=2084 |
| `armor_08_chestplate` | 明光甲 胸甲 | `equipment:armor_08_chestplate` | armor_08 (CHESTPLATE) | order=2085 |
| `armor_08_leggings` | 明光甲 护腿 | `equipment:armor_08_leggings` | armor_08 (LEGGINGS) | order=2086 |
| `armor_08_boots` | 明光甲 靴子 | `equipment:armor_08_boots` | armor_08 (BOOTS) | order=2087 |
| `armor_09_helmet` | 万军重甲 头盔 | `equipment:armor_09_helmet` | armor_09 (HELMET) | order=2088 |
| `armor_09_chestplate` | 万军重甲 胸甲 | `equipment:armor_09_chestplate` | armor_09 (CHESTPLATE) | order=2089 |
| `armor_09_leggings` | 万军重甲 护腿 | `equipment:armor_09_leggings` | armor_09 (LEGGINGS) | order=2090 |
| `armor_09_boots` | 万军重甲 靴子 | `equipment:armor_09_boots` | armor_09 (BOOTS) | order=2091 |
| `armor_10_chestplate` | 白色披风 | `equipment:armor_10_chestplate` | armor_10 (CHESTPLATE) | order=2096 |
| `armor_11_helmet` | 凤翅紫金冠 | `equipment:armor_11_helmet` | armor_11 (HELMET) | order=2097 |
| `armor_11_chestplate` | 锁子黄金甲 | `equipment:armor_11_chestplate` | armor_11 (CHESTPLATE) | order=2098 |
| `armor_11_leggings` | 锁子黄金甲裙甲 | `equipment:armor_11_leggings` | armor_11 (LEGGINGS) | order=2099 |
| `armor_11_boots` | 藕丝步云履 | `equipment:armor_11_boots` | armor_11 (BOOTS) | order=2100 |
| `clothes_05_helmet` | 耕作服装 草帽 | `equipment:clothes_05_helmet` | clothes_05 (HELMET) | order=2101 |
| `clothes_05_chestplate` | 耕作服装 上衣 | `equipment:clothes_05_chestplate` | clothes_05 (CHESTPLATE) | order=2102 |
| `clothes_05_leggings` | 耕作服装 短裤 | `equipment:clothes_05_leggings` | clothes_05 (LEGGINGS) | order=2103 |
| `clothes_05_boots` | 耕作服装 草鞋 | `equipment:clothes_05_boots` | clothes_05 (BOOTS) | order=2104 |
| `armor_12_helmet` | Armor 1 2 头盔 | `equipment:armor_12_helmet` | armor_12 (HELMET) | order=2105 |
| `armor_12_chestplate` | Armor 1 2 胸甲 | `equipment:armor_12_chestplate` | armor_12 (CHESTPLATE) | order=2106 |
| `armor_12_leggings` | Armor 1 2 护腿 | `equipment:armor_12_leggings` | armor_12 (LEGGINGS) | order=2107 |
| `armor_12_boots` | Armor 1 2 靴子 | `equipment:armor_12_boots` | armor_12 (BOOTS) | order=2108 |
| `armor_13_helmet` | Armor 1 3 头盔 | `equipment:armor_13_helmet` | armor_13 (HELMET) | order=2109 |
| `armor_13_chestplate` | Armor 1 3 胸甲 | `equipment:armor_13_chestplate` | armor_13 (CHESTPLATE) | order=2110 |
| `armor_13_leggings` | Armor 1 3 护腿 | `equipment:armor_13_leggings` | armor_13 (LEGGINGS) | order=2111 |
| `armor_13_boots` | Armor 1 3 靴子 | `equipment:armor_13_boots` | armor_13 (BOOTS) | order=2112 |
| `yaohua_0101_helmet` | 火狐 头盔 | `equipment:yaohua_0101_helmet` | yaohua_0101 (HELMET) | order=2113 |
| `yaohua_0101_chestplate` | 火狐 胸甲 | `equipment:yaohua_0101_chestplate` | yaohua_0101 (CHESTPLATE) | order=2114 |
| `yaohua_0101_leggings` | 火狐 护腿 | `equipment:yaohua_0101_leggings` | yaohua_0101 (LEGGINGS) | order=2115 |
| `yaohua_0101_boots` | 火狐 靴子 | `equipment:yaohua_0101_boots` | yaohua_0101 (BOOTS) | order=2116 |
| `clothes_19_helmet` | 华丽羽衣 发饰 | `equipment:clothes_19_helmet` | clothes_19 (HELMET) | order=2117 |
| `clothes_19_chestplate` | 华丽羽衣 上衣 | `equipment:clothes_19_chestplate` | clothes_19 (CHESTPLATE) | order=2118 |
| `clothes_19_leggings` | 华丽羽衣 下装 | `equipment:clothes_19_leggings` | clothes_19 (LEGGINGS) | order=2119 |
| `clothes_19_boots` | 华丽羽衣 鞋子 | `equipment:clothes_19_boots` | clothes_19 (BOOTS) | order=2120 |
| `clothes_18_helmet` | 兽皮锦衣 帽子 | `equipment:clothes_18_helmet` | clothes_18 (HELMET) | order=2121 |
| `clothes_18_chestplate` | 兽皮锦衣 上衣 | `equipment:clothes_18_chestplate` | clothes_18 (CHESTPLATE) | order=2122 |
| `clothes_18_leggings` | 兽皮锦衣 下装 | `equipment:clothes_18_leggings` | clothes_18 (LEGGINGS) | order=2123 |
| `clothes_18_boots` | 兽皮锦衣 鞋子 | `equipment:clothes_18_boots` | clothes_18 (BOOTS) | order=2124 |
| `clothes_20_helmet` | 黄衣 头环 | `equipment:clothes_20_helmet` | clothes_20 (HELMET) | order=2125 |
| `clothes_20_chestplate` | 黄衣 上衣 | `equipment:clothes_20_chestplate` | clothes_20 (CHESTPLATE) | order=2126 |
| `clothes_20_leggings` | 黄衣 下装 | `equipment:clothes_20_leggings` | clothes_20 (LEGGINGS) | order=2127 |
| `clothes_20_boots` | 黄衣 鞋子 | `equipment:clothes_20_boots` | clothes_20 (BOOTS) | order=2128 |

### 4.2 护甲材质表

| 材质 ID | 防御 [头,胸,腿,脚] | 附魔度 | 韧性 | 击退抗性 | 贴图 / 动态 |
| --- | --- | --- | --- | --- | --- |
| `armor_01` | `[2, 4, 5, 2]` | 9 | 0.0 | 0.0 | `armor_01` (动态) |
| `armor_02` | `[2, 3, 5, 2]` | 9 | 0.0 | 0.0 | `armor_02` (动态) |
| `armor_03` | `[2, 3, 5, 2]` | 9 | 0.0 | 0.0 | `armor_03` (动态) |
| `armor_04` | `[2, 3, 5, 2]` | 9 | 0.0 | 0.0 | `armor_04` (动态) |
| `armor_05` | `[2, 3, 5, 2]` | 9 | 0.0 | 0.0 | `armor_05` (动态) |
| `armor_06` | `[2, 3, 5, 2]` | 9 | 0.0 | 0.0 | `armor_06` (动态) |
| `armor_07` | `[2, 3, 5, 2]` | 9 | 0.0 | 0.0 | `armor_07` (动态) |
| `armor_08` | `[2, 3, 5, 2]` | 9 | 0.0 | 0.0 | `armor_08` (动态) |
| `armor_09` | `[2, 3, 5, 2]` | 9 | 0.0 | 0.0 | `armor_09` (动态) |
| `armor_10` | `[2, 5, 8, 2]` | 25 | 0.2 | 0.0 | `armor_10` (动态) |
| `armor_11` | `[4, 6, 8, 4]` | 9 | 0.0 | 0.0 | `armor_11` (动态) |
| `armor_12` | `[1, 2, 3, 1]` | 30 | 2.0 | 0.0 | `armor_12` (动态) |
| `armor_13` | `[1, 4, 5, 1]` | 30 | 2.0 | 0.0 | `armor_13` (动态) |
| `clothes_01` | `[1, 2, 2, 1]` | 9 | 0.0 | 0.0 | `_clothes01` (静态) |
| `clothes_02` | `[1, 2, 2, 1]` | 15 | 0.0 | 0.0 | `_clothes02` (静态) |
| `clothes_03` | `[1, 2, 2, 1]` | 20 | 0.0 | 0.0 | `_clothes03` (静态) |
| `clothes_04` | `[1, 2, 2, 1]` | 15 | 0.0 | 0.0 | `_clothes04` (静态) |
| `clothes_05` | `[1, 2, 2, 1]` | 10 | 0.0 | 0.0 | `clothes_05` (动态) |
| `clothes_06` | `[2, 3, 4, 2]` | 30 | 2.0 | 0.0 | `_clothes06` (静态) |
| `clothes_07` | `[1, 1, 2, 1]` | 15 | 0.0 | 0.0 | `_clothes07` (静态) |
| `clothes_08` | `[1, 1, 2, 1]` | 15 | 0.0 | 0.0 | `clothes_08` (静态) |
| `clothes_09` | `[1, 1, 2, 1]` | 25 | 0.0 | 0.0 | `clothes_09` (静态) |
| `clothes_10` | `[1, 1, 2, 1]` | 30 | 0.0 | 0.0 | `clothes_10` (静态) |
| `clothes_11` | `[1, 1, 2, 1]` | 30 | 0.0 | 0.0 | `clothes_11` (静态) |
| `clothes_12` | `[1, 1, 2, 1]` | 30 | 0.0 | 0.0 | `clothes_12` (静态) |
| `clothes_13` | `[1, 1, 2, 1]` | 25 | 0.0 | 0.0 | `_clothes13` (静态) |
| `clothes_14` | `[1, 1, 2, 1]` | 25 | 0.0 | 0.0 | `_clothes14` (静态) |
| `clothes_15` | `[1, 1, 2, 1]` | 25 | 0.0 | 0.0 | `_clothes15` (静态) |
| `clothes_16` | `[1, 1, 2, 1]` | 25 | 0.0 | 0.0 | `_clothes16` (静态) |
| `clothes_17` | `[1, 1, 2, 1]` | 25 | 0.0 | 0.0 | `_clothes17` (静态) |
| `clothes_19` | `[1, 3, 4, 1]` | 15 | 0.0 | 0.0 | `clothes_19` (动态) |
| `clothes_18` | `[1, 3, 5, 1]` | 15 | 0.0 | 0.0 | `clothes_18` (静态) |
| `clothes_20` | `[1, 3, 4, 1]` | 15 | 0.0 | 0.0 | `clothes_20` (静态) |
| `yaohua_0101` | `[1, 2, 3, 2]` | 0 | 0.0 | 0.0 | `yaohua_0101` (动态) |

## 5. 灵草药材（共 37 项）

来源：`src/main/resources/content/liandan/herbs.json`（方块形态药材自动回退 `block.yvanchuxiuzhen.*` 名称）。

| 物品 / 方块 ID | 中文名称 | 药性效果明细 |
| --- | --- | --- |
| `yvanchuxiuzhen:spiritgrass` | 灵寰草 | 灵力恢复(`effect_010`: 等级加80, 时长加800)；提高修为(`effect_015`: 等级加20, 时长加200)；weakness(`weakness`: 等级加80, 时长加800)；slowness(`slowness`: 等级减30, 时长减300) |
| `yvanchuxiuzhen:fragranceflower` | 芷芳花 | regeneration(`regeneration`: 等级加90, 时长加900)；提高修为(`effect_015`: 等级加20, 时长加200)；poison(`poison`: 等级减30, 时长减300)；weakness(`weakness`: 等级加90, 时长加900) |
| `yvanchuxiuzhen:raincloud` | 云泽芝 | 瞬间灵力恢复(`effect_011`: 等级加70, 时长加700)；提高修为(`effect_015`: 等级加20, 时长加200)；poison(`poison`: 等级加70, 时长加700)；blindness(`blindness`: 等级加30, 时长加300) |
| `yvanchuxiuzhen:peachpeach` | 林桃 | 辟谷(`effect_031`: 等级加40, 时长加400)；slowness(`slowness`: 等级加30, 时长加300)；hunger(`hunger`: 等级减20, 时长减200) |
| `yvanchuxiuzhen:columbinemimosa` | 拟耧斗菜 | regeneration(`regeneration`: 等级加30, 时长加300)；instant_health(`instant_health`: 等级加30, 时长加300)；辟谷(`effect_031`: 等级乘150, 时长乘120)；blindness(`blindness`: 等级加26, 时长加800)；glowing(`glowing`: 等级加26, 时长加800) |
| `yvanchuxiuzhen:mapleresinitem` | 枫脂 | absorption(`absorption`: 等级加30, 时长加300)；fire_resistance(`fire_resistance`: 等级减15, 时长减150)；nausea(`nausea`: 等级加30, 时长加300) |
| `yvanchuxiuzhen:goldenboilinggrass` | 金沸草 | water_breathing(`water_breathing`: 等级加90, 时长加1800)；water_breathing(`water_breathing`: 等级加90, 时长乘200)；poison(`poison`: 等级加90, 时长加900)；instant_damage(`instant_damage`: 等级加90, 时长加900) |
| `yvanchuxiuzhen:asiaticdayflower` | 鸭跖草 | instant_damage(`instant_damage`: 等级减50, 时长减500)；blindness(`blindness`: 等级减50, 时长减500) |
| `yvanchuxiuzhen:icicleflower` | 冰凌花 | fire_resistance(`fire_resistance`: 等级加130, 时长加1300)；瞬间灵力恢复(`effect_011`: 等级加130, 时长加0)；instant_damage(`instant_damage`: 等级加100, 时长加0)；nausea(`nausea`: 等级加100, 时长加1000) |
| `yvanchuxiuzhen:coldleaf` | 冷萝 | resistance(`resistance`: 等级加120, 时长加1200)；精力恢复(`effect_017`: 等级加60, 时长加600)；hunger(`hunger`: 等级加120, 时长加1200)；mining_fatigue(`mining_fatigue`: 等级加120, 时长加1200) |
| `yvanchuxiuzhen:bluegrass` | 蓝晶草 | resistance(`resistance`: 等级加70, 时长加700)；strength(`strength`: 等级加140, 时长加1400)；poison(`poison`: 等级加140, 时长加1400)；weakness(`weakness`: 等级减70, 时长减700) |
| `yvanchuxiuzhen:privet_01` | 女贞子 | slowness(`slowness`: 等级减20, 时长减200)；mining_fatigue(`mining_fatigue`: 等级减20, 时长减200) |
| `yvanchuxiuzhen:cypressseed` | 柏树子 | hunger(`hunger`: 等级减30, 时长减300)；nausea(`nausea`: 等级减30, 时长减300) |
| `yvanchuxiuzhen:camphorfruit` | 香樟果 | glowing(`glowing`: 等级减10, 时长减100)；nausea(`nausea`: 等级减10, 时长减100) |
| `yvanchuxiuzhen:ginkgofruit` | 银杏果 | poison(`poison`: 等级减40, 时长减400)；weakness(`weakness`: 等级减20, 时长减200) |
| `yvanchuxiuzhen:cailiao_181` | 一级妖丹 | regeneration(`regeneration`: 等级乘110, 时长乘110)；灵力恢复(`effect_010`: 等级乘110, 时长乘110)；精力恢复(`effect_017`: 等级乘110, 时长乘110) |
| `yvanchuxiuzhen:cailiao_182` | 二级妖丹 | regeneration(`regeneration`: 等级乘120, 时长乘120)；灵力恢复(`effect_010`: 等级乘120, 时长乘120)；精力恢复(`effect_017`: 等级乘120, 时长乘120) |
| `yvanchuxiuzhen:cailiao_183` | 三级妖丹 | regeneration(`regeneration`: 等级乘130, 时长乘130)；灵力恢复(`effect_010`: 等级乘130, 时长乘130)；精力恢复(`effect_017`: 等级乘130, 时长乘130) |
| `yvanchuxiuzhen:cailiao_184` | 四级妖丹 | regeneration(`regeneration`: 等级乘140, 时长乘140)；灵力恢复(`effect_010`: 等级乘140, 时长乘140)；精力恢复(`effect_017`: 等级乘140, 时长乘140) |
| `yvanchuxiuzhen:cailiao_185` | 五级妖丹 | regeneration(`regeneration`: 等级乘150, 时长乘150)；灵力恢复(`effect_010`: 等级乘150, 时长乘150)；精力恢复(`effect_017`: 等级乘150, 时长乘150) |
| `yvanchuxiuzhen:cailiao_186` | 六级妖丹 | regeneration(`regeneration`: 等级乘160, 时长乘160)；灵力恢复(`effect_010`: 等级乘160, 时长乘160)；精力恢复(`effect_017`: 等级乘160, 时长乘160) |
| `yvanchuxiuzhen:cailiao_187` | 七级妖丹 | regeneration(`regeneration`: 等级乘170, 时长乘170)；灵力恢复(`effect_010`: 等级乘170, 时长乘170)；精力恢复(`effect_017`: 等级乘170, 时长乘170) |
| `yvanchuxiuzhen:cailiao_188` | 八级妖丹 | regeneration(`regeneration`: 等级乘180, 时长乘180)；灵力恢复(`effect_010`: 等级乘180, 时长乘180)；精力恢复(`effect_017`: 等级乘180, 时长乘180) |
| `yvanchuxiuzhen:cailiao_189` | 九级妖丹 | regeneration(`regeneration`: 等级乘190, 时长乘190)；灵力恢复(`effect_010`: 等级乘190, 时长乘190)；精力恢复(`effect_017`: 等级乘190, 时长乘190) |
| `yvanchuxiuzhen:ginseng` | 人参 | regeneration(`regeneration`: 等级加50, 时长加500)；提高修为(`effect_015`: 等级加50, 时长加500)；poison(`poison`: 等级加50, 时长加500) |
| `yvanchuxiuzhen:ganodermalucidum` | 灵芝 | regeneration(`regeneration`: 等级加50, 时长加500)；精力恢复(`effect_017`: 等级加50, 时长加500)；poison(`poison`: 等级加50, 时长加500) |
| `yvanchuxiuzhen:chongshicao` | 虫蚀草 | poison(`poison`: 等级减40, 时长减400)；hunger(`hunger`: 等级加20, 时长加200)；蛊虫吞噬(`huxiangtunshi`: 等级加50, 时长加600) |
| `yvanchuxiuzhen:tripterygiumwilfordiiitem` | 雷公藤 | 雷公藤(`duyao_03`: 等级加70, 时长加700)；fire_resistance(`fire_resistance`: 等级乘180, 时长乘200) |
| `yvanchuxiuzhen:cailiao_141` | 青藤毒素 | 青藤毒(`duyao_11`: 等级加80, 时长加800) |
| `yvanchuxiuzhen:cailiao_142` | 寒毒 | 寒毒(`duyao_12`: 等级加130, 时长加1300) |
| `yvanchuxiuzhen:cailiao_143` | 赤炼毒素 | 赤炼毒(`duyao_13`: 等级加180, 时长加1800) |
| `yvanchuxiuzhen:cailiao_144` | 烙毒毒素 | 烙毒(`duyao_14`: 等级加180, 时长加1800) |
| `yvanchuxiuzhen:cailiao_145` | 蛇纹毒素 | 蛇纹毒(`duyao_15`: 等级加230, 时长加2300) |
| `yvanchuxiuzhen:cailiao_146` | 火毒毒素 | 火毒(`duyao_16`: 等级加280, 时长加2800) |
| `yvanchuxiuzhen:cailiao_096` | 孢子石 | 孢子(`duyao_17`: 等级加70, 时长加700) |
| `yvanchuxiuzhen:nichanggrass` | — | regeneration(`regeneration`: 等级乘140, 时长乘140)；妖兽升级(`effect_037`: 等级加180, 时长加1800)；weakness(`weakness`: 等级加90, 时长加900) |
| `yvanchuxiuzhen:sandalwood` | 檀香油 | weakness(`weakness`: 等级减150, 时长减1500)；blindness(`blindness`: 等级减150, 时长减1500)；nausea(`nausea`: 等级减150, 时长减1500) |

## 6. 妖兽、鬼怪与模组实体（共 271 项，含 `creature` 妖兽/鬼怪及各系统功能实体）

来源：`src/main/resources/content/*/entities.json`。

| 实体 ID | 中文名称 | 原版实体分类 | 所属系统 | 碰撞箱 (宽×高) |
| --- | --- | --- | --- | --- |
| `guiguai_01` | 游魂 | MONSTER | `creature` | 0.6×0.8 |
| `guiguai_02` | 鬼火 | MONSTER | `creature` | 0.3×0.5 |
| `guiguai_03` | 小尸王 | MONSTER | `creature` | 0.6×1.8 |
| `jiantou` | 箭头 | MONSTER | `creature` | 0.7×1.0 |
| `moshou_001` | 金魔蛛 | MONSTER | `creature` | 2.0×0.9 |
| `moshou_002` | 天魔 | MONSTER | `creature` | 0.6×2.0 |
| `moshou_003` | 尸骨魔 | MONSTER | `creature` | 1.2×2.6 |
| `organism_01` | 天堂蝴蝶 | AMBIENT | `creature` | 0.5×0.3 |
| `organism_02` | 金斑喙凤蝶 | AMBIENT | `creature` | 0.5×0.3 |
| `organism_03` | 宽尾凤蝶 | AMBIENT | `creature` | 0.5×0.3 |
| `organism_04` | 斜纹绿凤蝶 | AMBIENT | `creature` | 0.5×0.3 |
| `organism_05` | 黑紫蛱蝶 | AMBIENT | `creature` | 0.5×0.3 |
| `organism_06` | 银白蛱蝶 | AMBIENT | `creature` | 0.5×0.3 |
| `organism_07` | 姹粉蝶 | AMBIENT | `creature` | 0.5×0.3 |
| `organism_08` | 冰蝶 | AMBIENT | `creature` | 0.5×0.3 |
| `organism_09` | 沫虫 | MONSTER | `creature` | 0.5×0.8 |
| `organism_10` | 麻雀 | AMBIENT | `creature` | 0.4×0.4 |
| `organism_11` | 鸭子 | CREATURE | `creature` | 0.6×0.8 |
| `organism_12` | 金鱼 | WATER_CREATURE | `creature` | 0.5×0.4 |
| `projectile_yaoshou_013taoziwuqi` | — | MISC | `creature` | 0.5×0.5 |
| `projectile_yaoshou_014skill_03` | — | MISC | `creature` | 0.5×0.5 |
| `projectile_yaoshou_016duye` | — | MISC | `creature` | 0.5×0.5 |
| `projectile_yaoshou_017skill_03` | — | MISC | `creature` | 0.5×0.5 |
| `projectile_yaoshou_023baodan` | — | MISC | `creature` | 0.5×0.5 |
| `projectile_yaoshou_026huoyan` | — | MISC | `creature` | 0.5×0.5 |
| `projectile_yaoshou_028shuiqiang` | — | MISC | `creature` | 0.5×0.5 |
| `projectile_yaoshou_040skill_0301` | — | MISC | `creature` | 0.5×0.5 |
| `projectile_yaoshou_046skill_01` | — | MISC | `creature` | 0.5×0.5 |
| `projectile_yaoshou_048skill_01` | — | MISC | `creature` | 0.5×0.5 |
| `taomujing` | 桃木精 | CREATURE | `creature` | 0.6×0.8 |
| `xiuzhe_0101` | 绿林大汉 | CREATURE | `creature` | 0.6×2.0 |
| `yaoshou_001` | 花妖 | CREATURE | `creature` | 0.7×1.2 |
| `yaoshou_002` | 蔷薇花妖 | CREATURE | `creature` | 0.7×1.2 |
| `yaoshou_003` | 长风原野羊 | CREATURE | `creature` | 1.0×1.8 |
| `yaoshou_004` | 平原牦牛 | CREATURE | `creature` | 1.8×2.0 |
| `yaoshou_005` | 瞽猪 | CREATURE | `creature` | 1.0×1.3 |
| `yaoshou_006` | 赤霞天鹅 | CREATURE | `creature` | 0.8×1.0 |
| `yaoshou_007` | 月狼 | CREATURE | `creature` | 1.0×1.0 |
| `yaoshou_008` | 银月狼 | CREATURE | `creature` | 1.1×1.2 |
| `yaoshou_009` | 巨鲇 | WATER_CREATURE | `creature` | 1.5×0.7 |
| `yaoshou_010` | 长尾灵猫 | CREATURE | `creature` | 1.0×0.8 |
| `yaoshou_011` | 原野黑熊 | CREATURE | `creature` | 2.0×2.0 |
| `yaoshou_012` | 天虎 | CREATURE | `creature` | 4.5×3.5 |
| `yaoshou_013` | 大耳玄臂猴 | CREATURE | `creature` | 1.0×1.7999999999999998 |
| `yaoshou_014` | 银羽黑天雕 | CREATURE | `creature` | 1.5×1.5 |
| `yaoshou_015` | 桃花螳 | CREATURE | `creature` | 1.2×1.6 |
| `yaoshou_016` | 青藤蛇 | CREATURE | `creature` | 1.2×0.30000000000000004 |
| `yaoshou_017` | 寄魂蟹 | CREATURE | `creature` | 0.8×0.7 |
| `yaoshou_01701` | 寄魂蟹 | CREATURE | `creature` | 0.8×0.5 |
| `yaoshou_018` | 幻灵刺猬 | CREATURE | `creature` | 0.8×0.7 |
| `yaoshou_019` | 芝仙 | CREATURE | `creature` | 0.5×0.8 |
| `yaoshou_020` | 跑参 | CREATURE | `creature` | 0.3×1.3 |
| `yaoshou_021` | 跳羚 | CREATURE | `creature` | 1.0×1.8 |
| `yaoshou_022` | 蒲鸟 | CREATURE | `creature` | 0.8×1.0 |
| `yaoshou_023` | 彩凤绶带 | CREATURE | `creature` | 1.0×0.8 |
| `yaoshou_024` | 化灵螳螂 | CREATURE | `creature` | 1.2×1.6 |
| `yaoshou_025` | 跳蜥 | CREATURE | `creature` | 1.8×0.5 |
| `yaoshou_026` | 蓝焰虎 | CREATURE | `creature` | 4.5×3.5 |
| `yaoshou_027` | 追风马 | CREATURE | `creature` | 1.5×2.3 |
| `yaoshou_028` | 巨鳖 | WATER_CREATURE | `creature` | 2.0×0.8 |
| `yaoshou_029` | 龙鲤 | WATER_CREATURE | `creature` | 2.0×1.0 |
| `yaoshou_030` | 金翅雀 | CREATURE | `creature` | 1.0×0.8 |
| `yaoshou_031` | 河流龟 | WATER_CREATURE | `creature` | 1.7×0.5 |
| `yaoshou_032` | 撞角犀 | CREATURE | `creature` | 4.0×2.5 |
| `yaoshou_033` | 毒孢菇 | CREATURE | `creature` | 0.8×0.8 |
| `yaoshou_035` | 山魈 | CREATURE | `creature` | 1.5×1.5 |
| `yaoshou_036` | 河流鳄 | CREATURE | `creature` | 5.0×1.2 |
| `yaoshou_037` | 林海兽皇 | CREATURE | `creature` | 3.0×2.7 |
| `yaoshou_038` | 丛林巨蚺 | CREATURE | `creature` | 5.0×1.6 |
| `yaoshou_039` | 光狐 | CREATURE | `creature` | 2.0×2.0 |
| `yaoshou_040` | 光环空母 | CREATURE | `creature` | 2.8×3.0 |
| `yaoshou_040skill_02` | 落阳 | MONSTER | `creature` | 1.0×1.0 |
| `yaoshou_041` | 斑纹甲虫 | CREATURE | `creature` | 0.9×0.5 |
| `yaoshou_042` | 雷斑鹿 | CREATURE | `creature` | 1.3×2.4 |
| `yaoshou_043` | 雷原巨鳄 | CREATURE | `creature` | 5.0×1.2 |
| `yaoshou_045` | 军颚蚁 | CREATURE | `creature` | 1.1×0.6 |
| `yaoshou_046` | 飞箭豪猪 | CREATURE | `creature` | 1.4×1.4 |
| `yaoshou_047` | 鬼面鸮 | CREATURE | `creature` | 1.5×1.8 |
| `yaoshou_048` | 青纹巨龟 | CREATURE | `creature` | 4.0×2.3 |
| `yaoshou_049` | 雪妖兔 | CREATURE | `creature` | 0.8×0.8 |
| `yaoshou_050` | 苍痕鼬 | CREATURE | `creature` | 1.4×1.0 |
| `yaoshou_050safengentity` | 飒风 | MONSTER | `creature` | 0.5×0.5 |
| `yaoshou_051` | 极地熊王 | CREATURE | `creature` | 2.0×2.0 |
| `yaoshou_052` | 雪狐 | CREATURE | `creature` | 2.0×2.0 |
| `yaoshou_053` | 雪妖兔王 | CREATURE | `creature` | 0.6×2.4 |
| `yaoshou_054` | 冰鼹 | CREATURE | `creature` | 1.2×1.2 |
| `ycxzboss_01` | 鸡岩分岩 | MONSTER | `creature` | 0.6×1.8 |
| `ycxzboss_02` | edebe | MONSTER | `creature` | 0.6×1.8 |
| `ycxzboss_0201` | edebe的飞斧 | MONSTER | `creature` | 0.5×0.2 |
| `ycxzboss_04` | Q_zai | MONSTER | `creature` | 1.4×4.5 |
| `businessman_01` | 当铺掌柜 | CREATURE | `npc` | 0.6×1.8 |
| `businessman_02` | 符箓商人 | CREATURE | `npc` | 0.6×1.8 |
| `businessman_03` | 低级材料商人 | CREATURE | `npc` | 0.6×1.8 |
| `businessman_04` | 花繁城主 | CREATURE | `npc` | 0.6×1.8 |
| `businessman_05` | 百福草药商 | CREATURE | `npc` | 0.6×1.8 |
| `businessman_06` | 菜摊老板 | CREATURE | `npc` | 0.6×1.8 |
| `businessman_07` | 天从铁匠 | CREATURE | `npc` | 0.6×1.8 |
| `businessman_08` | 黄飞 | MONSTER | `npc` | 3.0×1.5 |
| `businessman_09` | 矿石商人 | MONSTER | `npc` | 0.6×2.0 |
| `businessman_10` | 中级材料商 | MONSTER | `npc` | 0.6×2.0 |
| `businessman_11` | 高级材料商 | MONSTER | `npc` | 0.6×2.0 |
| `businessman_21` | 童蒙 | CREATURE | `npc` | 0.5×1.5 |
| `businessman_22` | 幼学 | CREATURE | `npc` | 0.5×1.5 |
| `businessman_23` | 弱冠 | CREATURE | `npc` | 0.6×1.8 |
| `businessman_24` | 待年 | CREATURE | `npc` | 0.6×1.8 |
| `businessman_25` | 而立 | CREATURE | `npc` | 0.6×1.8 |
| `businessman_26` | 始室 | CREATURE | `npc` | 0.6×1.8 |
| `businessman_27` | 不惑 | CREATURE | `npc` | 0.6×1.8 |
| `businessman_28` | 半老徐娘 | CREATURE | `npc` | 0.6×1.8 |
| `businessman_29` | 古稀 | CREATURE | `npc` | 0.6×1.8 |
| `businessman_30` | 从心 | CREATURE | `npc` | 0.6×1.8 |
| `caishenye` | 财神 | CREATURE | `festival` | 0.6×1.8 |
| `daguanjia` | 大管家 | CREATURE | `npc` | 0.6×1.8 |
| `fabao_01701` | 摄虫网 | MONSTER | `equipment` | 1.0×0.4 |
| `flyinginstrument_01` | 飞叶飞行法器 | MONSTER | `equipment` | 1.5×0.3 |
| `flyinginstrument_02` | 银盘飞行法器 | MONSTER | `equipment` | 1.5×0.3 |
| `flyinginstrument_03` | 花瓣飞行法器 | MONSTER | `equipment` | 1.5×0.3 |
| `flyinginstrument_04` | 飞舟 | MONSTER | `equipment` | 1.5×0.6 |
| `flyinginstrument_05` | 千纸鹤 | MONSTER | `equipment` | 1.5×1.5 |
| `flyinginstrument_06` | 木鱼飞行法器 | MONSTER | `equipment` | 1.1×1.1 |
| `flyinginstrument_07` | 飞毯 | MONSTER | `equipment` | 1.5×0.3 |
| `flyinginstrument_08` | 御风舟 | MONSTER | `equipment` | 2.0×1.2 |
| `fulutexiao_01` | 旋风特效 | MONSTER | `fulu` | 0.5×0.5 |
| `fulutexiao_09` | 特效 | MONSTER | `fulu` | 0.2×0.2 |
| `fulutexiao_26` | 大手特效 | MONSTER | `fulu` | 0.1×1.0 |
| `fulutexiao_27` | 剑魂 | MONSTER | `fulu` | 0.6×1.8 |
| `fulutexiao_34` | 黑球特效 | MONSTER | `fulu` | 0.2×1.0 |
| `fulutexiao_38` | 水龙特效 | MONSTER | `fulu` | 0.2×2.0 |
| `fulutexiao_44` | 云灵 | MONSTER | `fulu` | 0.8×2.0 |
| `fuqi_0301` | 祈愿灯 | MONSTER | `festival` | 0.5×1.0 |
| `gedang` | 格挡 | MONSTER | `skill` | 1.5×2.0 |
| `gongjvchan` | 开灵铲 | MONSTER | `equipment` | 0.5×1.0 |
| `gongjvchu` | 开灵锄 | MONSTER | `equipment` | 0.5×1.0 |
| `gongjvfu` | 开灵斧 | CREATURE | `equipment` | 0.7×1.0 |
| `gongjvgao` | 开灵镐 | MONSTER | `equipment` | 0.8×0.8 |
| `guanghuan` | 引路光环 | MONSTER | `world` | 1.0×0.2 |
| `guchong_01` | 鼓上蚤 | MONSTER | `guchong` | 0.5×0.8 |
| `guchong_03` | 飞蝗 | CREATURE | `guchong` | 0.5×0.5 |
| `guchong_04` | 黑蚁 | CREATURE | `guchong` | 0.5×0.4 |
| `guchong_05` | 荧光蛊 | MONSTER | `guchong` | 0.2×0.5 |
| `jieyvn` | 劫云 | MONSTER | `xiulian` | 35.0×5.0 |
| `lingwentexiao_2` | 灵纹 | CREATURE | `skill` | 3.0×0.1 |
| `mamian` | 马面 | MONSTER | `npc` | 2.5×6.0 |
| `murenzhuang` | 木人桩 | MONSTER | `combat` | 0.5×2.0 |
| `niutou` | 牛头 | MONSTER | `npc` | 2.5×6.0 |
| `pao_0401` | 旋转花 | MONSTER | `festival` | 0.2×0.2 |
| `pao_0501` | 冲天花 | MONSTER | `festival` | 0.2×0.1 |
| `pao_0601` | 螺旋花 | MONSTER | `festival` | 0.2×0.1 |
| `pao_0901` | 二踢脚 | MONSTER | `festival` | 0.2×0.5 |
| `projectile_cailiao_221` | — | MISC | `yihuo` | 0.5×0.5 |
| `projectile_cailiao_222` | — | MISC | `yihuo` | 0.5×0.5 |
| `projectile_cailiao_223` | — | MISC | `yihuo` | 0.5×0.5 |
| `projectile_cailiao_224` | — | MISC | `yihuo` | 0.5×0.5 |
| `projectile_cailiao_225` | — | MISC | `yihuo` | 0.5×0.5 |
| `projectile_cailiao_226` | — | MISC | `yihuo` | 0.5×0.5 |
| `projectile_cailiao_227` | — | MISC | `yihuo` | 0.5×0.5 |
| `projectile_cailiao_228` | — | MISC | `yihuo` | 0.5×0.5 |
| `projectile_cailiao_229` | — | MISC | `yihuo` | 0.5×0.5 |
| `projectile_cailiao_231` | — | MISC | `yihuo` | 0.5×0.5 |
| `projectile_cailiao_232` | — | MISC | `yihuo` | 0.5×0.5 |
| `projectile_cailiao_233` | — | MISC | `yihuo` | 0.5×0.5 |
| `projectile_cailiao_234` | — | MISC | `yihuo` | 0.5×0.5 |
| `projectile_cailiao_235` | — | MISC | `yihuo` | 0.5×0.5 |
| `projectile_cailiao_236` | — | MISC | `yihuo` | 0.5×0.5 |
| `projectile_cailiao_237` | — | MISC | `yihuo` | 0.5×0.5 |
| `projectile_cailiao_238` | — | MISC | `yihuo` | 0.5×0.5 |
| `projectile_cailiao_239` | — | MISC | `yihuo` | 0.5×0.5 |
| `projectile_fabao_001` | — | MISC | `equipment` | 0.5×0.5 |
| `projectile_fabao_002` | — | MISC | `equipment` | 0.5×0.5 |
| `projectile_fabao_003` | — | MISC | `equipment` | 0.5×0.5 |
| `projectile_fabao_004` | — | MISC | `equipment` | 0.5×0.5 |
| `projectile_fabao_005` | — | MISC | `equipment` | 0.5×0.5 |
| `projectile_fabao_006` | — | MISC | `equipment` | 0.5×0.5 |
| `projectile_fabao_007` | — | MISC | `equipment` | 0.5×0.5 |
| `projectile_fabao_008` | — | MISC | `equipment` | 0.5×0.5 |
| `projectile_fabao_010huoyan` | — | MISC | `equipment` | 0.5×0.5 |
| `projectile_fabao_014` | — | MISC | `equipment` | 0.5×0.5 |
| `projectile_fuchen` | — | MISC | `equipment` | 0.5×0.5 |
| `projectile_fulutexiao_05` | 剑气特效 | MISC | `fulu` | 0.5×0.5 |
| `projectile_fulutexiao_17` | 陨石特效 | MISC | `fulu` | 0.5×0.5 |
| `projectile_fulutexiao_19` | 剑特效 | MISC | `fulu` | 0.5×0.5 |
| `projectile_fulutexiao_29` | 丝线特效 | MISC | `fulu` | 0.5×0.5 |
| `projectile_fulutexiao_32` | 烈爆特效 | MISC | `fulu` | 0.5×0.5 |
| `projectile_fulutexiao_45` | 火炮特效 | MISC | `fulu` | 0.5×0.5 |
| `projectile_fulutexiao_46` | 火球特效 | MISC | `fulu` | 0.5×0.5 |
| `projectile_gongjvshechu` | — | MISC | `equipment` | 0.5×0.5 |
| `projectile_itemfulu_10` | — | MISC | `fulu` | 0.5×0.5 |
| `projectile_itemfulu_18` | — | MISC | `fulu` | 0.5×0.5 |
| `projectile_itemfulu_20` | — | MISC | `fulu` | 0.5×0.5 |
| `projectile_itemfulu_28` | — | MISC | `fulu` | 0.5×0.5 |
| `projectile_itemfulu_33` | — | MISC | `fulu` | 0.5×0.5 |
| `projectile_itemfulu_35` | — | MISC | `fulu` | 0.5×0.5 |
| `projectile_itemfulu_41` | — | MISC | `fulu` | 0.5×0.5 |
| `projectile_lingwentexiao` | — | MISC | `skill` | 0.5×0.5 |
| `projectile_pao_01` | — | MISC | `festival` | 0.5×0.5 |
| `projectile_pao_08` | — | MISC | `festival` | 0.5×0.5 |
| `projectile_pao_13` | — | MISC | `festival` | 0.5×0.5 |
| `projectile_skill_arrow_01` | — | MISC | `skill` | 0.5×0.5 |
| `projectile_skill_arrow_02` | — | MISC | `skill` | 0.5×0.5 |
| `projectile_skill_arrow_03` | — | MISC | `skill` | 0.5×0.5 |
| `projectile_skill_arrow_04` | — | MISC | `skill` | 0.5×0.5 |
| `projectile_skill_arrow_05` | — | MISC | `skill` | 0.5×0.5 |
| `projectile_skill_arrow_06` | — | MISC | `skill` | 0.5×0.5 |
| `projectile_skill_arrow_07` | — | MISC | `skill` | 0.5×0.5 |
| `projectile_skill_arrow_08` | — | MISC | `skill` | 0.5×0.5 |
| `projectile_skill_arrow_09` | — | MISC | `skill` | 0.5×0.5 |
| `projectile_skill_arrow_10` | — | MISC | `skill` | 0.5×0.5 |
| `projectile_skill_fire_01` | — | MISC | `skill` | 0.5×0.5 |
| `projectile_skill_gold_01` | — | MISC | `skill` | 0.5×0.5 |
| `projectile_skill_gold_03` | — | MISC | `skill` | 0.5×0.5 |
| `projectile_skill_ice_01` | — | MISC | `skill` | 0.5×0.5 |
| `projectile_skill_ice_02` | — | MISC | `skill` | 0.5×0.5 |
| `projectile_skill_ice_03` | — | MISC | `skill` | 0.5×0.5 |
| `projectile_skill_light_01` | — | MISC | `skill` | 0.5×0.5 |
| `projectile_skill_light_02` | — | MISC | `skill` | 0.5×0.5 |
| `projectile_skill_light_04` | — | MISC | `skill` | 0.5×0.5 |
| `projectile_skill_rock_01` | — | MISC | `skill` | 0.5×0.5 |
| `projectile_skill_tree_01` | — | MISC | `skill` | 0.5×0.5 |
| `projectile_skill_water_0101` | — | MISC | `skill` | 0.5×0.5 |
| `projectile_skill_water_03` | — | MISC | `skill` | 0.5×0.5 |
| `projectile_skill_water_05` | — | MISC | `skill` | 0.5×0.5 |
| `projectile_skillwind_01` | — | MISC | `skill` | 0.5×0.5 |
| `projectile_tiandaobaoxiangitem` | — | MISC | `treasure` | 0.5×0.5 |
| `projectile_zhenyang_01` | — | MISC | `zhenfa` | 0.5×0.5 |
| `shanghaifanwei` | 伤害范围显示 | MONSTER | `skill` | 1.0×0.1 |
| `shitiputuan` | 蒲团 | MONSTER | `decor` | 0.4×0.1 |
| `shitiyizi` | 座椅 | MONSTER | `decor` | 0.4×0.5 |
| `silkwormentity` | 灵蚕 | MONSTER | `craft` | 0.5×0.4 |
| `silkwormentitygold` | 独角蚕 | MONSTER | `craft` | 0.5×0.4 |
| `silkwormmoth` | 灵蛾 | MONSTER | `craft` | 0.9×0.5 |
| `silkwormmothgold` | 独角蛾 | MONSTER | `craft` | 0.9×0.5 |
| `skill_fire_02` | 大火球 | MONSTER | `skill` | 0.5×0.5 |
| `skill_fire_06` | 火鸟术 | MONSTER | `skill` | 1.0×0.5 |
| `skill_fire_07` | 火焰漩涡 | MONSTER | `skill` | 0.5×0.5 |
| `skill_fire_08` | 火龙卷 | MONSTER | `skill` | 0.5×0.5 |
| `skill_gold_0201` | 金刚轮 | MONSTER | `skill` | 3.0×3.0 |
| `skill_ice_04` | 冰天雪地 | MONSTER | `skill` | 3.0×0.2 |
| `skill_ice_05` | 裂冰斩 | MONSTER | `skill` | 0.5×2.0 |
| `skill_light_03` | 闪光术 | MONSTER | `skill` | 0.5×0.5 |
| `skill_rock_02` | 滚石术 | MONSTER | `skill` | 1.5×1.5 |
| `skill_rock_03` | 天外陨石 | MONSTER | `skill` | 0.5×0.5 |
| `skill_rock_04` | 化石手 | MONSTER | `skill` | 0.5×1.0 |
| `skill_rock_05` | 巨石锤 | MONSTER | `skill` | 1.0×1.0 |
| `skill_thunder_08` | 掌心雷 | MONSTER | `skill` | 0.5×0.5 |
| `skill_thunder_10` | 惊雷阵 | MONSTER | `skill` | 0.5×0.5 |
| `skill_tree_04` | 乱枝 | MONSTER | `skill` | 0.5×0.5 |
| `skill_tree_05` | 木篱术 | MONSTER | `skill` | 1.0×3.0 |
| `skill_tree_06` | 毒蔓鞭 | MONSTER | `skill` | 0.5×0.5 |
| `skill_water_01` | 水蛇鞭 | MONSTER | `skill` | 1.5×2.0 |
| `skill_water_02` | 水龙吟 | MONSTER | `skill` | 3.0×4.0 |
| `skill_water_04` | 空浮球 | MONSTER | `skill` | 1.0×1.0 |
| `skill_water_06` | 水灵阵 | MONSTER | `skill` | 0.7×0.1 |
| `skill_water_07` | 玲珑阵 | MONSTER | `skill` | 0.5×0.5 |
| `skillwind_02` | 聚风术 | MONSTER | `skill` | 0.5×0.5 |
| `skillwind_05` | 爆气 | MONSTER | `skill` | 0.6×0.5 |
| `skillwind_06` | 黑风 | MONSTER | `skill` | 0.5×0.5 |
| `skillyin_01` | 起尸诀 | MONSTER | `skill` | 0.6×1.9 |
| `swordsmanship_01` | 中平剑法 | MONSTER | `skill` | 1.0×0.2 |
| `swordsmanship_02` | 柔云剑法 | MONSTER | `skill` | 0.8×0.2 |
| `swordsmanship_03` | 拜年剑法 | MONSTER | `skill` | 1.0×0.2 |
| `swordsmanship_04` | 弱鸡剑法 | MONSTER | `skill` | 1.0×0.2 |
| `tianjie_03` | 天劫滚雷 | MONSTER | `xiulian` | 0.5×0.5 |
| `tianjie_05` | 天劫雷柱 | MONSTER | `xiulian` | 0.5×1.0 |
| `tianjie_07` | 化灵雷龙 | MONSTER | `xiulian` | 0.5×1.0 |
| `wuchangbai` | 白无常 | MONSTER | `npc` | 0.6×3.0 |
| `wuchanghei` | 黑无常 | MONSTER | `npc` | 0.6×3.0 |
| `xvkongliexi` | 虚空裂隙 | MONSTER | `skill` | 1.0×2.4 |
| `yanwang` | 阎王 | MONSTER | `npc` | 0.6×12.0 |
| `yvanyingchuqiao` | 元婴出窍中 | MONSTER | `skill` | 0.7999999999999999×1.4 |
| `zhenfashiti` | 阵法 | MONSTER | `zhenfa` | 0.6×0.7 |
| `zhenjineng_03` | Zhenjineng 0 3 | MONSTER | `zhenfa` | 0.6×1.0 |

## 7. 功法典籍（共 67 项）

来源：`src/main/resources/content/gongfa/techniques.json`。

| 表号 (list) | 签号 (roll) | 功法名称 | 品阶 / 体质要求 | 绑定物品 ID | 简介 |
| --- | --- | --- | --- | --- | --- |
| 1 | 1 | 五行基础 | 黄阶一级 / 无 | `yvanchuxiuzhen:book_022` | 玩家最最基础的功法，没有特殊之处。 |
| 1 | 2 | 分金术 | 黄阶三级 / 金 | `yvanchuxiuzhen:book_013` | 金属性基础功法，额外增加金系技能攻击力。 |
| 1 | 3 | 静波籍 | 黄阶三级 / 水 | `yvanchuxiuzhen:book_014` | 水属性基础功法，额外增加水系技能攻击力。 |
| 1 | 4 | 长青功 | 黄阶三级 / 木 | `yvanchuxiuzhen:book_015` | 木属性基础功法，额外增加木系技能攻击力。 |
| 1 | 5 | 弄焰诀 | 黄阶三级 / 火 | `yvanchuxiuzhen:book_016` | 火属性基础功法，额外增加火系技能攻击力。 |
| 1 | 6 | 厚土诀 | 黄阶三级 / 土 | `yvanchuxiuzhen:book_017` | 土属性基础功法，额外增加土系技能攻击力。 |
| 1 | 7 | 清风诀 | 黄阶五级 / 木火水 | `yvanchuxiuzhen:book_015` | 风系功法，会额外增加移动速度。 |
| 1 | 8 | 御雷法 | 黄阶四级 / 火木 | `yvanchuxiuzhen:book_013` | 御雷功法，额外增加移动速度，被雷劈中时可以增加法术攻击一段时间。 |
| 1 | 9 | 阴元功 | 黄阶二级 / 阴水 | `yvanchuxiuzhen:book_007` | 相传此功法是由某个玄阶的双修功法分离出来的，不得不说是种遗憾。 |
| 1 | 10 | 繁星呓语 | 黄阶五级 / 土水 | `yvanchuxiuzhen:book_022` | 在夜晚时获得额外灵力恢复。 |
| 2 | 1 | 寒脉诀 | 黄阶六级 / 水金 | `yvanchuxiuzhen:book_014` | 注重防御与法术防御的功法。 |
| 2 | 2 | 明光诀 | 黄阶七级 / 阳火 | `yvanchuxiuzhen:book_029` | 额外增加火系技能的伤害，并且沐浴在阳光下修炼会有额外修为加成。 |
| 2 | 3 | 御血术 | 黄阶九级 / 水木 | `yvanchuxiuzhen:book_006` | 血道入门级功法，亦是一种魔功。 |
| 2 | 4 | 行尸御火 | 黄阶八级 / 阴火 | `yvanchuxiuzhen:book_008` | 死灵类功法，学习后获得起尸诀法术 |
| 3 | 1 | 五行褪凡 | 玄阶一级 / 无 | `yvanchuxiuzhen:book_022` | 比《五行基础功法》要好一些，作为过渡功法亦不错。 |
| 3 | 2 | 苍痕诀 | 玄阶三级 / 金 | `yvanchuxiuzhen:book_013` | 金属性基础功法，额外增加金系技能攻击力。 |
| 3 | 3 | 乱流诀 | 玄阶三级 / 水 | `yvanchuxiuzhen:book_014` | 水属性基础功法，额外增加水系技能攻击力。 |
| 3 | 4 | 哺灵诀 | 玄阶三级 / 木 | `yvanchuxiuzhen:book_015` | 木属性基础功法，额外增加木系技能攻击力。 |
| 3 | 5 | 灼光诀 | 玄阶三级 / 火 | `yvanchuxiuzhen:book_016` | 火属性基础功法，额外增加火系技能攻击力。 |
| 3 | 6 | 尘丰诀 | 玄阶三级 / 土 | `yvanchuxiuzhen:book_017` | 土属性基础功法，额外增加土系技能攻击力。 |
| 3 | 7 | 丝缕打叶诀 | 玄阶五级 / 木火水 | `yvanchuxiuzhen:book_015` | 风系功法，会额外增加移动速度。 |
| 3 | 8 | 雷脉功 | 玄阶四级 / 火木 | `yvanchuxiuzhen:book_013` | 御雷功法，额外增加移动速度，被雷劈中时可以增加法术攻击一段时间。 |
| 3 | 9 | 玄阴诀 | 玄阶二级 / 阴水 | `yvanchuxiuzhen:book_007` | 在阴气极盛的地方修炼，可以事半功倍。 |
| 3 | 10 | 流星春水 | 玄阶五级 / 土水 | `yvanchuxiuzhen:book_022` | 攻击时一定几率召唤流星砸向前方。 |
| 3 | 11 | 聚元功 | 玄阶二级 / 金水木火 | `yvanchuxiuzhen:book_022` | 修炼时额外获得（0.25*功法等级）%点修为。 |
| 4 | 1 | 地脉寒元功 | 玄阶六级 / 水金 | `yvanchuxiuzhen:book_014` | 注重防御与法术防御的功法。 |
| 4 | 2 | 大光明功 | 玄阶七级 / 阳火 | `yvanchuxiuzhen:book_029` | 金属性基础功法，额外增加金系技能攻击力。 |
| 4 | 3 | 汲血功 | 玄阶八级 / 水木 | `yvanchuxiuzhen:book_006` | 每个血道技能命中敌人时，获得1点血精。 |
| 4 | 4 | 真言吒雷诀 | 玄阶九级 / 火 | `yvanchuxiuzhen:book_013` | 习得此功法后即可获得《地滚雷》技能。 |
| 5 | 1 | 混元五行功 | 地阶一级 / 无 | `yvanchuxiuzhen:book_022` | 玩家灵根越多，战斗获得的额外经验就越多：1灵根10%，5灵根50%。 |
| 5 | 2 | 金曜真经 | 地阶三级 / 金 | `yvanchuxiuzhen:book_013` | 金属性高级功法，额外增加金系技能攻击力。 |
| 5 | 3 | 幽水真经 | 地阶三级 / 水 | `yvanchuxiuzhen:book_014` | 水属性高级功法，额外增加水系技能攻击力。 |
| 5 | 4 | 乙木真经 | 地阶三级 / 木 | `yvanchuxiuzhen:book_015` | 木属性高级功法，额外增加木系技能攻击力。 |
| 5 | 5 | 炽焰真经 | 地阶三级 / 火 | `yvanchuxiuzhen:book_016` | 火属性高级功法，额外增加火系技能攻击力。 |
| 5 | 6 | 重峦真经 | 地阶三级 / 土 | `yvanchuxiuzhen:book_017` | 土属性高级功法，额外增加土系技能攻击力。 |
| 5 | 7 | 长空云转诀 | 地阶五级 / 木火水 | `yvanchuxiuzhen:book_015` | 风系功法，会额外增加移动速度。 |
| 5 | 8 | 五雷炼体诀 | 地阶四级 / 火木 | `yvanchuxiuzhen:book_013` | 御雷功法，额外增加移动速度，被雷劈中时可以增加法术攻击一段时间。 |
| 5 | 9 | 化阴大法 | 地阶二级 / 阴水 | `yvanchuxiuzhen:book_007` | 在阴气极盛的地方修炼，可以事半功倍。 |
| 5 | 10 | 星君诀 | 地阶五级 / 土水 | `yvanchuxiuzhen:book_022` | 注重法术防御与恢复的功法，并且在攻击时一定几率召唤流星砸向前方。 |
| 5 | 11 | 聚灵小周天神功 | 地阶二级 / 金水木火 | `yvanchuxiuzhen:book_022` | 修炼时额外获得（0.5*功法等级）%点修为。 |
| 5 | 12 | 阡陌心诀 | 地阶五级 / 无 | `yvanchuxiuzhen:book_007` | 强化精神力的功法，可以额外为精神攻击与精力上限增加6点上限。 |
| 6 | 1 | 霜降真元功 | 地阶六级 / 水金 | `yvanchuxiuzhen:book_014` | 注重防御与法术防御的功法。 |
| 6 | 2 | 明镜映心诀 | 地阶七级 / 阳火 | `yvanchuxiuzhen:book_029` | 额外增加火系技能的伤害，并且沐浴在阳光下修炼会有额外修为加成。 |
| 6 | 3 | 人皇诀 | 地阶八级 / 水土 | `yvanchuxiuzhen:book_002` | 远古人皇创立的功法，修习此功法可以提高在人族的统御力。 |
| 6 | 4 | 崩天诀 | 地阶九级 / 金火 | `yvanchuxiuzhen:book_010` | 一门走极端的功法，极致的攻击强化。 |
| 6 | 5 | 无常乱 | 地阶七级 / 阴阳 | `yvanchuxiuzhen:book_028` | 此功法对精神力的强化效果更显著一些。 |
| 6 | 6 | 紫薇吐纳 | 地阶六级 / 无 | `yvanchuxiuzhen:book_009` | 运转功法与紫薇星共鸣，在星夜下修炼会有额外修为加成。 |
| 6 | 7 | 地血大法 | 地阶六级 / 水木 | `yvanchuxiuzhen:book_015` | 每个血道技能命中敌人时，恢复（功法等级/2）点血量，满血时掉落1点血精。 |
| 6 | 8 | 地煞尸魔功 | 地阶八级 / 阴火 | `yvanchuxiuzhen:book_013` | 死灵类功法，修习此功法可以提高炼尸的成功率。 |
| 7 | 1 | 五行补天神功 | 天阶一级 / 无 | `yvanchuxiuzhen:book_022` | 玩家灵根等级总和越多，战斗获得的额外经验获取量越多：1灵根等级5%，45灵根等级225% |
| 7 | 2 | 金光玄功 | 天阶三级 / 金 | `yvanchuxiuzhen:book_013` | 金属性顶级功法之一，额外增加金系技能攻击力。 |
| 7 | 3 | 天河落 | 天阶三级 / 水 | `yvanchuxiuzhen:book_014` | 水属性顶级功法之一，额外增加水系技能攻击力。 |
| 7 | 4 | 百草真经 | 天阶三级 / 木 | `yvanchuxiuzhen:book_015` | 木属性顶级功法之一，额外增加木系技能攻击力。 |
| 7 | 5 | 焚烬炽火诀 | 天阶三级 / 火 | `yvanchuxiuzhen:book_016` | 火属性顶级功法之一，额外增加火系技能攻击力。 |
| 7 | 6 | 擎山震地功 | 天阶三级 / 土 | `yvanchuxiuzhen:book_017` | 土属性顶级功法之一，额外增加土系技能攻击力。 |
| 7 | 7 | 扶摇天罗功 | 天阶五级 / 木火水 | `yvanchuxiuzhen:book_015` | 风系功法，会额外增加移动速度，也是移速增加最多的功法。 |
| 7 | 8 | 九霄真雷功 | 天阶四级 / 火木 | `yvanchuxiuzhen:book_013` | 御雷功法，额外增加移动速度，被雷劈中时可以增加法术攻击一段时间。 |
| 7 | 9 | 擎天阴魔功 | 天阶二级 / 阴水 | `yvanchuxiuzhen:book_007` | 由魔族功法改动而来，在阴气极盛的地方修炼，可以事半功倍。 |
| 7 | 10 | 聚灵大周天神功 | 天阶二级 / 金水木火 | `yvanchuxiuzhen:book_022` | 修炼时额外获得（1*功法等级）%点修为。 |
| 7 | 11 | 天衍神功 | 天阶五级 / 阴阳 | `yvanchuxiuzhen:book_022` | 强化精神力的强大功法，可以额外为精神攻击与精力上限增加10点上限。 |
| 7 | 12 | 血魔祭魂秘法 | 天阶一级 / 水木 | `yvanchuxiuzhen:book_006` | 血道顶级功法，每次普攻额外造成（功法等级/2）点真实伤害，并获得2点血精。 |
| 8 | 1 | 九幽寒魄大法 | 天阶六级 / 水金 | `yvanchuxiuzhen:book_007` | 注重防御与法术防御的功法。 |
| 8 | 2 | 亘古元光功 | 天阶七级 / 阳火 | `yvanchuxiuzhen:book_029` | 额外增加火系技能的伤害，并且沐浴在阳光下修炼会有额外修为加成。 |
| 8 | 3 | 天帝君临 | 天阶七级 / 五 | `yvanchuxiuzhen:book_002` | 最强人族功法之一，对五行属性的技能都有不小增幅。 |
| 8 | 4 | 金廷落 | 天阶八级 / 金火 | `yvanchuxiuzhen:book_023` | 最强人族功法之一，上古时期专门对抗天庭而创立的功法，普通攻击增加 功法等级*0.5 点真实伤害。 |
| 8 | 5 | 天王诀 | 天阶六级 / 土火 | `yvanchuxiuzhen:book_018` | 强大的天阶功法，注重强化攻击力，灵力与精力的恢复速度也更快。 |
| 8 | 6 | 道转天地诀 | 天阶十级 / 无 | `yvanchuxiuzhen:book_004` | 最强人族功法之一，追求道法本源，反而不会对灵根有需求。 |

## 8. 副本秘境（共 45 项）

来源：`src/main/resources/content/dungeon/dungeons.json`。

| 副本 ID | 副本名称 | 时限 (秒) | 奖励条目数 | 代表奖励物 |
| --- | --- | --- | --- | --- |
| `default` | 花妖挑战 | 240 | 5 | 特殊皮革×2 |
| `tower_1289_88_-582` | 极地之王 | 480 | 10 | 五级灵石×10、五级妖丹×1、天堑金轮×1、水龙吟×1 |
| `tower_1286_88_-579` | 幽空魅影 | 240 | 10 | 五级灵石×10、五级妖丹×1、天堑金轮×1、水龙吟×1 |
| `tower_1281_88_-579` | 火焰挑战 | 240 | 1 | 五级妖兽材料袋(21至25级材料)×1 |
| `tower_1278_88_-582` | 天空连战 | 480 | 1 | 五级妖兽材料袋(21至25级材料)×1 |
| `tower_1278_88_-587` | 深寒 | 480 | 6 | 五级灵石×10、五级妖丹×1、银铁战甲头盔×1、银铁战甲胸甲×1 |
| `tower_1281_88_-590` | 山林挑战 | 480 | 6 | 五级灵石×10、五级妖丹×1、银铁战甲头盔×1、银铁战甲胸甲×1 |
| `tower_1286_88_-590` | 猫猫猫猫！ | 540 | 4 | 五级灵石×10、五级妖丹×1、六级辟谷丹×1、五级堕血丹×1 |
| `tower_1289_88_-587` | 小玄武 | 480 | 4 | 五级灵石×10、五级妖丹×1、六级辟谷丹×1、五级堕血丹×1 |
| `tower_1281_83_-590` | 熊怒 | 240 | 10 | 四级灵石×10、四级妖丹×1、碎裂金芒×1、捆妖轮×1 |
| `tower_1286_83_-590` | 白影 | 360 | 10 | 四级灵石×10、四级妖丹×1、碎裂金芒×1、捆妖轮×1 |
| `tower_1289_83_-587` | 制空连战 | 480 | 1 | 四级妖兽材料袋(16至20级材料)×1 |
| `tower_1289_83_-582` | 冲锋连战 | 480 | 1 | 四级妖兽材料袋(16至20级材料)×1 |
| `tower_1286_83_-579` | 双刀挑战 | 240 | 6 | 四级灵石×10、四级妖丹×1、漆铜战甲头盔×1、漆铜战甲胸甲×1 |
| `tower_1281_83_-579` | 山泽挑战 | 480 | 6 | 四级灵石×10、四级妖丹×1、漆铜战甲头盔×1、漆铜战甲胸甲×1 |
| `tower_1278_83_-582` | 误伤 | 480 | 5 | 四级灵石×10、四级妖丹×1、四级辟谷丹×1、四级堕血丹×1 |
| `tower_1278_83_-587` | 山中无老虎 | 480 | 5 | 四级灵石×10、四级妖丹×1、四级辟谷丹×1、四级堕血丹×1 |
| `tower_1291_78_-581` | 银月狼王 | 480 | 22 | 三级灵石×10、三级妖丹×1、碎裂金芒×1、捆妖轮×1 |
| `tower_1287_78_-577` | 如虎添翼 | 360 | 22 | 三级灵石×10、三级妖丹×1、碎裂金芒×1、捆妖轮×1 |
| `tower_1280_78_-577` | 黑熊连战 | 480 | 1 | 三级妖兽材料袋(11至15级材料)×1 |
| `tower_1276_78_-581` | 长角连战 | 480 | 1 | 三级妖兽材料袋(11至15级材料)×1 |
| `tower_1276_78_-588` | 冰原挑战 | 480 | 6 | 三级灵石×10、三级妖丹×1、山甲头盔×1、山甲胸甲×1 |
| `tower_1280_78_-592` | 林海挑战 | 480 | 6 | 三级灵石×10、三级妖丹×1、山甲头盔×1、山甲胸甲×1 |
| `tower_1287_78_-592` | 为虎作伥 | 480 | 9 | 三级灵石×10、三级妖丹×1、三级辟谷丹×1、二级回春丹×1 |
| `tower_1291_78_-588` | 占卜 | 480 | 9 | 三级灵石×10、三级妖丹×1、三级辟谷丹×1、二级回春丹×1 |
| `tower_1292_72_-580` | 青藤蛇影 | 240 | 9 | 二级灵石×10、二级妖丹×1、水连鞭×1、碎裂金芒×1 |
| `tower_1288_72_-576` | 银翼苍空 | 240 | 9 | 二级灵石×10、二级妖丹×1、水连鞭×1、碎裂金芒×1 |
| `tower_1279_72_-576` | 月狼连战 | 480 | 1 | 二级妖兽材料袋(6至10级材料)×1 |
| `tower_1275_72_-580` | 灵猫连战 | 480 | 1 | 二级妖兽材料袋(6至10级材料)×1 |
| `tower_1275_72_-589` | 原野挑战 | 480 | 6 | 二级灵石×10、二级妖丹×1、铁胄甲头盔×1、铁胄甲胸甲×1 |
| `tower_1279_72_-593` | 聚灵挑战 | 360 | 6 | 二级灵石×10、二级妖丹×1、铁胄甲头盔×1、铁胄甲胸甲×1 |
| `tower_1288_72_-593` | 狼的诱惑 | 480 | 10 | 二级灵石×10、二级妖丹×1、一级辟谷丹×1、二级辟谷丹×1 |
| `tower_1292_72_-589` | 采蘑菇 | 480 | 10 | 二级灵石×10、二级妖丹×1、一级辟谷丹×1、二级辟谷丹×1 |
| `tower_1279_65_-576` | 百花缭乱 | 240 | 6 | 一级灵石×10、一级妖丹×1、灵木×4、韧麻×4 |
| `tower_1276_65_-577` | 桃花深处 | 240 | 6 | 一级灵石×10、一级妖丹×1、珲黄玉×2、青藤毒素×8 |
| `tower_1275_65_-580` | 海风 | 240 | 6 | 一级灵石×10、一级妖丹×1、粘稠混合物×2、厚甲×6 |
| `tower_1275_65_-589` | 花妖连战 | 480 | 6 | 一级灵石×10、一级妖丹×1、灵羚连角×4、孢子石×4 |
| `tower_1276_65_-592` | 羚羊连战 | 480 | 6 | 一级灵石×10、一级妖丹×1、灵羚连角×4、孢子石×4 |
| `tower_1279_65_-593` | 瞽猪连战 | 480 | 6 | 一级灵石×10、一级妖丹×1、灵布×4、上等皮毛×4 |
| `tower_1288_65_-593` | 素食挑战 | 480 | 5 | 一级灵石×10、一级妖丹×1、粢饭糕×4、海棠糕×4 |
| `tower_1291_65_-592` | 小小挑战 | 480 | 7 | 一级灵石×10、一级妖丹×1、粘稠混合物×2、厚甲×8 |
| `tower_1292_65_-589` | 猴山挑战 | 480 | 7 | 一级灵石×10、一级妖丹×1、猴儿酒×4、林桃×4 |
| `tower_1292_65_-580` | 潜伏 | 240 | 6 | 一级灵石×10、一级妖丹×1、发酵苹果×4、花瓣×8 |
| `tower_1291_65_-577` | 亲亲抱抱举高高 | 240 | 5 | 一级灵石×10、一级妖丹×1、厚甲×4、虫翅×4 |
| `tower_1288_65_-576` | 小鹿乱撞 | 240 | 7 | 一级灵石×10、一级妖丹×1、白狼毛×4、虫翅×4 |

## 9. 商店名录（共 39 项）

来源：`src/main/resources/content/economy/shop_catalogs.json`。

| 商铺 ID | 商铺名称 | 店主名称 | 商品数 | 货币类型 | 商铺简介 |
| --- | --- | --- | --- | --- | --- |
| `bank` | 通宝商盟 | 通宝商盟 | 29 | 灵石 | 这是通宝商盟的商店，里面有数量众多的稀世珍宝！ |
| `npc02` | 符箓商人 | 符箓商 | 21 | 灵石、金银 | 在此可以用灵石买到与符箓相关的物品。 |
| `npc03` | 材料商人 | 材料商 | 44 | 灵石、金银 | 在此可以用灵石买到各种材料。 |
| `npc05` | 百福草药商 | 百福草药商 | 20 | 灵石 | 可以在这里买点草药炼制基础丹药。 |
| `npc06` | 菜摊老板 | 菜摊老板 | 63 | 金银 | 在这里可以买到大量蔬菜。 |
| `npc07` | 铁匠 | 铁匠 | 28 | 灵石、金银 | 在这里可以买到炼器图纸。 |
| `npccaishenye` | 财神宝库 | 财神 | 17 | 金银 | 在这里可以买到春节相关的物品，绝对物美价廉。 |
| `npc09_ores` | 矿石商人 | 矿石商人 | 12 | 灵石 | 在这里可以买到很多矿石材料。 |
| `npc10_info` | 中级材料商 | 中级材料 | 0 | — | 在此购买中级材料 |
| `npc11_info` | 高级材料商 | 高级材料 | 0 | — | 在此购买高级材料 |
| `huafancheng_clothing_repaired` | 陈氏服饰 | 陈氏 | 11 | 灵石 | 在这里可以买到初级服饰和一些布匹。 |
| `preset_n627_64_n749` | — | — | 5 | 灵石、金银 | — |
| `preset_n607_64_n786` | — | — | 24 | 灵石 | — |
| `preset_n860_176_n248` | — | — | 22 | 灵石 | — |
| `preset_n861_176_n242` | — | — | 24 | 灵石 | — |
| `preset_1482_93_38` | — | — | 11 | 灵石 | — |
| `preset_1483_93_38` | — | — | 16 | 灵石 | — |
| `preset_n114_64_n277` | 图书 | 图书 | 17 | 灵石、金银 | 知识无价！在这里寻找需要的知识。 |
| `preset_n47_67_n356` | — | — | 14 | 灵石 | — |
| `preset_n51_64_n320` | — | — | 11 | 灵石 | — |
| `chongguanhecun_61_5_110_s1` | 鱼贩 | 鱼贩 | 5 | 灵石、金银 | 在这里可以买各种鱼类。 |
| `chongguanhecun_81_5_73_s1` | 猎户 | 猎户 | 24 | 灵石 | 在这里可以买到一些妖兽材料。 |
| `chongguanhecun_83_10_159_s1` | 大妈 | 大妈 | 53 | 金银 | 在这里可以买到一些种籽。 |
| `fanhuacheng08_14_2_28_s1` | 酒楼 | 掌柜 | 8 | 金银 | 在这里可以买到酒楼的招牌菜。 |
| `fanhuacheng08_23_2_31_s1` | 浦家早点 | 老浦 | 9 | 金银 | 在这里可以买到早点。 |
| `fanhuacheng08_35_2_31_s1` | 徐阿肉铺 | 徐阿 | 5 | 金银 | 在这里可以买到一些肉。 |
| `fanhuacheng09_21_2_16_s1` | 陈氏服饰 | 陈氏 | 11 | 灵石 | 在这里可以买到初级服饰。 |
| `fanhuacheng09_22_2_10_s1` | 纺织材料 | 小春 | 4 | 灵石、金银 | 在这里可以买到一些女红物品。 |
| `fanhuacheng12_21_5_28_s1` | 藏经阁 | 道清 | 19 | 灵石 | 在这里可以买到一些功法技能。 |
| `fanhuacheng12_25_5_28_s1` | 技能 | 道清 | 14 | 灵石 | 在这里可以买到一些功法技能。 |
| `yewaiyingdi_17_1_15_s1` | 食谱商店 | 通用 | 22 | 金银 | 在此处可以购买很多食谱配方。 |
| `yongbingyingdi_8_2_25_s1` | 三两金 | 三两金 | 31 | 灵石 | 三两金的功法商店。 |
| `yongbingyingdi_9_2_25_s1` | 三两金 | 三两金 | 11 | 灵石 | 三两金的图纸商店。 |
| `yongbingyingdi_10_2_25_s1` | 三两金 | 三两金 | 16 | 灵石 | 三两金的武器商店。 |
| `yongbingyingdi_5_3_8_s1` | 花刀宝库 | 花刀手 | 2 | 灵石 | 这里卖一些你可能会感兴趣的东西。 |
| `yongbingyingdi_23_4_6_s1` | 丹药商店 | 九里香 | 14 | 灵石 | 这里卖一些九里香自己炼制的丹药。 |
| `yvnqingpai_21_35_25_s1` | 赵枫月 | 赵枫月 | 24 | 灵石 | 赵枫月打造的各式武器。 |
| `yvnqingpai_22_35_19_s1` | 赵枫月 | 赵枫月 | 22 | 灵石 | 高端图纸。 |
| `businessman_07` | 铁匠 | 铁匠 | 19 | 灵石、金银 | 在这里可以买到炼器图纸。 |
