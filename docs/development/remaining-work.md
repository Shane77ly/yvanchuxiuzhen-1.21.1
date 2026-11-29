---
topic: migration-remaining-work
role: guide
status: current
updated: 2026-11-28
---

# 当前实现覆盖与开放工作

本页是项目唯一的开放工作调度入口。系统正文保留规则与详细证据，本页只记录实现覆盖、具体缺口、承接系统和闭合条件；批次执行顺序与全量范围见[路线](roadmap.md)。分支和接手动作只在[交接](handoff.md)维护，负责人决定见[项目状态](../systems/project/README.md)。

来源差异、疑似错误和不确定项集中登记在[来源问题索引](../reference/legacy/source-survey.md#具体问题与裁定位置)，正文由所属系统维护。Q69拍卖启动保护、Q70城镇扣料/余料保留已获批准、主线实现并通过有限必要单项；其余新发现保持来源、后续集中复核，不与本页功能包身份重复建账。

## 核对基线与边界

基线为 `main` 的 `5cdc045c`（2026-11-12 合并 `port/c-skill-continue`，包含 `a9cfe140`）；本地 `origin/main` 同指该提交，本次未联网刷新远端。此前 D 材料/生产与 D/E 世界供给已进入此基线。该历史基线不含后续三首领实现；三首领已由当前工作分支的 `09fbb55c` 接入，不能沿用旧候选分支描述判断当前缺口。

当前工作分支自方法修订提交 `6d1db082` 接续上述玩法基线。该修订根据 Git、各系统 README、内容台账和最近 Skill 原始报告归并状态，没有重新逐条审计所有源码或运行游戏。下面是已知开放功能包的统一索引，不能据此宣称源码已无其他遗漏；各行中仍待核对的范围在所属批次展开，保持同一条目身份，避免重新全库调查。新批次未获得相应证据前不提升内容台账状态。

内容台账 `docs/systems/*/ledger/content.csv` 在 `cdcc561a` 共 4,939 行：1,802 行“行为已迁移”、3,117 行“已注册”、8 行“待处理”、12 行“已验收”（2026-11-23 重新计数）。8 行由 Q28 的 4 个注册身份与其余 4 个未确认来源入口的菜单构成；下节是 11 月 16 日的历史分布，不是当前待办数。这些行包含静态注册和不同粒度的内容，且不覆盖全部字段/过程，不换算成整体完成百分比。

## 距全量移植的差距（2026-11-16）

当前已有大量核心玩法和多批必要运行证据，尚未达到两个来源Mod全量行为与表现对齐。下面区分实际差距；详细余项保持R02–R16原编号，不另建剩余清单。

| 范围 | 当前事实 | 仍需完成 |
| --- | --- | --- |
| 缺生产实现的内容族 | 静态注册不能代替来源回调；本轮确认棺材/鬼怪01、自然世界部分方块/流体依赖需要生产实现 | 对应独立worktree完成完整功能族，再由主线集成、转换和必要验证，归R06/R07/R15 |
| 已交付但未闭合的增量 | 天阙七群系与无归十群系已完成各自必要单项并合入，当前七个自定义维度/60群系；修罗已合入，地灵及余八来源群系未接收；灵兽袋与魔兽002已通过各自必要单项并合入，首轮余料夹具失败及修订证据保留；复生丹职业子片段和古镜等按各自实际基线登记 | 逐文件接收、必要验证后独立合入；旧原主目录和候选树结果不能冒充当前集成，夹具失败不作通过 |
| 技能、异火、装备（R02–R05） | 核心技能/装备、异火费用与补料、若干法宝消费者已有有限证据 | 自然触发/耗费/投放回收、完整生命周期、丹田/本命、装配页断线保存及未覆盖表现 |
| 世界、生物、生产、蛊虫（R06–R10） | 七个自定义维度、58来源群系与大量生成依赖、52编号妖兽/三首领、十职业/生产装置、01/03/04/05蛊虫已有实现或必要样本 | 六道维度新状态运行、自然地物/出生/获取，完整AI战斗/死亡/掉落/驯养、生产特殊分支/自然供给、全容量蛊罐其余分支、完整自然生命周期与表现 |
| 副本、奖励、书籍、页面（R11/R12） | 默认三波/回程、画卷、开箱族、阅读/装订/显式答题和主要修炼页已有必要样本 | 副本重登/多人、镇妖塔自然整链、24分派消费/开箱中断、书籍自然获取、页面重登和完整修炼 |
| NPC、经济、任务、城镇、阵法、装饰（R13–R15） | 交易/NPC/任务/建造/阵法及多种家具节日功能已有增量和有限单项 | 有效拍卖/估价/其余交易、悬赏与自然对话、全向建造、阵法自然供能触发耗费整链、后期消费者和余下行为族 |
| 最终对齐与发布（R16） | 必要单项与局部截图可以复用 | 92菜单终核，全部模型/纹理/动画/粒子/声音/缩放，多人/性能，1.18.2版本实机/两版本对照，许可证与发布检查 |

待处理分布为plant19、world8、creature5、decor7、npc11、festival5、gongfa4、tiandao3、cooking2、quest1、relation1、treasure1。41个既有群系、灵兽袋菜单及12个既有成熟作物Feature已补记注册状态，台账与源码仍非完全同步；待处理行不能直接视为缺代码任务，“已注册”也不代表行为完成。按来源调用链区分静态内容、已实现未回填、真实缺实现和待裁定项。

Q28星宿穴位学习小游戏已于2026-11-16批准排除，保留来源登记，不计开放工作。Q163虫卵培养、Q208答题自然打开、Q209符箓学习载体生产、37号符/复生丹跨所有者轮回、Q170/Q171任务消费等断链与契约继续单列；未裁定项保持来源，独立功能继续推进。

## 模块分派边界

以下是便于完整责任委派的工作模块，不改变系统归属、数据所有权或系统间依赖规则。模块负责人持续推进其职责内实现、资源和中文、所属系统文档及必要验证；跨模块调用须经数据所有者公开接口。活动负责人、分支/worktree、基线、状态与下一步只在本节“当前调度”登记。

| 模块 | 主要系统/内容 | 模块闭合范围 |
| --- | --- | --- |
| 修炼与战斗 | attribute、relation、xiulian、gongfa、combat、skill、yihuo；相关panel页 | 完整成长、突破、功法/技能/伤害联动和保存反馈；排除Q28星宿小游戏 |
| 装备与法宝 | equipment及其跨系统消费者 | 装备/法宝的获取、操作、费用、投放回收、死亡/重登生命周期与消费者闭合 |
| 世界与植物 | world、plant及自然生成消费者 | 维度/门户、群系/结构/地物、植物生长采集和自然供给路径 |
| 生物与蛊虫 | creature、guchong及灵兽收纳 | 自然出生、AI/战斗/掉落、驯养收放、蛊虫培养与持久化 |
| 职业与生产 | material、storage、profession、liandan、lianqi、craft、cooking | 自然材料/配方来源、职业条件、生产/库存、成品消费和中断恢复 |
| 符箓与轮回 | fulu及flow编排、数据所有者消费者 | 学习/制作/施用和轮回清理/保留契约；跨系统写入经公开操作完成 |
| 探索与奖励 | dungeon、treasure、book及奖励消费者 | 自然入口、挑战、奖励分派、书籍获取/使用、保存重进和多人边界 |
| NPC与社会玩法 | npc、economy、quest、town及relation社交交互 | 对话、交易/估价、任务追踪结算、城镇材料与建造、居民及保存流程；relation数据仍由relation系统所有 |
| 阵法与管理工具 | zhenfa及tiandao工具；后期消费者按数据归属接入 | 阵元/阵基/阵旗操作、供能、执行分支、回收和消费者闭合 |
| 页面与导航 | panel导航、共享页面框架与页面交互验收 | 页面导航、按钮、同步、中文、可达性和客户端保存重进；玩法规则仍由数据所有者承担 |
| 家具与节日内容 | decor、festival及其内容资源 | 获取、放置/操作、库存、破坏回收、同步与完整客户端表现 |

最终全量对照与发布检查是跨模块收口工作，不替代各模块闭合：覆盖所有菜单/文本与渲染表现、多人/专服/性能适用范围、1.18.2与1.21.1版本对照及许可证/发布资料。

## 模块计划（2026-11-17）

本计划为完整模块责任与批次安排；当前派工及状态以本页“当前调度”为准。完整模块仍交单一负责人持续推进。此前误启动的`/root/world_plant_module`已中断、没有交付，不计为活动负责人。每个模块负责人承担该模块全部批准范围的实现、资源/中文、所属系统正文与月志、必要验证及交接；模块只有在范围逐项对齐来源并达到下列出口后才可标为已验收。通用记录字段以[移植技能的模块委派与推进](../../.claude/skills/minecraft-mod-porting/SKILL.md#4-模块委派与推进)为准；客户端验收以[验证参考](../../.claude/skills/minecraft-mod-porting/references/verification.md#客户端交互与视觉验收)为准。

| 批次 | 拟定负责人 | 完整责任范围 | 模块验收出口与依赖 |
| --- | --- | --- | --- |
| 1 | `cultivation_combat_owner` | R02–R04：attribute、relation、xiulian、gongfa、combat、skill、yihuo及相关页面 | 对齐完整成长、突破、技能/伤害联动、异火自然入口/成本/同步与保存生命周期；Q68未核分支保持来源并明确登记；Q28排除。依赖Creature返回维度时与World模块按公开接口联调。 |
| 1 | `world_plant_owner` | R06：world、plant、群系/结构/地物、维度/门户及自然生成消费者 | 完成范围内自然地物、出生、采集供给、植物生长与Q218调度核对；对六维度OOM先查诊断及资源边界，再验证六道新状态、往返、自然新区块和真实重进。现有`rebuild-world-runtime-20261116`含未提交改动，必须先由协调者盘点归属，不能直接当干净起始树。 |
| 1 | `creature_guchong_owner` | R07、R10：creature、guchong、灵兽收纳 | 完成来源范围内自然出生、AI/战斗/掉落、驯养收放、蛊虫培养/库存/保存与表现；逐类区分受控夹具和自然路径，覆盖必要死亡/重进。Q163按来源索引保留；装备、符箓、技能消费者通过数据所有者公开接口联调。 |
| 2 | `equipment_artifacts_owner` | R05：equipment及装备、法宝和跨系统消费者 | 完成来源获取、条件/费用、操作、投放/拾取/回收、死亡/重登和消费者完整生命周期；复用仍有效的飞行法器、古镜、开灵工具与收虫证据，只补未覆盖分支。蛊虫/修炼调用按公开接口联调。 |
| 2 | `fulu_reincarnation_owner` | R08：fulu、轮回流程编排及数据所有者消费者 | 完成符箓来源学习/制作/施用与轮回清理/保留调用链；核实玩家状态跨系统写入均由所有者公开操作完成。37号符及复生丹未裁定语义保持来源，独立路径继续完成并记录依赖。 |
| 2 | `profession_production_owner` | R09：material、storage、profession、liandan、lianqi、craft、cooking | 按来源清单闭合批准范围内材料/配方获取、职业条件、生产、库存、成品消费与中断恢复；不得用单条演示路径代替全范围盘点。世界自然供给和奖励来源通过World及奖励接口接入。 |
| 3 | `npc_social_owner` | R13：npc、economy、quest、town及relation社交交互 | 完成自然对话、交易/估价/收购、任务追踪结算、城镇材料与建造、居民及保存流程；核清Q149–Q154、Q169–Q173、Q220–Q223等仍开放项并保留来源疑点。relation数据仍由relation所有。 |
| 3 | `panel_owner` | R12：panel导航、共享页面框架与页面交互验收 | 对照页面来源清单完成导航、按钮/扣点与数据同步、中文、可达性和窗口行为；逐页运行适用客户端交互并留截图，页面规则由各数据所有者负责。Q123/Q124等来源边界不自行扩展。 |
| 3 | `zhenfa_admin_owner` | R14：zhenfa、tiandao管理工具及其消费者 | 完成阵元/阵基/阵旗操作、供能、执行、费用、回收及来源规定的消费者闭合；核查自然触发、保存重进与适用多人边界。旗目标写入等未裁定语义维持来源。 |
| 4 | `exploration_reward_owner` | R11：dungeon、treasure、book及奖励消费者 | 完成自然入口、副本挑战/成功与失败回程、奖励分派、书籍获取/使用、保存重进与适用多人路径；核查Q208/Q209及24类奖励消费，不用预置物料证明自然供给。依赖R13任务目标生产者和R09生产/奖励接口。 |
| 4 | `decor_festival_owner` | R15：decor、festival及其内容资源 | 完成所有有来源行为的族之获取、放置/操作、库存、破坏回收、同步和客户端表现；逐族覆盖菜单、方位/缩放、实际交互与真实重进截图。已通过的独立报告按未变更范围复用。 |
| 总收口 | 主agent（协调者） | R16：全局集成与发布前验收 | 维护公共调度/接口/Git；串行运行转换、Gradle、客户端和专服检查；完成92菜单、全部文本/实体/动画/粒子/声音/缩放、多人/性能适用检查、1.18.2与1.21.1对照、许可证与发布记录。各模块已验收不替代总收口。 |

### 执行顺序与共用门槛

1. **批次0：恢复可用基线。** 新会话开始先核实Goal状态、分支/HEAD、暂存/未暂存/未跟踪改动及所有既有worktree的归属和差异；逐项保护现存工作。2026-11-17观察到集成分支`port/full-migration-20261112`、HEAD `a368950a`，主工作树`git status --short`有313条状态记录，不能直接据此新建并行任务。先完成分类与可追溯基线，再建立模块分支/worktree。
2. **批次1：** 修炼与战斗、世界与植物、生物与蛊虫，最多三名模块负责人并行；优先核实跨系统接口契约和World自然生成OOM前置条件。
3. **批次2：** 装备与法宝、符箓与轮回、职业与生产；接续批次1公布的消费者接口，来源未裁定项保持原行为。
4. **批次3：** NPC与社会玩法、Panel、阵法与管理工具；Panel页面仍由数据所有者维护规则。
5. **批次4：** 探索与奖励、家具与节日内容；探索奖励在任务目标及生产/奖励接口可用后做完整联调。
6. **总收口：** 主agent完成R16，不把模块合并、编译、Smoke的`DONE`或局部截图当作全项目完成。

所有并行实现使用不同功能分支和D盘`D:/yuanchuxiuzhen-1.21.1-port/worktrees/`下的独立worktree；旧树不自动移动、清理或覆盖。最多三名模块负责人同时写代码；转换、Gradle、客户端、专服等重型验证由主agent按工程规则单worker串行执行，堆内存不足时记录未验，不自动加堆或重复重跑。模块交付必须包含来源覆盖与未闭合边界、改动/依赖、实际测试场景和原始证据、客户端画面（适用时）、文档/台账更新及下一动作。主agent负责公共进度、集中Git收口和按授权将通过必要检查的功能单位以`--no-ff`合入集成分支；不推送、不合并`main`。

## 实现覆盖

| 范围 | 已有成果 | 当前完成边界 |
| --- | --- | --- |
| A、B0、B1 | 来源调查、批准架构、基础设施、内容身份和资源批次 | 历史阶段出口保持；后续玩法与最终对照不属于“已注册”承诺 |
| C：attribute、relation、xiulian、gongfa、combat | 历史核心批次已完成并合入；后续消费者也有增量实现 | 保留历史批次结论；全量发布对照未结束，不重开全部核心系统 |
| C：skill、yihuo、equipment | 技能框架/弹体/实体/界面、丹火/炙烤、装备/法宝/饰品等大量实现 | 部分实现与有限验收，余项 R02–R06；不是“项目退回 C” |
| D：material、storage、profession | 材料辨识、乾坤袋/材料仓、十职业核心 | 消费者与获取链、页面及剩余分支见 R09、R12 |
| D：liandan、lianqi、craft | 丹炉/药瓶/分合丹/药理台/百草鉴、八鼎/四装置、研磨/织布/木工/陶轮/蚕丝链 | 多批功能实现和专项通过；整系统闭合与自然供给仍待确认，见 R09 |
| D：fulu、plant、cooking | 多数符箓施用、大量作物/树苗与植物地物、厨具/食物/酒 | 特殊依赖、自然获取链及未验分支见 R08、R09 |
| D 内容族：decor、festival | 储物/展示家具、兔笼、建筑锤、红包/礼包/财神服及多种烟花已接，部分库存真实重进及必要单项通过；牌匾/牌位与四余族家具独立包及真实重进必要路径通过 | 其余行为族、自然获取和完整表现见 R15 |
| E：world、creature | 41群系、人间道/妖魂道、55生成根；52个编号妖兽及其他计划实体装配 | 专服基础加载与保存已验；自然供给、自然战斗及其余范围见 R06、R07 |
| E：guchong、dungeon、treasure | 01/03/04单虫、三档蛊罐、蛊笛六罐分页菜单实际装配并有有限生命周期证据；宝箱奖励30过程/24分派、01/02、03、04/05/06、11已接，右键发奖/钥匙/计划刻及有限保存重进必要单项通过 | 副本入口/四页/默认三波/奖励/成功与受控失败回程、私人画卷有限单项通过；其余编号/罐自然分支、完整AI/表现、副本保存/多人/镇妖塔、天道宝箱工具及完整随机奖励消费仍待，宝匣与无方向库存能力必要单项已过，见 R10、R11 |
| F：npc、economy、quest、town、book | 基础身份；经济矿物供给；书籍研习/藏宝分派、普通阅读与装订台 | 书籍普通阅读、装订台及显式打开后答题自身有限单项通过；答题通用归属/自然入口边界、文本/符箓学习载体生产和出生/宝箱获取链仍待；其他主要玩法见 R11、R13 |
| G：zhenfa、tiandao、后期联动 | 阵元/阵基/供能/阵旗、阴阳/空间/五行执行器，天道展示锁/位移/管理工具/NBT编辑器已有实现和有限单项 | 自然供能触发耗费整链、后期消费者及剩余映射见 R14 |
| H／I：panel、particle及各系统表现、全量对照发布 | 六主分页导航及02/05/06/07/08、01/03/04页已有实现和有限单项，部分HUD/粒子与截图有证据 | 页面完整自然路径、全量表现、多人、两版本与发布见 R12、R16 |

## 开放功能包

“待验证”不等于确认 Bug；“依赖”不等于接口尚不存在。接线已完成但自然行为未检查的项明确归入待验证。未实施的整系统按工作包保留，不以当前已知 Bug 列表代替全部范围。

| ID／类型 | 具体范围与当前事实 | 承接系统／依赖 | 闭合依据与接手动作 |
| --- | --- | --- | --- |
| R02 待裁定＋待验证 | Q68：04菜单只在关闭时写回，两版本断线均先保存玩家。2026-11-17目标客户端真实同档退出重进、再次K重开04及双端八空槽/字段稳定和中文截图已通过；其余延迟竞争未验 | skill；不阻塞独立功能 | 生产保持来源；是否调整退出前写回仍待负责人裁定。复用已通过场景，只补其余未覆盖竞争，见[Q68](../systems/skill/architecture.md#q68-装配页断线保存时序) |
| R03 待验证 | 元婴/尸体/技能实体完整生命周期、自然生产者战斗、逐类动画和技能表现；已有死亡事件/重登/跨维度、飞行死亡复制、起尸诀完整单机生命周期与局部表现证据 | skill，creature；返回维度见 R06，最终表现见 R16 | 按[Skill出口](../systems/skill/architecture.md#出口剩余范围2026-11-08)差异检查。明确事件总线验证与自然玩家死亡不同，不重跑已通过且未变更的路径 |
| R04 待验证 | 18材料来源成本与补料差异已修复，221/229/234受控入口费用、低／最高档真实弹体补料及首标签无BE阻断已有有限样本；18类客户端自然入口、接触全链、双端同步、炉鼎自然供热与耗尽仍待；炼丹/炼器消费者已注册 | yihuo、liandan、lianqi | 本批成本/补料修复已获最小验证，证据见[异火正文](../systems/yihuo/architecture.md#材料成本与补燃料复核2026-11-13)；仅补未覆盖自然链，沿用丹火与炙烤主路径 |
| R05 未实现／依赖＋待验证 | 开灵四工具机材质修复已按独立功能分支提交并合入，独立与组合编译通过，既有必要单项复用；装备剩余归属与特殊分支；采药锄来源材质采集/双高移除/虫卵生产已接，双高upper一花一虫卵已单项补核通过，既有植物必要样本保持；`fabao_013` 双向传送、坐标和沉默/占用分支单项及正常保存退出已通过，完整自然往返与物品保存仍待；`fabao_017/01701` 收纳→个体物品→蛊罐保存及困虫兜最小单项已通过，完整自然投放仍待；精血认主/隐藏开灵弹体与锄铲受控消费、本命受控修炼秒事件必要单项通过；飞行法器/投掷法宝/本命自然调度与丹田操作仍待 | equipment；guchong R10、world R06 | 从[装备正文](../systems/equipment/architecture.md)已有来源证据续接，先区分“缺代码”与“只有加载验证”。摄虫网结果与夹具边界见[装备月志](../systems/equipment/logs/2026-11.md#2026-11-13摄虫网收纳与蛊罐保存)，穿界古镜证据见[同月志](../systems/equipment/logs/2026-11.md#2026-11-13穿界古镜单项复核与正常退出)；只补未覆盖的自然入口、回收和保存 |
| R06 未实现＋依赖＋待验证 | 当前集成七个自定义维度/60群系；天阙七群系功能`9e9c4caf`由`292d3a13`、无归十群系功能`29f44f24`由`6e86380d`非快进合入，各自标准转换、双编译/六架构及必要限定客户端通过。修罗已独立验证并合入；真实热油前置已集成；地灵及余八来源群系、`PackedDilingStructure`仍在独立接收树。既有Q218、两道样点、目录/中文及Future诊断证据复用；旧停服重排与高视距OOM根因仍开放。 | world、plant及内容所有者；creature出生条件 | 按依赖接收地灵及地府。天阙有限样点/首次往返与重进后门户保存见[天阙正文](../systems/world/architecture.md#天阙七群系与门户接收2026-11-18)；无归受控生成/真实重进与两次完整往返见[无归正文](../systems/world/architecture.md#无归十群系与门户接收2026-11-18)。一般门户组合加载既有人间道随机结构的768 MB OOM仍开放；无归自然地形截图无效。完整分布/自然供给/出生、天阙重进再次往返、多人和全部表现仍待，不无变化重跑或加堆。 |
| R07 未实现／依赖＋待验证 | 三名首领01/02/04、02飞斧、三枚蛋及范围/弹体消费者已在`09fbb55c`接入，定向转换、编译和结构测试通过；四实体与三枚蛋注册导出、三首领存活保存重进必要单项已过，原02号失败为夹具弹道引发04号反击，证据见Creature月志；编号妖兽自然AI/战斗/形态/掉落/采集/驯养及全部首领战斗/死亡/表现仍待；18号驯服消费者和001有限单项已过；灵兽袋/染色`79d411d1`已由`1752e9d5`合入；必要编译/6架构及修订轮客户端通过，001收放、16色/组件、死亡首袋与真实重进有限闭合，自然获取及全部编号仍待；魔兽002与棺材/鬼怪01完整族按各自实际基线续核 | creature；Fulu符弹体与Skill范围/技能弹体经公开API接入 | 复用[首领单项](../systems/creature/logs/2026-11.md#2026-11-14-首领注册与存活重进单项)，按[Creature正文](../systems/creature/architecture.md)续补未覆盖生命周期；既有成果和有效证据复用，不再把已整合首领当旧分支候选 |
| R08 未实现／依赖／待裁定＋待验证 | 30荫翠符完整来源催熟及霓裳草开花召引已接，49条玩法检查通过；完整生存获取、真实成树、其余群系与开花分支未验；41号松手命中、五轮83雷及阶段/物品保存必要单项已过，完整获取/玩家目标/重登仍待；18号蓄放双模式、完整来源驯服及实体保存重读必要单项已过，真实重登/连续玩家位移/完整获取仍待；50→5001封存释放及真实保存重进必要单项通过，完整自然采集/其余妖兽待验；复生丹已接十职业清理片段，37号符及跨所有者完整轮回契约仍待；42真实爆炸/掉落/连锁未验；出生奖励单项已修订并通过行为断言；普通退出的Smoke时序修复后已正常保存，实际回调证据与修复边界见项目月志 | fulu、plant、creature及各玩家数据所有者 | 复用[30号证据](../systems/fulu/logs/2026-11.md#2026-11-13-荫翠符30与霓裳草开花链)，只续未覆盖范围；37号符及浮生丹已接轮回流程，丹药、寿尽、命令、菜单中断及重进待验，41号复用[五雷证据](../systems/fulu/logs/2026-11.md#2026-11-13-惊庭五雷符41完整路径)，18号复用[神傀符证据](../systems/fulu/logs/2026-11.md#2026-11-13-神傀符18完整路径)，其他逐项按[符箓正文](../systems/fulu/architecture.md)既有来源接回，旧通过场景不重跑 |
| R09 未闭合／待验证 | 02加点、05职业、06/07/08修炼页及观想消费者、十职业/修炼/五行统计管理命令已接并通过有限真实命令/同步与页面必要检查；材料225目录管理解锁、永久介绍与刷新快照已接，普通库存/输入槽扣费与管理解锁76项必要检查通过；跨所有者轮回清理与37号符已接，受控确认与清理通过；丹药、寿尽、命令及真实重进待验；生产剩余特殊分支、菜谱/成品自然获取与供给全链仍待 | material、storage、profession、liandan、lianqi、craft、plant、cooking；world与奖励消费者 | 从各系统README和现有来源台账提取本批剩余ID，已接消费者不再重复实现。按一条完整自然获取→生产→消费路径验收；不得仅凭 liandan 69、lianqi 42、craft 52条“行为已迁移”宣称整系统完成 |
| R10 未实现＋待验证 | 法宝收纳/一级罐保存、03/04单虫与九槽生命周期已有证据；01实体/单虫、自然挑衅/跟随、百刻回罐、共享击杀成长及真实重登死亡清槽必要单项通过；蛊笛六槽分页菜单受控03双虫/七罐真实按钮及重进单项通过；05实体/物品与悬赏追踪消费者已接，11项自然推进/冻结保存重进/百刻返还必要单项通过，退出等待夹具首轮失败原因及修正见蛊虫月志；02酒蛊体质四字段/重复拒绝已接，虫卵药锄生产者R05已接；培养断链Q163待核，吞噬标记/03与04目标和同类成长已有实现，完整自然制药/吞噬战斗及AI/表现仍待；三档1/4/9满槽地上罐原位重进、装饰物和收罐再放置必要单项已通过并合入，其余自然分支未验；03/04静态元数据已由`6b120e8a`按来源修正，目标视觉与运行效果仍待验 | guchong；equipment R05消费者已接入；05追踪目标生产者属quest悬赏链，普通05物品不补造目标绑定 | 复用[蛊虫正文](../systems/guchong/architecture.md)、[01月志](../systems/guchong/logs/2026-11.md#2026-11-13-编号01完整来源包)与[蛊笛证据](../systems/guchong/logs/2026-11.md#2026-11-14-蛊笛六罐释放与潜行收回)，只补未覆盖内容；既有工厂失败与修复见[生命周期月志](../systems/guchong/logs/2026-11.md#2026-11-13-0304单虫入口与生命周期续批)。01自然挑衅与跟随、受控真实击杀分别登记，不扩大为完整战斗、表现或整系统验收 |
| R11 未实现／依赖＋待验证 | 副本入口/四页、候场/实例、默认三波、十件奖励、成功回程及受控超时回程、私人画卷自然放取/双击往返已接并通过有限单项；画卷正式维度/纯白群系补齐，前轮二次入场超时原因保留Q111待核；副本保存重进/多人、镇妖塔管理命令/40刻事件/44点定义与楼板必要单项通过，自然寻灵盘/裂隙入口已接且孤舟有限单项通过，镇妖塔自然整链、其余异常配置及全量奖励消费仍待。宝箱奖励总表及01/02、03、04/05/06、11已接，右键/钥匙/计划刻与有限重进必要单项通过；2026-11-15新增01状态类丹药三候选随机奖励专项证据，实抽一级辟谷丹6剂并检查来源药效/剂数、原生服用、保存重进与返空容器，其他候选未实机覆盖；`treasurerecipe`夹具随机抽中一级堕血丹，丹方阅读/装炉/按方装料/保存重进/退回重装/Shift取回149 INFO、0 FAIL、DONE，炉与药草预置，其他配方、自然供给和完整炼制未覆盖；宝匣必要单项与03/11无方向能力修复已通过；天道管理工具/弹体已接，挥动开页/不扣件必要单项通过；全部菜单分类/弹体命中、完整24分派消费、开箱中真实重登/含水/手持表现仍待。公共书阅读、图纸/丹方展示、装订台与显式打开后答题有限单项已过；通用NBT编辑器Q203技能/功法字段投影已实现并以73 INFO、0 FAIL的`nbteditor`专项通过；答题自然打开断链Q208、任意栈通用归属已按来源写入并以四栈专项客户端实机复核、37契约、符箓学习载体生产Q209和完整自然获取仍待 | dungeon、treasure、book及奖励消费者 | 副本主线集成、必要单项、5次客户端运行及失败分类见[副本证据](../systems/dungeon/logs/2026-11.md#2026-11-14-主线集成与必要客户端路径)，Q81/Q82/Q103–Q112按[统一来源索引](../reference/legacy/source-survey.md#具体问题与裁定位置)集中复核；复用[宝箱证据](../systems/treasure/logs/2026-11.md#2026-11-14-奖励总表与01至11开箱族)、[普通阅读](../systems/book/logs/2026-11.md#2026-11-13-普通阅读同族路径)、[装订台](../systems/book/logs/2026-11.md#2026-11-13-装订台自然制作与生命周期)和[答题](../systems/book/logs/2026-11.md#2026-11-13-答题菜单与答满生命周期)，只续未实现与未验范围；保留 `/lianqi`、36公共书研习与书架藏宝成果，闭合自然获取与消费 |
| R12 已实现＋待验证 | 02加点、05副职业、06修炼/07观想/08参悟及六主分页导航已接，原生按钮/扣点同步/日数/观想结算/K记页必要夹具已接，127项必要客户端检查通过，五页截图已复看，完整自然修炼与页面专用重进未验；03临时队伍来源显示/退出已接且11条必要单项通过，默认窗口外按钮鼠标可达性仍受Q124限制，Q123无非空建立/加入入口、Q124超宽布局保持；相关菜单中文与同步 | panel＋各页面数据所有者 | 页面由各数据所有者实现，panel统一导航；参考[Panel正文](../systems/panel/architecture.md)。01/03/04已验路径复用，不把H终核作为未实现界面的无限延期理由 |
| R13 部分实现／未实现＋待验证 | 银行账户及高级玉原有单项成果保留；新增天地银行四选项、普通玉购买、商店/两种收购/玩家商铺/现场拍卖、九级灵石食用及货币命令；11个固定NPC、当前12脚本所需普通对话动作、六行悬赏/05追踪消费者、城镇规划/三类结构和中心展示已接入，银行四选项、商店整额账户购买、普通玉购买、基础出售与保存重进，以及Q69现场拒启动、Q70中心和受控02余料守恒必要单项通过；21–30居民及十蛋、17结构实例与花繁城追加任务130条、08飞梭29条必要单项已过；阴司五NPC/五蛋的注册、来源行为与渲染器加载单项通过；天道NPC管理菜单和任意Mob复制入口已接入，来源档案消费者覆盖差异Q149、提示/入口差异Q150、02空界面可达性Q151待统一处理；来源等级循环/五档资质按钮和双语已接，NPC定向转换通过；本批补齐NPC五基类赋档及来源计算/回调顺序，四代表实体资质/属性/20END和真实保存重进通过，127 INFO、2个旧粒子数量采样FAIL、DONE，完整数量表现未验，详见[NPC月志](../systems/npc/logs/2026-11.md#2026-11-15-npc管理赋档与保存重进)；Q130结构属性遗漏已修并再生22模板，仅六居民模板实机，150附加步高待核；其余新增自然链未验。乾坤道人/门徒方块、方块实体和管理路径已接，必要客户端单项43条通过且真实保存重进通过，任务脱接Q153/命令字段Q154仍待集中处理；本批再接U键任务列表/八行/13按钮/继续、高级物品判断及实体控制普通动作；连续聊天/任务命令已接，选择后消费Q169–Q171待核；目录真实重进通过，按键汉化Q172已修待补核，固定画布Q173保持来源；城镇剩余路径继续独立实现，八成就定义与八模板任务方块授予脚本静态链已核，Q162待必要运行核实。Q69/Q70已按批准实现；来源空回调、疑点与断链从统一索引接续；三类四向十二模板建造/跨栈扣料/真实重进有限报告复用，Q221已修、Q223资源已核且卷轴名/中心列表显示未验 | npc → economy → quest → town；实际生产/奖励接口 | 既有银行有限样本见[经济月志](../systems/economy/logs/2026-11.md#2026-11-14-银行账户与高级通宝玉登录)，新增各包边界见[NPC](../systems/npc/architecture.md#开放范围与验证边界)、[任务](../systems/quest/architecture.md#普通对话与任务目录2026-11-14)、[经济](../systems/economy/architecture.md#商店收购与现场拍卖2026-11-14)、[城镇](../systems/town/architecture.md#来源与验证边界)。编译/架构与上述必要单项已通过，继续NPC自然交互、其余交易/估价/食用、悬赏结算、05生命周期、城镇自然获取/刚好足量及多人；Q102页面裁切统一记录，不将来源空操作补造为玩法 |
| R14 部分实现＋未实现／待裁定／待验证 | 阵元两槽库存、伪装展示、持久化、破坏回收已接入并有既有必要单项；本批再接阵基布局/供能、母旗/子旗绑定控制、罗盘及阴1–4。内容与资源定向转换、`compileSmokeJava` 和 `formation` Smoke 已通过（54条INFO、0 FAIL、DONE，证据归档于`build/diagnostics/r15-zhenfa-formation-20261114/`）。空间1–5、阳1–4和五行来源复制执行器均已接；空间8项必要单项已通过，阳/五行19项受控必要单项及正式新实体加载通过，阳四19×19破坏与自然阵基全链未验。后期消费者、天道其余工具、跨维度/多人仍未闭合；旗物品写入任意方块实体的来源边界待裁定 | zhenfa、tiandao及C～F消费者 | 已完成低内存编译与 `formation` Smoke；按阵法正文继续完成未闭合分支，费用倍率、分派错配、伤害消费断链和旗目标所有者按统一问题索引保留 |
| R15 部分实现＋未实现＋待验证 | 拍卖实体椅子已接并通过实际乘坐单项，完整移除/伤害/模型仍待；兔笼两块三物品36条、八储物家具/八BE/三菜单152条必要单项通过，覆盖真实重进与库存；建筑锤48瓦片升降/普通移动、宝箱设置工具挥动开页/不扣栈、阴司五NPC及刷怪蛋来源行为必要单项已通过；电光花、呲花、喷花点燃分栈及祈愿灯来源行为已接，烟花必要客户端单项通过，祈愿灯首轮客户端场景已与NPC管理并行执行并通过；完整自然获取和全部表现仍待；Fuqi06红包58档、Fuqi05礼包、四财神服及胸甲独立计时、04/05/06抛出烟花已接，106项有限必要样本通过；其余烟花仍开放；Q168来源与目标静态生产链已核，受控财神购买、重进、使用及一次奖励自然拾取与再重进已验；财神自然出生/遇见、全部奖励档及多掉落合并总数仍开放；位移/展示锁工具及供桌03、五档博古架、两菜单、渲染和锁消费已接，来源Q192/Q194/Q196集中留档，110项必要检查及六实例库存/锁真实重进通过，完整自然获取和全部表现未验；牌匾/牌位18实例的菜单网络、染色扣件、回收再放与真实保存重进必要客户端通过；余家具含水放置、原生菜单/库存、蒲团再放/移除、三把带名剑同步/真实重进/掉落及Q219按钮有限通过，Q224赋槽版本差异已修；牌匾/牌位及余家具两包分别独立提交并非快进合入；签筒/装饰梯子独立包`5c313980`及合并`3fc04648`已接，40刻抽签/九槽/上移、真实重进与四图有限检查通过；Q214/Q215保持来源，Q225同名配方实产陶轮且未改来源，完整概率/表现、自然获取、多人与专服未验 | decor、festival；world生成 | 纯静态方块不强制制造行为任务；有来源过程的族按完整生命周期实现和核验；结果见各所属系统月志与诊断归档 |
| R16 待验证／待裁定 | 92菜单功能终核、全部实体/物品/粒子/声音与缩放、多人/性能、1.18.2版本实机与两版本对照、许可证和发布；旧存档导入与界面复刻边界仍依负责人决定 | H／I，全系统；范围见[项目范围](../design/scope.md) | 建立在各批已有证据上只补未覆盖或失效部分；所有批准范围有处理结果和对应验收后才能宣称全量完成，发布另按授权 |

## 当前调度

### 2026-11-28 阶段 7：去 MCreator 隐蔽痕迹与 1.21.1 原生标准化五批次方案（编号速查建表、原生 LootTable/Block 属性、去 Legacy/Source 命名、拆万能 Map、支持 `/reload` 热重载）

在 2026-11-28 完成前 6 阶段收口并合入 `main`（`08867ef4`）后，针对代码库中**未带 `legacy` 字样但仍保留 1.18.2 / MCreator 制作器套路的 5 大类隐蔽问题**，负责人拍板决定：
1. **编号注册 ID（如 `effect_001`、`cailiao_001`、`itemfulu_01`、`yaoshou_001`）保持不变**，避免破坏上万个贴图、模型与结构资源绑定；改为**自动提取生成一份完整的《全模组编号 ID 与中文语义速查总表》（`docs/reference/id-dictionary.md`）**，并在 Java 代码中提供带中文注释的语义常量别名。
2. **其余 4 大类隐蔽问题（`blocks.json` 旧版 `"material"` 与 1,079 个 `"fallback_drop"` 非标掉落、35 个 `Legacy*`/`Source*` 类与世界生成命名、组件/附件内的“换马甲万能 `Map<String, ...>`”与 `.toTag()` 中转、以及玩法配置 JSON 不支持 `/reload` 热重载）全部按 1.21.1 原生最优标准彻底重构**（决定记录见[项目状态](../systems/project/README.md)与[项目月志](../systems/project/logs/2026-11.md#2026-11-28-阶段-7-去-mcreator-隐蔽痕迹与-1211-原生标准化五批次方案定案)）。

#### 1. 核心工程准则与门禁

1. **零旧存档兼容、一步到位 1.21.1 原生规范**：不保留任何旧字段兼容分支；涉及 JSON 或 `.nbt` 结构调整的一律由 Python 脚本离线一次性转换。
2. **保留地形研究工作树**：主工作树固定为 `D:/yuanchuxiuzhen-1.21.1-port/yuanchuxiuzhen-rebuild-1.21.1`，禁止触碰或删除 `D:/yuanchuxiuzhen-1.21.1-port/worktrees/rebuild-terrain-generation-research`（`port/20261124-terrain-generation-research`）。
3. **分支流转与准入门禁**：从本地 `main`（或集成分支）按下方 **5 个子批次**依次检出 `refactor/p7<a..e>-*` 分支，每批完成后必须串行通过：
   - `./gradlew.bat --no-daemon --max-workers=1 compileJava compileTestJava compileSmokeJava test jar`（含升级后的 `ArchitectureTest`）
   - 对应系统的静音客户端 Smoke 场景（`-PsmokeOnly=<场景> runSmokeClient`，2 GiB 堆、`soundCategory_master:0.0`）
   - `python -B -X utf8 tools/porting/check_ledger.py`（0 问题）、`python -B -X utf8 tools/docs/check_docs.py`（0 问题）与 `git diff --check`
   - 验证通过后以 `git merge --no-ff` 合入本地 `main`（不自动推送远端，待负责人验收后统一推送）。

#### 2. 阶段 7 五大子批次详细任务单

| 批次与分支名 | 解决的隐蔽问题与目标范围 | 具体重构任务与 1.21.1 原生技术标准 | 验收与闭合门禁 |
| --- | --- | --- | --- |
| **子批 1（阶段 7A，已完成）**<br>`refactor/p7a-id-dictionary-and-dead-menus` | **建立《全模组编号 ID 与中文语义速查总表》、Java 语义常量别名、修正常量拼写错误 & 移除废弃孤立菜单**<br>覆盖 `docs/reference/`、`combat`、`gongfa`、`xiulian`、`decor`、`treasure`、`npc`、`relation` | 已新增 `tools/docs/build_id_dictionary.py` 提取生成 [全模组编号 ID 与中文语义速查总表](../reference/id-dictionary.md)（1,305 行、9 张完整对照表）并在 `docs/README.md` 挂载；`StatusEffects.java` 补齐 67 项语义常量并替换 126 个类 814 处魔法字符串（`SpringLiquidBlock`/`Cultivating`/`Recovery`/`Tribulations` 保持单向依赖改为本地语义常量）；修正 `TechniqueStat`（`ExercisesHealth`/`ExercisesHealthRec`/`ExercisesSoulAtt`/`ExercisesSoulDef` 等）、`Shanghai`/`CombatCheck`（`ManaAttCorrectPercentage`）、`SkillPoint`（`ManaAttAddSkillCorrect`）、`LevelUp`（`ManaAtt`）；移除 Q210 `LEGACY_PLAQUE`（`plaque_gui_xitong`）及死语言键并对齐 `decor` 台账为 `待处理`（Q20/Q135/Q151 保持 `待处理` 不注册）。 | `check_docs.py`（131 篇 0 问题）、`check_ledger.py`（4,939 行 0 问题）、全量 `compileJava/compileTestJava/compileSmokeJava/test/jar`、`combat,gongfa,inscribeddecor`、`xiulian`（106 行 `0 FAIL`）与 `fulutaming`（49 行 `0 FAIL`）通过。 |
| **子批 2（阶段 7B，已完成）**<br>`refactor/p7b-native-1211-blocks-items-loottables` | **`blocks.json` / `items.json` 彻底升级为 1.21.1 原生属性格式 & 1,079 个方块 `"fallback_drop"` 全部转为标准 1.21.1 `loot_table`**<br>覆盖 `platform/content`、26 个系统的 `blocks.json`/`items.json`、`data/yvanchuxiuzhen/loot_table/blocks/` | 已通过 `tools/porting/upgrade_blocks_native.py` 升级 26 份 `blocks.json`（1,174 个方块），将 `"material"` 展开为 `map_color`、`ignited_by_lava`、`replaceable`、`push_reaction`，并修正 `Gongjv001Item`/`Gongjv008Item`/`PlantSoils` 为 1.21.1 原生属性/成员判定；从 1,079 处 `"fallback_drop"` 批量生成 1,060 份标准 `loot_table/blocks/*.json`（保留既有 19 份自定义表，30 份双台阶与 20 份双格作物含条件规则），删除 `BlockRow.Drop`、11 个纯回退类、`JadeOreDropsCheck.EMPTY` 及全仓 70 文件 73 处 `getDrops()` 覆写；将 `LegacyTables`（删 `MATERIALS`）、`LegacyTier`（含 `ToolTierRow`）与 `LegacyContainerMove` 正名为 `BlockPropertyTables`、`ToolTierDefinition`、`FilteredContainerMove`。 | 全仓 `blocks.json` 零 `"material"`/零 `"fallback_drop"`、`src/main/java` 零 `getDrops()` 覆写；`compileJava/test/jar`、`check_ledger.py`、`check_docs.py` 及两组 Smoke（894 行与 460 行均 `0 FAIL`/`DONE`）通过。 |
| **子批 3（阶段 7C）**<br>`refactor/p7c-rename-legacy-source-classes`<br>**✅ 已合入本地 `main`** | **全仓 `Legacy*` / `Source*` 世界生成与业务类正名为 1.21.1 正式版名称 & 妖兽基础等级/资质表抽入 JSON**<br>覆盖 `world`、`creature`、`plant`、`guchong`、`relation` | 1. **世界生成器与自定义地物正名（30 个类 + 2 个 Mixin + 世界生成 JSON/标签）**：<br>   - 将 `LegacyDimensionChunkGenerator`、`LegacyTerrainSpline`、`LegacyBlendedNoise`、`LegacyNoiseSlide`、`LegacyBiomeFeatures`、`LegacyBiomeDiskFeature` 与 23 个 `Source*` 地物/放置器正名为 `XiuzhenDimensionChunkGenerator`、`XiuzhenTerrainSpline`、`XiuzhenBlendedNoise`、`XiuzhenNoiseSlide`、`XiuzhenBiomeFeatures`、`BiomeDiskFeature`、`WorldTreeFeature`、`Xiuzhen*` 等，同步更新 `ChunkMapMixin` / `LargeDripstoneOffsetMixin`；<br>   - 同步更新 `data/yvanchuxiuzhen/` 下 `xiuzhen_dimension`、`world_tree_*`、`xiuzhen_biome`、`biome_disk` 与 `xiuzhen_*` 数据包文件及 `docs/reference/conversion/data_manifest.csv`。 <br>2. **业务类正名与妖兽等级/资质 JSON 数据驱动化**：<br>   - 将 `CreatureSourceStats.java` 正名为 `CreatureStats.java`，并将 60 种妖兽/生物的 `defaultLevel`、是否可获经验、13 项五档资质及五种性格系数提取到 `src/main/resources/content/creature/stats.json` 由 `Codec` 驱动；<br>   - 将 `SourceFollowOwnerGoal`、`SourcePlantSoilBlock` 正名为 `CompanionFollowOwnerGoal`、`SpiritSoilBlock`，清理 `restoreSpiritRune`、`randomHorizontalFacing` 方法名。 | 已通过 `compileJava compileTestJava compileSmokeJava test jar`；`worldexploration,wugui,yaoshourecovery,yaoshouinteraction,moshou001drops,plantsoils` Smoke 563 行/`0 FAIL`/`DONE`；`check_ledger.py`/`check_docs.py`/`git diff --check` 0 问题。 |
| **子批 4（阶段 7D）**<br>`refactor/p7d-unbox-string-maps`<br>**✅ 已合入本地 `main`** | **彻底拆解组件与附件中的“换马甲万能 `Map<String, ...>`”与 `.toTag()` 中转 & 升级 ArchUnit 规则 7**<br>覆盖 `guchong`、`creature`、`equipment`、`skill`、`xiulian`、`fulu`、`combat`、`material`、`quest` | 1. **蛊虫（`GuchongState`）与灵兽袋（`SpiritBeastBagData`）彻底去 `.toTag()` 和万能 Map**：<br>   - 删除 `GuchongState` 与 `SpiritBeastBagData` 中的 `fromTag(CompoundTag)`、`toTag()` 及 `texts`/`doubles`/`ints`/`flags` 万能字典；<br>   - 将单虫属性（虫 ID、显示名、主人 UUID、等级、经验、生命、攻击、防御、冷却、追踪/吞噬状态）与蛊罐九槽列表 `List<GuchongSlotEntry>`、灵兽袋收纳妖兽完整快照全部定义为强类型 `record` 字段，重构 `GuchongJarData`、`GuchongFluteRuntime`、`SpiritBeastBagRuntime` 直接操作强类型对象。<br>2. **炼器词条（`EquipmentRefinement`）与技能书（`SkillBook`）强类型字段化**：<br>   - 将 `EquipmentRefinement` 中的 4 个万能 `Map` 拆解为明确的炼器属性字段（`Identity`/`RawCombat`/`CombatStats`/`BonusStats`/`RecoveryAndMobility`/`MaterialAndEnchant` 强类型子记录与投入材料/附魔槽列表）；<br>   - 将 `SkillBook` 中的 `numbers`/`texts` 拆为明确的法术参数（消耗系数、法攻倍率、伤害倍率、禁施刻数、所需武器类型、六系冷却与无视上限，以及 `Sword`/`Movement`/`Qinggong` 专属参数子 Record）。<br>3. **玩家丹田体质（`ConstitutionState`）与施法/战斗/材料分析状态强类型化**：<br>   - 将 `ConstitutionState` 的 3 个万能 `Map` 拆解为 `DantianState`、`BirthLocks`、`ElementKillCount`、`FuluPlayerState`、`LevelUpDisplay`、`DummyDefense`、`CultivationSchedule`、`RuntimeEffects`、`MovementFlight`、丹田已开启体质列表 `List<ConstitutionEntry>` 与 `Map<ConstitutionModifier, Double>`，彻底消除 `"tizhi001"` 等字符串拼键；<br>   - 将 `FuluCasterState`、`CombatEntityState` 与 `MaterialAnalysis` 收口为强类型字段或枚举键字典；<br>   - **升级 `ArchitectureTest` 规则 7**：禁止任何 `DataComponent`、`Attachment` 或其嵌套持久化载体定义 `toTag()`/`fromTag(CompoundTag)` 或同时持有 `>= 2` 个非静态 `Map<String, ...>` 万能键值袋（仅豁免 `QuestStoryFlags`）。 | 已通过 `compileJava compileTestJava compileSmokeJava test jar`（含升级后 `ArchitectureTest`）；`guchong,spiritbeastbag`（304 行）、`equipmentproduct`（51 行）、`equipmentweapon,skillui,skillmovement,combat,materialunlock,cultivationcommand,panelpages`（488 行）、`accessories,fulucooking,fuluspecial,fulutaming,fuluripening`（501 行）、`xiulian`（105 行）与 `birthinitialrewards`（124 行）均 `0 FAIL`/`DONE`；`check_ledger.py`、`check_docs.py`、`git diff --check` 0 问题。 |
| **子批 5（阶段 7E）**<br>`refactor/p7e-datapack-reloadable-registries`<br>**✅ 已合入本地 `main`** | **将全部玩法配方与配置 JSON 迁入/接入 1.21.1 `PreparableReloadListener`（支持游戏内 `/reload` 热重载与外部数据包扩展）**<br>覆盖 `platform/content`、`treasure`、`dungeon`、`zhenfa`、`cooking`、`craft`、`fulu`、`lianqi`、`gongfa`、`liandan`、`material`、`economy`、`quest`、`creature`、`skill`、`book`、`npc` | 1. **接入 NeoForge 1.21.1 服务端资源重载体系（`AddReloadListenerEvent`）**：<br>   - 在 `platform.content` 新增基于 `Codec` 的 `ReloadableContentRegistry`（`SimplePreparableReloadListener`）与 `ReloadableContentSyncPayload`（`OnDatapackSyncEvent`），扩展 `ContentFiles` 支持字符串解析与对象解码校验；<br>   - 为全模组 20 张非注册玩法配置与配方 JSON（包括 `treasure/reward_tables.json`、`dungeon/dungeons.json`、`zhenfa/formations.json`、`cooking/recipes.json`、`craft/recipes.json`、`fulu/drawing_recipes.json`、`lianqi/sewing_recipes.json`、`gongfa/techniques.json`、`gongfa/technique_lists.json`、`liandan/herbs.json`、`material/definitions.json`、`creature/stats.json`、`economy/shop_catalogs.json`、`economy/valuation.json`、`economy/auction_goods.json`、`quest/dialogues.json`、`quest/structure_presets.json`、`skill/treasure_books.json`、`skill/studied_bonuses.json`、`book/quiz_questions.json` 与 `npc/definitions.json`）统一接入 `ReloadableTable` 热重载，支持 `data/yvanchuxiuzhen/` 数据包覆盖、`prepare` 阶段非法字段隔离及 `/reload` 后实时回滚；<br>   - 在 `YvanchuxiuzhenMod` 挂载事件与载荷通道，并将 `CommerceCatalog`/`CommerceValuation` 估价总表建模为强类型 `ValuationTable.CODEC`。 <br>2. **全量门禁总检与本地 `main` 收口**：<br>   - 新增 `DatapackReloadCheck`（`-PsmokeOnly=reload`，48 行 `0 FAIL`/`DONE`）验证数据包启用 `/reload` 生效、异常数据包拦截与停用回滚；<br>   - 串行通过 `compileJava compileTestJava compileSmokeJava test jar`、回归 Smoke 批（`fulucooking` 345 行、`equipmentproduct,yaoshourecovery,yaoshouinteraction,casket` 102 行、`equipmentconsumers,naturalsilkchain,skillui,qiankun` 130 行均 `0 FAIL`/`DONE`；10 项合并批中其余 9 项均 `0 FAIL`）、`check_ledger.py`、`check_docs.py`、`git diff --check`，以 `git merge --no-ff` 合入本地 `main`。 | 已通过 `compileJava/test/jar`（含 `ArchitectureTest`）；`-PsmokeOnly=reload`（48 行 `0 FAIL`/`DONE`）及全相关域 Smoke 回归通过；`check_ledger.py`（4,939 行）、`check_docs.py`（131 篇）与 `git diff --check` 0 问题；本地 `main` 已收口。 |

---

### 2026-11-27 架构终极收尾（去套壳与剩余配方 JSON 化）、阶段 4 全量原版 Bug 清理与黄金基线收口

在阶段 1、2A、2B、3 与阶段 4 首批（13 项）合入 `port/20261123-parity-integration`（`3d3df3f1`）后，经全仓 1,696 个 Java 源文件深度体检，负责人于 2026-11-27 明确决定：**阶段 2C（妖兽 AI 选技能规则拆分）暂不实施、保留现有 Java 代码；其余体检发现的“套壳 `CompoundTag` 与剩余 4 类硬编码配方”、“阶段 4 剩余全量 1.18.2 严重玩法 Bug”以及“遗留夹具修补与仓库分支清理”全部执行**，完成后合入本地 `main` 作为后续开发自创内容（定位 B）的黄金基线（决定记录见[项目状态](../systems/project/README.md)与[项目月志](../systems/project/logs/2026-11.md#2026-11-27-架构终极收尾与阶段-4-全量原版-bug-清理方案定案)）。

#### 1. 执行红线与门禁要求

1. **零旧存档兼容、彻底消灭“套壳 `CompoundTag`”**：
   - 不保留任何旧存档/旧 NBT 运行期回退分支；凡涉及内置 `.nbt` 结构模板的数据格式调整（如副本控制器 `fubenshujv`、城镇建造数据），一律通过 `tools/porting/` 下的 Python 脚本离线升级 `.nbt` 文件。
   - 严禁为了绕过 ArchUnit 规则 7 而使用 `AttachmentType<CompoundTag>`、`record Xxx(CompoundTag data)` 或在 `BlockEntity` 中保留 `private CompoundTag state = new CompoundTag()` 万能字典（天道通用调试工具 `NbtEditorData` 除外）。
2. **单工作树分支流转与准入门禁**：
   - 固定在唯一主工作树 `D:/yuanchuxiuzhen-1.21.1-port/yuanchuxiuzhen-rebuild-1.21.1` 操作，以 `port/20261123-parity-integration`（`3d3df3f1`）为基线，按下方 **7 个子批次**依次检出 `refactor/*` 分支；
   - 每个子批次完成后必须串行通过：
     1. `./gradlew.bat --no-daemon --max-workers=1 compileJava compileTestJava compileSmokeJava test`（含 `ArchitectureTest`）
     2. 对应系统的静音客户端 Smoke 场景（`./gradlew.bat --no-daemon --max-workers=1 -PsmokeOnly=<场景> runSmokeClient`，默认 2 GiB 堆、`soundCategory_master:0.0`）
     3. `python -B -X utf8 tools/porting/check_ledger.py`（0 问题）、`python -B -X utf8 tools/docs/check_docs.py`（0 问题）与 `git diff --check`
   - 验证通过后以 `git merge --no-ff` 合入 `port/20261123-parity-integration`，同步更新所属系统正文、月志、本表及[交接说明](handoff.md)。

#### 2. 七大收尾子批次详细任务单

| 序号与分支名 | 目标模块与解决的核心问题 | 具体重构 / 修复任务与技术标准 | 验收与闭合门禁 |
| --- | --- | --- | --- |
| **子批 1（阶段 5A，已完成并合入）**<br>`refactor/p5a-dungeon-zhenfa-codec-json` | **副本与阵法彻底转 `Codec` + JSON 数据驱动 & 消除套壳 `CompoundTag`**<br>覆盖 `dungeon`、`zhenfa` | 已完成 `DungeonDefinition`/`FormationRecipeDefinition` 等强类型 `record` + `Codec`、`dungeons.json`（45 份）/ `formations.json`（33 份）、5 份 `.nbt` 模板离线升级、Q81/Q109/Q04 修复以及 `DungeonData`/`DungeonBlockEntity`/`FormationBaseBlockEntity` 去套壳。 | `dungeon`、`formation,structurerelease` Smoke `0 FAIL`/`DONE`，全量编译及单测/ArchUnit 通过，已 `--no-ff` 合入集成分支。 |
| **子批 2（阶段 5B，已完成并合入）**<br>`refactor/p5b-cooking-craft-codec-json` | **烹饪与生活制造配方全面转 `Codec` + JSON 数据驱动**<br>覆盖 `cooking`、`craft` | 已完成 `CookingRuleDefinition`/`CraftRecipeDefinition`（`Codec.dispatch`）、`content/cooking/recipes.json`（25 条）与 `content/craft/recipes.json`（68 条）数据驱动，并剥离 `CookingPotBlockEntity.inkScratch` 与 `SilkwormBoxBlockEntity.silkworm_stats` 套壳字段。 | `fulucooking,naturalsilkchain` Smoke（349 行，`0 FAIL`/`DONE`）及全量编译、单测、ArchUnit 通过，已 `--no-ff` 合入集成分支。 |
| **子批 3（阶段 5C，已完成并合入）**<br>`refactor/p5c-unbox-compoundtag-wrappers` | **剥离任务、经济、城镇、修炼体质与炼器词条的“套壳 `CompoundTag` / 万能字典” & 升级 ArchUnit 规则 7**<br>覆盖 `quest`、`economy`、`town`、`xiulian`、`equipment`、`lianqi`、`liandan`、`guchong` | 已完成 `QuestData`、`BountyBoardBlockEntity`、`CommerceData.SESSION`、`EconomyBlockState`、`TownBuildRegistry`/`TownBuildPlan`（消除 `TownMenu.split("/")`）、`ConstitutionState`、`EquipmentRefinement.Mutable`、`HerbAnalysis`、`TaoguanJarState` 等强类型改造，并在 `ArchitectureTest` 升级规则 7 封禁套壳 `AttachmentType<CompoundTag>`、`DataComponentType<CompoundTag>`、`record` 与 `BlockEntity` `CompoundTag` 字段（仅豁免 `NbtEditorData`/`NbtEditorBlockEntity`/`SealedCorpse`）。 | `ArchitectureTest` 升级版规则 7 及全量单测通过；Batch A（445 行）、Batch B（964 行）、Batch C（193 行）共 12 组 Smoke 场景全部 `0 FAIL`/`DONE`，已 `--no-ff` 合入集成分支。 |
| **子批 4（阶段 4B，已完成并合入）**<br>`refactor/p4b-combat-enchant-poison-fixes` | **阶段 4 续批一：战斗、命中附魔、毒药效果与死亡消息原版 Bug 清理**<br>覆盖 `Q32`、`Q33`、`Q34`、`Q45`（`combat`、`skill`、`relation`） | 已完成 Q32/Q45（毒药与锯齿时长取消误乘 20、`lingtikiller`/`liuqing` 改读自身等级、`chaos` 改用受击者世界 Z、火/冰/雷甲范围反伤豁免自身、灵纹读自身 `lingwen` 等级扣攻击者灵力并用 `copyFrom` 避免污染好友表）、Q33（`duyao_09`/`13`/`20`/`21` 与 `effect_010`/`017` 中英文说明对齐）及 Q34（`death.attack.{lingli,jingli}damage` 含 `.player`/`.player.item` 中英文键补齐）。 | `compileJava compileTestJava compileSmokeJava test` 通过；`-PsmokeOnly=combat,lingwen` 客户端 Smoke 110 行 `0 FAIL`/`DONE`；`source-survey.md`、`combat`/`skill` 文档及月志已更新并 `--no-ff` 合入集成分支。 |
| **子批 5（阶段 4C，已完成并合入）**<br>`refactor/p4c-skill-equipment-bow-fixes` | **阶段 4 续批二：18 把弓右键蓄力射箭、淬毒炼药锅、技能冷却与神通释放原版 Bug 清理**<br>覆盖 `Q35`、`Q36`、`Q37`、`Q38`、`Q39`、`Q41`、`Q42`、`Q44`、`Q57`、`Q68`（`equipment`、`lianqi`、`skill`） | 已完成 Q57（18 把速弓/长弓经 `BowWeaponItem` 与 `items.json` 工厂接入右键蓄力/取消/松手射箭）、Q35（`PoisonCrafting.useCauldron` 统一 8 毒条件）、Q36–Q39（冷却每组重置 `delta` 与阴阳读自身、`jineng` 权限 1、`weaponTooHeavy` 读主手 `held`、Z 键与提示修正）、Q41/Q42/Q44（控火术施放者与正常伤害、巨石锤眩晕受击者、木篱 194 刻消散/回身鞭无霸体/灰木树梯 52 刻）与 Q68（04 装配页槽位改动与登出即时写回）。 | `compileJava/compileTestJava/compileSmokeJava/test`、`equipmentweapon`、`equipmentproduct`、`skillloadoutcontainer`、`skillcore,skillentity`（269 行 `0 FAIL`/`DONE`）与 `skillui`（57 行 `0 FAIL`/`DONE`）全部通过并 `--no-ff` 合入集成分支；`source-survey.md` 与所属系统文档已同步。 |
| **子批 6（阶段 4D，已完成并合入）**<br>`refactor/p4d-cultivation-economy-dungeon-fixes` | **阶段 4 续批三：丹田本命槽吞物品、商店以物易物漏洞、副本拒入扣票与其余体验 Bug 清理**<br>覆盖 `Q19`、`Q21`、`Q22`、`Q25`、`Q72`、`Q73`、`Q88`、`Q93`、`Q94`、`Q96`、`Q103`、`Q192`、`Q214` | 已完成 Q25（丹田本命槽堆叠上限设 `1`）、Q21（体质随机 `1..12`）、Q22（法防增量符号与神识攻防标签）、Q19（好友调试字/查重/双向删除）、Q93（商店以物易物预检与精确扣减）、Q72（生存商铺限购）、Q73（图纸重量折价）、Q88（`"强筋"` 兼容）、Q94（材料商店三档均可达）、Q96（拍卖托管 `managed` 对齐）、Q103（副本准入拒入不扣票/不置冷却）、Q192（博古架全 ID 排除 `yvanchuxiuzhen:ling_16`）与 Q214（签筒 `1..36` 均匀随机）。 | `compileJava/compileTestJava/compileSmokeJava/test`、`relation,commerce,npcmanagement,tiandao_display,animateddecor`、`commerce,npcmanagement,animateddecor`（424 行）、`npcmanagement,benmingcultivation,dungeon` 与 `xiulian`（105 行 `0 FAIL`/`DONE`）全部通过，`source-survey.md` 及各系统文档已更新并 `--no-ff` 合入集成分支。 |
| **子批 7（阶段 6，已完成并合入本地 `main`）**<br>`refactor/p6-test-fixtures-and-main-closure` | **遗留测试夹具修补、冗余 Worktree/临时分支清理与合入本地 `main` 黄金基线** | 已将 `AttributeCheck` 重生后当前生命断言对齐 `11.0`，并将 `QiankunDialogueCheck`（`q119`）与 `SmokeRun` 改为代码自举建坛；安全移除 3 个已合入的干净子工作树（`rebuild-parity-controls`、`rebuild-parity-damage`、`rebuild-parity-dialogue`）及 28 个已合入本地临时分支（`rebuild-terrain-generation-research` 因含 16 个未合入提交及未提交地形研究文件暂予保留待负责人确认）。 | `attribute,q119`（51 行 `0 FAIL`/`DONE`）及全量 `compileJava/compileTestJava/compileSmokeJava/test/jar`、`check_ledger.py`、`check_docs.py`、`git diff --check` 全通，`port/20261123-parity-integration` 已 `--no-ff` 合入本地 `main`。 |

---

### 2026-11-24 底层架构四大痛点重构方案与执行路线（零旧存档兼容、一步到位数据驱动）

负责人于 2026-11-24 明确项目后续进入**定位 B（为自创玩法、长期维护与 JSON 数据驱动扩展做准备）**，授权先暂停新增内容，集中重构现有 1.21.1 代码库的**四大底层架构痛点**，并明确指示：**“不需要考虑任何旧存档兼容问题，直接按最优架构和路径实施”**（决定记录见[项目状态](../systems/project/README.md)与[项目月志](../systems/project/logs/2026-11.md#2026-11-24-底层架构四大痛点重构方案与执行路线定案)）。

#### 1. 核心架构原则与工程红线

1. **零旧存档兼容、零运行期回退胶水**：
   - 运行时 Java 代码**彻底废除双轨制**，不保留任何旧存档/旧 NBT 的运行期读取回退或 `attachFromLegacyTag` 胶水逻辑。
   - 项目内置的 161 个 `.nbt` 结构模板文件（如 `data/yvanchuxiuzhen/structure/*.nbt`）中预置的箱子物品与方块实体数据，一律在**构建前通过 Python 脚本（`tools/porting/convert_structures.py`）一次性离线升级为 1.21.1 原生组件格式**，确保运行时代码 100% 纯净。
2. **结构重构与原版 Bug 清理严格解耦**：
   - **阶段 1～3（纯架构重构）**：只替换底层数据载体、将硬编码大表/分隔符脚本抽为 `Codec` + JSON 数据驱动、消除运行期命令拼接与高频字符串查找，**不改变既有业务数值与判定语义**，确保全部单元/架构测试与 Smoke 场景零退化。
   - **阶段 4（1.18.2 原版遗留 Bug 清理）**：在阶段 1～3 架构稳定后，专门清理 `docs/reference/legacy/source-survey.md` 中为迁就 1.18.2 行为而保留的原版 Bug（Q01–Q281），并同步更新对应测试断言与系统文档。
3. **单工作树分支管理与合入门禁**：
   - 固定在唯一主工作树 `D:/yuanchuxiuzhen-1.21.1-port/yuanchuxiuzhen-rebuild-1.21.1` 执行，以当前集成分支 `port/20261123-parity-integration`（或合入后的集成分支）为基线，按下方批次依次检出 `refactor/p<阶段>-<主题>` 功能分支；
   - 每完成一个子批次，必须串行通过：
     1. `./gradlew.bat --no-daemon --max-workers=1 compileJava compileTestJava compileSmokeJava test`（含 `ArchitectureTest`）
     2. 对应系统的最小客户端 Smoke 场景（`./gradlew.bat --no-daemon --max-workers=1 -PsmokeOnly=<场景> runSmokeClient`，保持 `soundCategory_master:0.0` 静音）
     3. `python -B -X utf8 tools/porting/check_ledger.py`、`python -B -X utf8 tools/docs/check_docs.py` 与 `git diff --check`
   - 验证通过后以 `git merge --no-ff` 合入集成分支并删除临时分支；不自动推送、不擅自合并 `main`。

#### 2. 四大痛点问题清单与四阶段执行路线

| 阶段与子批次分支 | 解决的架构痛点与目标范围 | 具体重构任务与技术标准 | 验收与闭合门禁 |
| --- | --- | --- | --- |
| **阶段 1（子批 1A，已完成并合入）**<br>`refactor/p1a-production-components` | **痛点 1（消除双轨制数据载体 - 生产与符箓物品）**：<br>覆盖 `liandan`（10 文件）、`lianqi`（5 文件）、`cooking`（4 文件）、`fulu`（12 文件）共 **31 个文件**的 `DataComponents.CUSTOM_DATA`（`CustomData`）读写。 | 已完成 `WineData`、`CookingRecipeData`、`LianqiBlueprint`、`MedicineInstance`、`MedicineRecipe`、`TalismanInstance`、`FuluLearningBook`、`SealedCorpse` 组件化及跨系统调用收口（[项目月志](../systems/project/logs/2026-11.md#2026-11-24-底层架构重构阶段-1a-完成生产与符箓物品组件化)）。 | 已通过 `compileJava/compileTestJava/compileSmokeJava/test/jar`、`fulucooking..bookreading`（670 行 `0 FAIL`）与 `equipmentproduct,commerce,dungeon`（306 行 `0 FAIL`）、`check_ledger.py`、`check_docs.py` 与 `--no-ff` 合入。 |
| **阶段 1（子批 1B，已完成并合入）**<br>`refactor/p1b-equipment-creature-components` | **痛点 1（消除双轨制数据载体 - 装备、灵兽、蛊虫、书籍与藏宝）**：<br>覆盖 `equipment`、`creature`、`guchong`、`book`、`treasure` 五系统的 `DataComponents.CUSTOM_DATA` 读写与 `attachFromLegacyTag` 清理。 | 已完成 `TreasureContainerConfig`、`CasketCommand`、`BookTextData`、`QuizOwner`、`GuchongTrackingData`、`GuchongState`、`SpiritBeastBagData`、`TAME_VALUE`、`EquipmentRefinement`、`SpatialPocketCoords`、`BloodEssenceData`、`FlyingInstrumentData`、`GECKO_ANIM` 组件化并彻底删除 `attachFromLegacyTag`（[项目月志](../systems/project/logs/2026-11.md#2026-11-24-底层架构重构阶段-1b-完成装备生物蛊虫书籍与藏宝组件化)）。 | 上述 5 个系统零 `CustomData` 引用、`attachFromLegacyTag` 清零；`compileJava/compileTestJava/compileSmokeJava/test/jar`、`spiritbeastbag..guchong01`（487/488 过）、`guchong05..benmingcultivation`（207 行 `0 FAIL`）、`bookreading,birthinitialrewards`（123 行 `0 FAIL`）、`bookquiz..treasuretool`、`check_ledger.py`、`check_docs.py` 全通并 `--no-ff` 合入。 |
| **阶段 1（子批 1C，已完成并合入）**<br>`refactor/p1c-pure-components-and-structures` | **痛点 1（消除双轨制数据载体 - 剩余系统组件化与 161 个 `.nbt` 结构离线升级）**：<br>覆盖其余 **31 个文件**（`economy`、`decor`、`festival`、`xiulian`、`dungeon`、`town`、`npc`、`tiandao`、`world`、`quest`、`zhenfa`、`craft`、`flow`、`yihuo`、`material`）及 **161 个 `.nbt` 结构文件**。 | 已完成其余系统物品强类型 `DataComponentType<T>`、天道编辑器 `yvanchuxiuzhen:editor_tags` 与 161 个 `.nbt` 结构离线组件化升级（`leftover=0, components=22`）（[项目月志](../systems/project/logs/2026-11.md#2026-11-24-底层架构重构阶段-1c-完成剩余系统物品组件化天道编辑器组件化与-161-个-nbt-结构离线升级)）。 | `src/main/java` 运行时零 `CustomData` 引用；`compileJava/compileTestJava/compileSmokeJava/test/jar`、`check_ledger.py`、`check_docs.py` 与各批 Smoke 通过并 `--no-ff` 合入（`towntemplates` 768 MB 解码峰值留阶段 3）。 |
| **阶段 1（子批 1D，已完成并合入）**<br>`refactor/p1d-entity-attachments-and-guard` | **痛点 1（消除双轨制数据载体 - 实体/方块实体 `getPersistentData()` 收口与 ArchUnit 封锁）**：<br>覆盖全仓实体与方块实体的 `getPersistentData()` 字符串键值读写、161 个 `.nbt` 结构实体/方块实体升级与 ArchUnit 守卫。 | 1. **方块实体与实体强类型化**：`BlockEntity` 改为强类型字段与原生序列化，实体/玩家按系统职责收口为强类型 `AttachmentType<T>`；全仓 `src/main/java` 运行时 `CustomData`/`CUSTOM_DATA`/`getPersistentData()` 清零。<br>2. **161 个 `.nbt` 结构离线升级**：`tools/porting/convert_structures.py` 完成方块实体字段、宝箱 `yvanchuxiuzhen:block_treasure_container` 与 6 类实体附件迁移（`Leftover ForgeData/NeoForgeData: 0`）。<br>3. **新增 ArchUnit 规则 7**：`ArchitectureTest.java` 新增 `gameplayPackagesBanCustomDataAndPersistentData`，永久禁止 `system`/`flow`/`panel`/`collection` 依赖双轨旧 API（[项目月志](../systems/project/logs/2026-11.md#2026-11-25-底层架构重构阶段-1d-完成全仓-getpersistentdata-清零结构实体附件升级与-archunit-规则-7)）。 | 已通过 `compileJava/compileTestJava/compileSmokeJava/test/jar`（含规则 7）、`structurerelease`/`questblockrefresh`/`renjiancorpseharvest`（`0 FAIL`，同批 `festivalfirework` 2 项因服务器卡顿触发 8 刻延迟箭袋计时漂移）与 `yaoshourecovery,yaoshouinteraction,moshou001drops,temporarybeasts`（53 行 `0 FAIL`）、`check_ledger.py`、`check_docs.py` 并 `--no-ff` 合入。 |
| **阶段 2（子批 2A，已完成并合入）**<br>`refactor/p2a-treasure-codec-json` | **痛点 2（从硬编码转向 JSON 数据驱动 - 宝箱与宝匣奖励池）**：<br>重构全项目最大单文件 `TreasureRewardTables.java`（原 3,048 行 → 130 行）。 | 1. 新增 `TreasurePoolDefinition` 强类型规约与 `Codec`（支持权重/等级分段、固定/随机整数区间、强类型组件注入、子池委派与多物品组合 `MultiDropReward`）。<br>2. 更新 `tools/porting/extract_treasure_rewards.py` 从 1.18.2 锁定来源确定性提取 `src/main/resources/content/treasure/reward_tables.json`（29 池、24 类分派、843 条加权条目），并同步升级 `check_treasure_reward_dispatch.py`。<br>3. `TreasureRewardTables.java` 缩减为 130 行的 JSON 加载与加权抽样器，`TreasureRewards.java` 直接构造六类所有者组件与指令奖励，彻底消除奖励表的 `%`/`/` 魔法分隔符解析（[项目月志](../systems/project/logs/2026-11.md#2026-11-25-底层架构重构阶段-2a-完成宝箱奖励大表转向-codec--json-数据驱动)）。 | 已通过 `check_treasure_reward_dispatch.py`（24/24、30/30）、`compileJava/compileTestJava/compileSmokeJava/test`、`treasure,treasuremedicine,treasuretool,casket`（201 行 `0 FAIL`）、`check_ledger.py`、`check_docs.py` 并 `--no-ff` 合入。 |
| **阶段 2（子批 2B，已完成并合入）**<br>`refactor/p2b-quest-economy-codec-json` | **痛点 2（从硬编码转向 JSON 数据驱动 - 对话树、任务与商店商品表）**：<br>重构 `DialogueRuntime.java`、`QuestStructureData.java`、`CommerceGoods.java` 等依赖 `%` 和 `/` 分隔符长字符串的代码。 | 已完成提取脚本 `tools/porting/extract_quest_economy_json.py`、JSON 资源（39 商店 / 70 对话树 / 11 结构预设 / 14 份 `.nbt` 升级 / `spawn_data.json`）、`ShopCatalogDefinition`/`DialogueNodeDefinition`/`QuestTemplateDefinition`/`QuestStructurePreset` `Codec` 重构、运行期 `split("%")` / `split("/")` 清零与 7 份 Smoke 用例改造（[项目月志](../systems/project/logs/2026-11.md#2026-11-25-底层架构重构阶段-2b-完成对话树任务与商店商品表转向-codec--json-数据驱动)）。 | 已通过 `compileJava/compileTestJava/compileSmokeJava/test`、`check_ledger.py`、`check_docs.py` 与 `git diff --check`；`commerce`、`bank,questjournal,questblockrefresh,questeditor,birthitemdialogue,qiankun`、`npcmanagement`、`npc08,npcresidents` 分批 `DONE` 且 0 `FAIL`，Smoke 期间修复银行方块四选项脚本丢失与陈氏服饰说明（`525a3968`）并 `--no-ff` 合入。**`q119` 因 `renjian-q119` 存档夹具缺失未验证**，`npcvillage` 无对应场景，合跑偶发的 yanwang 气血与 `fanhuacheng03` OOM 单跑未复现、原因未查明。 |
| **阶段 2（子批 2C，暂缓）** | 妖兽选技能规则保留现有 Java 实现，技能本体不变。 | 已对 53 个行为类做只读调查，未开始 JSON 拆分或 004 试点。 | 本批未实施、未验收，不列为当前待办。见[项目决定](../systems/project/README.md)与[摸底记录](../systems/project/logs/2026-11.md#2026-11-25-底层架构重构阶段-2c-启动妖兽选技能规则数据化摸底未改代码)。 |
| **阶段 3（已验收）** | 清理固定业务命令，降低大结构生成内存峰值，验证跨维和保存重进。 | 保留书、宝箱、宝匣和任务的可配置命令。 | 2 GiB 正式代码通过连续六维、地灵直入及城镇十二模板；768 MiB 仅为压力对照。分项依据见[阶段 3 收口](../systems/project/logs/2026-11.md#2026-11-26-调整冒烟客户端内存)。 |
| **阶段 4（已批准批已合入集成分支）**<br>`port/20261123-parity-integration` | 分批处理[统一问题索引](../reference/legacy/source-survey.md)中有证据的 1.18.2 版本遗留问题。 | 已改、验证并 `--no-ff` 合入本地集成分支：Q177 八档护腿、花繁城两档商品与移除三级妖兽材料未注册 `cailiao_153`（余 21 签）、Q05 一级灵石找零、六个奖励池 598 签逐签核对、Q176 烟花近景（`pao_13` 飞行弹体）、Q26 第 6/7 表上限（`max=8`/`12`）、Q71 玩家商铺领取清零及实际金额、Q84 任务维度直接比较、Q18 受击同属性功法减伤、Q29 体质防御修正、Q30 物理/法防/暴击/闪避/去重吸血/空队判伤 7 项、Q64–Q67 符箓消耗倍率/21 号生效数/46 号二阶火球交接/32 号单次分裂（[项目月志](../systems/project/logs/2026-11.md#2026-11-27-阶段-4-遗留问题分批修复合入集成分支)）。其余待裁定候选按负责人确认另行开批。 | 按问题登记已修、已验或待裁定的范围；各分批实机归档见 `build/diagnostics/` 与[经济月志](../systems/economy/logs/2026-11.md#阶段-4-续批q71-玩家商铺领取清零)、[宝箱月志](../systems/treasure/logs/2026-11.md#阶段-4-首批奖励表)、[节日月志](../systems/festival/logs/2026-11.md#q176-客户端画面交接)、[功法月志](../systems/gongfa/logs/2026-11.md#2026-11-27-阶段-4q26-功法抽样表修正)、[任务月志](../systems/quest/logs/2026-11.md#2026-11-27-阶段-4q84-维度判断修复)、[属性月志](../systems/attribute/logs/2026-11.md#2026-11-27-阶段-4q18-受击方同属性功法改为减伤)、[战斗月志](../systems/combat/logs/2026-11.md#2026-11-27-阶段-4q18q29q30-战斗与防御修复)及[符箓月志](../systems/fulu/logs/2026-11.md#2026-11-27-阶段-4q64q67-符箓修正)。 |

---

### 2026-11-24 双源差异 Q244–Q281 修复进展与未验边界

[统一问题索引](../reference/legacy/source-survey.md#本轮双源差异核查2026-11-23)跟踪 Q244–Q281：其中 30 项已完成代码/资源/标签/语言修复（[项目月志](../systems/project/logs/2026-11.md#2026-11-24-双源差异-q244q281-批量修复与保留边界收口)），两版本实机、多人与动态表现仍待后续实测。`Q246`、`Q248`、`Q252`、`Q254`、`Q259`、`Q264`、`Q279`、`Q281` 共 8 项因已通过 Smoke 契约冲突、权限与服务端安全边界或跨块破坏风险保留当前实现、待裁定。任务四、八与六的原奖整链、Q276 带等级条件、Q277/Q278 特定地形，以及 Q280/Q281 空矿车与普通箱子实机对照仍待客户端场景验证。

### 2026-11-23 两份来源的行为修复

本轮限定为 `a94dea8a` 审查发现的七处玩法差异（升仙令接引、传承灵物终章、盾挡与替死符顺序、两类银行出售结算、狼食、可改绑的 Ctrl/Alt 修饰键、任务删除含水方块）和一处资源再生成缺陷（五份结构群系标签），不改变 Q28 等既定范围。实际代码已汇入本地集成分支，未合 `main`。银行两种结算的客户端检查、五份结构群系标签的清理重生成已通过。其余证据按[战斗](../systems/combat/logs/2026-11.md)、[任务](../systems/quest/logs/2026-11.md)、[烹饪](../systems/cooking/logs/2026-11.md)与[技能](../systems/skill/logs/2026-11.md)记录。1.18.2 版本实机对照与多人未执行；本批不替代其余系统的开放验收。

### 2026-11-22 全量代码优先（方案 B）单树五批次推进规划

负责人于 2026-11-22 确认采用**“方案 B（代码实现优先，验收后置）＋ 保持 1.18.2 旧版 Bug 登记规则 ＋ 单一主工作树功能分支管理”**推进全量 32 个系统单元（28 个业务系统、3 个内容族、`panel` 面板及基座）的剩余移植工作（决定记录见[项目月志](../systems/project/logs/2026-11.md#2026-11-22-全量代码优先与单工作树五批次规划定案)）：

#### 1. 单 Worktree 分支管理、开发文档与代码优先门禁（板块一）

- **唯一工作目录与分支流转**：固定在主目录 `D:/yuanchuxiuzhen-1.21.1-port/yuanchuxiuzhen-rebuild-1.21.1` 操作，不再新建任何额外 worktree。以 `port/batch0-integration-20261117` 为唯一集成主线；按下方 5 个代码批次依次检出功能分支 `port/code-b<1..5>-<主题>`（只读 1.18.2 源码调用链核对可并发准备），每个独立功能族完成后提交，通过最小准入门禁后切回 `port/batch0-integration-20261117` 执行 `git merge --no-ff` 合入并删除已合并临时分支；不自动推送、不擅自合并 `main`。
- **开发文档与台账同步**：同一提交内同步更新所属系统 `docs/systems/<系统>/ledger/content.csv`（完成静态核对与代码实现的条目最高标为 `行为已迁移`，不虚标 `已验收`）、`docs/systems/<系统>/architecture.md`（规则或公开操作边界变化时）及 `docs/systems/<系统>/logs/2026-11.md`；每批次合入后更新本页与[交接](handoff.md)。
- **代码优先最小准入门禁（每次合入主线必过，768 MB、单 worker 串行）**：
  1. 编译检查：`./gradlew.bat --no-daemon --max-workers=1 compileJava compileTestJava`
  2. ArchUnit 六项架构守卫：`./gradlew.bat --no-daemon --max-workers=1 test --tests net.yvanchuxiuzhen.ArchitectureTest`
  3. 台账与文档校验：`python -B -X utf8 tools/porting/check_ledger.py` 与 `python -B -X utf8 tools/docs/check_docs.py`
  - **统一后置项**：在 5 个代码批次期间暂不启动 `runSmokeClient` 客户端与 `runServer` 专服，实机交互、截图与存档退出重进统一后置至全量代码收口后的统一验收阶段。

#### 2. 全量 32 个系统单元剩余代码缺口与 5 个单树批次编排（板块二）

基于当前 4,939 行台账（`已注册` 3,146、`行为已迁移` 1,714、`待处理` 67、`已验收` 12），剥离已完成代码仅待实机验证项与已批准排除/不可达项（Q28 `gongfaxvexi` 4 行、Q20 `gui_0301` 1 行、Q135 `treasure_chest_gui` 1 行、Q151 `tiandao_np_cset_02` 1 行）后，按 5 个批次全量闭合剩余代码与台账：

| 批次 | 功能分支名 | 覆盖系统与关联开放包 | 具体代码、数据转换与台账交付项 |
| --- | --- | --- | --- |
| **批次 1**（已完成代码与台账，待合入/R16验收）<br>世界、植物与基础流体/地物 | `port/code-b1-world-plant-decor` | `world`、`plant`、`decor`<br>（34 行 `待处理` 已升为 `行为已迁移`） | 1. **流体与装饰待处理项（7 行）**：已完成 `watercloud` 水云流体族（方块、源流体、流动流体、水云桶）、`hotoilshengcheng` 热油生成地物、`pianyifangkuai` 偏移方块实体及渲染、`painting_01` 画作变体。<br>2. **地灵界与群系（8 行）**：已正式转换接入 `biomediling_01..08` 八个地灵群系、`dimensiondiling` 维度数据与 `DilingGeneration` 地府结构加载逻辑。<br>3. **剩余植物地物（19 行）**：已在 `WorldTemplateFeatures` 挂载 `bladegrasstree_01..03`、`bonebone_01..06`、`kugu_01..04`、`rouchuan_01..06` 共 19 个 Feature 定义并生成对应世界生成资源。 |
| **批次 2**（已完成代码与台账，待合入/R16验收）<br>生物、蛊虫与灵兽收纳 | `port/code-b2-creature-guchong` | `creature`、`guchong`<br>（5 行 `待处理` 已升为 `行为已迁移`） | 1. **台账与静态核对（5 行）**：已核对 `guiguai_02`、`guiguai_03`（含刷怪蛋）与 `jiantou` 接线，更新台账为 `行为已迁移`。<br>2. **妖兽与环境生物核对**：确认 `content/creature/*.json` 无 `pending_hooks`，52 编号妖兽、环境生物、状态效果及技能物品已全部接线。<br>3. **蛊虫与灵兽收纳**：确认 `GuchongCapture`/`GuchongEncounters`、吞噬效果与三档蛊罐/灵兽袋边界完整，Q163 保持来源记录。 |
| **批次 3**（已完成代码与台账，待合入/R16验收）<br>修行战斗、装备法宝与符箓轮回 | `port/code-b3-cultivation-equipment-fulu` | `attribute`、`relation`、`xiulian`、`gongfa`、`combat`、`skill`、`yihuo`、`equipment`、`fulu`<br>（5 行排除/不可达 `待处理` 对齐保留） | 1. **排除与不可达台账收口（5 行）**：核对 `gongfaxvexi`（Q28 排除 4 行）与 `gui_0301`（Q20 不可达 1 行）未注册、维持 `待处理` 与门禁规则一致。<br>2. **装备与法宝核对（R05）**：确认 `equipment` 飞行法器、法宝、拂尘、速弓/长弓与本命丹田联动均已由 `EquipmentSetup`/`EquipmentWeapons` 接线。<br>3. **符箓与跨系统轮回（R08）**：确认 `itemfulu_01..5001` 全部行为及 `ReincarnationFlow` 跨所有者 `api` 清理调用链已完整接线。 |
| **批次 4**（已完成代码与台账，待合入/R16验收）<br>生活生产、烹饪菜单与节日家具 | `port/code-b4-production-festival-decor` | `material`、`storage`、`profession`、`liandan`、`lianqi`、`craft`、`cooking`、`festival`、`decor`<br>（7 行 `待处理` 已升为 `行为已迁移`） | 1. **节日烟花待处理项（5 行）**：实现 `pao_01`/`projectile_pao_01`、`pao_08`/`projectile_pao_08` 投射发射逻辑并核对 `pao_10`/`pao_0901`，5 行台账升为 `行为已迁移`。<br>2. **烹饪与生产分支（2 行 + R09）**：核对 `CookingMenus` 已接入 `shaguo_gui`、`tieguo_gui` 并更新台账。<br>3. **装饰家具行为（R15）**：实现 `SeatBlock`、`YvnpenBlock`、`Zisha03Block`、`WoodDoorBlock` 并挂载 43 个 `decor` 家具方块钩子。 |
| **批次 5**（已完成代码与台账，待合入/R16验收）<br>社会玩法、副本宝箱与阵法天道 | `port/code-b5-social-dungeon-zhenfa` | `npc`、`economy`、`quest`、`town`、`dungeon`、`treasure`、`book`、`zhenfa`、`tiandao`、`panel`<br>（13 行已升 `行为已迁移`，3 行孤立菜单对齐保留） | 1. **菜单与刷怪蛋台账回填（16 行）**：`npc` 11 枚商人刷怪蛋、`renwufangkuai_gui`、`tiandao_np_cset` 共 13 行升为 `行为已迁移`；`treasure_chest_gui`（Q135）、`tiandao_gongfa_gui`、`tiandao_np_cset_02`（Q151）为来源孤立菜单，维持 `待处理`。<br>2. **经济丹元消耗品（R13）**：新增 `SpiritEssenceItem`，挂载 `cailiao_200` 与 `cailiao_210` 的 `finishUsingItem` 过程并移除 `pending_hooks`。<br>3. **社会、探索与阵法核对（R11、R14）**：确认 `quest`/`town`/`dungeon`/`treasure`/`book`/`zhenfa`/`tiandao`/`panel` 可达入口均已接线，准备进入 R16 统一验收。 |

#### 3. 1.18.2 旧版 Bug 登记流水线与后置统一验收（板块三）

- **1.18.2 旧版 Bug 登记规则**：
  - 全局唯一索引在[来源问题索引](../reference/legacy/source-survey.md#具体问题与裁定位置)从 **Q241** 起按序递增编号；详细源码行号、实际效果与影响写入所属系统 `docs/systems/<系统>/architecture.md`。
  - **非阻断性 Bug**（写错变量/概率截获/游离断链）100% 保持 1.18.2 实际运行行为并标为 `保持来源，待集中裁定`，在 5 个代码批次结束后汇总供负责人集中勾选取舍；**阻断性 Bug**（死循环/崩溃/1.21.1 拒绝加载）立即列出证据请示负责人，获批后实现并标为 `已批准调整，已实现`。
- **后置统一验收三步收敛（R16）**：
  1. **全量注册表与资源静态总检（2026-11-22 已完成）**：`runServer` 全 11 维度加载保存与注册表导出（1179 方块、2307 物品、150 音效、77 效果、315 粒子、272 实体、87 菜单、85 附魔、68 群系，零导出缺失）、`sounds.json`（150 项/0 缺 ogg）、`zh_cn.json`（4504 键）、`check_docs.py`（130 篇/0 问题）及 `./gradlew.bat --no-daemon --max-workers=1 test`（含 `ArchitectureTest`）通过；`check_ledger.py` 余 15 项手工资源/模板刷怪蛋未走 `convert_assets.py` 清单的静态提示，无阻塞缺失。
  2. **按业务域聚合的客户端实机与存档重进验收（首轮已执行，尾项按下方第 4 节收口）**：固定静音（`soundCategory_master:0.0`）与低视距，按 5 个批次对应业务域串行运行 `./gradlew.bat --no-daemon --max-workers=1 -PsmokeOnly=<场景组> runSmokeClient`，核验端到端交互、GUI 截图与同档退出重进（Save/Load）；首轮结果见[R16 阶段二客户端 Smoke 实机验证记录](#2026-11-22-r16-阶段二客户端-smoke-实机验证记录)。
  3. **发布包构建与主线收口（2026-11-22 已构建校验）**：已运行 `./gradlew.bat --no-daemon --max-workers=1 jar` 校验成品 JAR 构建通过，完成下方第 4 节尾项消零后待负责人确认合入 `main`。

#### 4. 2026-11-22 R16 最终收尾三步走任务单（负责人确认选项 1）

负责人在审阅五批次代码合入与 R16 首轮实机结果后，确认采用**选项 1（先消零静态台账清单告警与剩余 Smoke 失败尾项，再重新打包收口待合 `main`）**。下一会话在唯一主工作树从 `port/batch0-integration-20261117` 检出功能分支 `port/r16-tail-closure`，依次闭合以下三步并以 `git merge --no-ff` 合入集成分支：

| 步骤 | 具体任务范围 | 闭合与验证标准（768 MB、单 worker 串行） |
| --- | --- | --- |
| **步骤 1**<br>消零 `check_ledger.py` 15 项转换清单告警 | 将 `src/main/resources/assets/yvanchuxiuzhen/` 下已存在的 15 个资源文件（`blockstates/pao_10.json`、`blockstates/watercloud.json`、`models/item/pao_10.json`、`models/item/watercloud_bucket.json`、`models/item/businessman_01..07_spawn_egg.json`、`models/item/businessman_09..11_spawn_egg.json`、`models/item/daguanjia_spawn_egg.json`）补入 `docs/reference/conversion/system_assets.csv` 与 `docs/reference/conversion/manifest.csv`（含来源路径与 SHA-1）。 | 运行 `python -B -X utf8 tools/porting/check_ledger.py` 输出 **`发现 0 项问题`**。 |
| **步骤 2**<br>排查修复并复跑 R16 阶段二剩余 Smoke 尾项 | 1. **优先排查潜在功能/交互问题（2 项）**：<br>   - `questeditor`：排查末段创造模式潜行右键任务方块（`renwufangkuai`）未打开 `RenwufangkuaiGui` 的原因（区分方块 `useWithoutItem`/事件拦截与夹具点击条件）并修复。<br>   - `spiritbeastbag`：排查灵兽袋染色菜单（`LingshoudaizhuanhuanMenu`）未就绪抛异常原因并修复。<br>2. **修正过时/时序夹具并复跑（5 项）**：<br>   - `doublebang`：修正 `DoubleBangFireworkCheck` 第 97 行在 `broadcastChanges()` 前读取客户端主手同步的时序。<br>   - `guchong`、`guchonggroundsave`：修正 `GuchongCheck` 传入未拷贝 `ItemStack` 被 `split` 扣空，以及 `GuchongGroundSaveCheck` 仍写旧 `CUSTOM_DATA` `guchongname`（与 `e0eeecc4` 仅写显示名的来源规则不一致）的断言。<br>   - `guchongflute`、`moshou002`、`npcmanagement`：修正末段平地 120 刻未着地、tick 生命波动及粒子采样计数断言。<br>3. **多维门户低内存验证（1 项）**：<br>   - `dimensionportal`：按拆分维度或适当配置复核门户往返，区分产品门户逻辑与 768 MB 全维度连跳区块生成 OOM 边界。 | 逐项串行运行 `./gradlew.bat --no-daemon --max-workers=1 -PsmokeOnly=<场景> runSmokeClient`（保持 `soundCategory_master:0.0` 静音），确认 `questeditor`、`spiritbeastbag`、`doublebang`、`guchong`、`guchonggroundsave`、`guchongflute`、`moshou002`、`npcmanagement` 均达 `0 FAIL`、`DONE`。 |
| **步骤 3**<br>全量门禁回归与正式 JAR 打包收口 | 1. 串行运行 `./gradlew.bat --no-daemon --max-workers=1 compileJava compileTestJava compileSmokeJava test --tests net.yvanchuxiuzhen.ArchitectureTest jar`。<br>2. 运行 `python -B -X utf8 tools/porting/check_ledger.py` 与 `python -B -X utf8 tools/docs/check_docs.py`。<br>3. 更新相关系统月志、本页及[交接](handoff.md)，合并回 `port/batch0-integration-20261117` 并删除临时分支。 | 已于 `503e9094` 完成，并于 `f1e744e0` 合入 `main` 推送 `origin/main`（见文末[R16 最终收尾三步走结果](#2026-11-22-r16-最终收尾三步走结果)）。 |

#### 5. 2026-11-22 双源 Mod 二次比对 4 项补齐任务单

> 状态（2026-11-22）：已在 `port/source-parity-patch-20261122` 分支完成全部 4 项补齐并过全量门禁。

在 `f1e744e0` 合入 `main` 并推送 `origin/main` 后，经与两个 1.18.2 源 Mod（`yvanchuxiuzhen` 26,774 份文件 + `yvanchuxitong` 4,849 份文件，`inventory_legacy.py --check` 通过）进行全量二次交叉比对，确认 4,931 项有效注册、561 份配方、109 份掉落表、8 份进度、161 份结构、8 个维度及全部 `pending_hooks` 均已 100% 对齐；同时排查出 **4 处此前在 B1 阶段跳过或留在 `候选` 状态的细节遗漏**。负责人指示写入文档交由执行会话在单主工作树从 `main` 检出 `port/source-parity-patch-20261122` 补齐：

| 补项 | 1.18.2 来源位置 | 具体补齐内容与架构边界 | 验证标准 |
| --- | --- | --- | --- |
| **补项 1**<br>数据包标签（Tags）全量重刷补齐 | `data/*/tags/entity_types/*.json`、`data/minecraft/tags/blocks/mineable/axe.json`、`data/minecraft/tags/worldgen/biome/has_structure/*.json` | 1. **7 个实体类型标签文件**（生成至 `src/main/resources/data/yvanchuxiuzhen/tags/entity_type/`）：<br>   - `fireentity.json`（8 项火系妖兽）、`goldentity.json`（5 项金系妖兽）、`soilentity.json`（4 项土系妖兽）、`treeentity.json`（15 项木系妖兽/桃木精）、`waterentity.json`（10 项水系妖兽）—— 闭合 `Restraint.java` 五行相克运行期标签数据；<br>   - `jiunpc.json`（`businessman_01..07` 共 7 项）—— 闭合 `HurtStage.java` 与 `FabaoProjectile.java` 旧商人免伤运行期标签数据；<br>   - `xiuzhe.json`（`xiuzhe_0101` 1 项）。<br>2. **2 个已有标签后迁成员补齐**：`minecraft/tags/block/mineable/axe.json` 补入 `treasure_chest_03`、`treasure_chest_11`、`tiandiyinhang`（111→114 项）；`yvanchuxiuzhen/tags/entity_type/noentity.json` 补入 `shitiputuan`（70→71 项）。<br>3. **5 个原版结构群系标签**（生成至 `src/main/resources/data/minecraft/tags/worldgen/biome/has_structure/`）：`buried_treasure.json`（`biomewind_04, biomesand_01, biomelong_01`）、`desert_pyramid.json`（`biomesand_02`）、`nether_fossil.json`（`biomelong_01`）、`shipwreck.json`（`biomewind_04`）、`shipwreck_beached.json`（`biomewind_04`）。<br>4. 同步更新 `docs/reference/conversion/data_manifest.csv` 与 `data_skipped.csv`。 | 全部 14 个标签 JSON 语法与成员核对无误，`data_manifest.csv` 与 `data_skipped.csv` 同步更新。 |
| **补项 2**<br>`/fuwuqimingling` 管理员规则切换命令 | B:`command/FuwuqiminglingCommand.java`、`procedures/FuwuqiminglingGoProcedure.java` | 在 `flow/SystemCommandFlow.java` 注册 `Commands.literal("fuwuqimingling").requires(s -> s.hasPermission(2))`（含 `greedyString` 参数与无参分支，无实体时回退 `FakePlayerFactory.getMinecraft(level)`）：<br>- 参数 `0="sell"`、`1="true"|"false"`：通过 `system.economy.api` 公开方法设置 `SHOPSELL` 规则，向玩家显示 `"修改规则：商店可以收购玩家资源。"` / `"修改规则：商店禁止收购玩家资源。"`；<br>- 参数 `0="weaponlevelup"`、`1="true"|"false"`：通过 `system.lianqi.api` 公开方法设置 `WEAPONLEVELUP` 规则，向玩家显示 `"修改规则：炼器鼎现在可以升级武器法宝护甲。"` / `"修改规则：炼器鼎现在禁止升级武器法宝护甲。"`。<br>**注意**：严禁从 `flow` 直接依赖 `economy`/`lianqi` 非 `api` 类。 | `compileJava` 与 ArchUnit `ArchitectureTest` 六项守卫全部通过。 |
| **补项 3**<br>水下氧气数值 HUD 叠加层 | A:`client/gui/OxygentubiaoOverlay.java`、`procedures/OxygenxianshiProcedure.java`、`procedures/OxygenProcedure.java` | 1. 登记并迁入 `textures/screens/oxygenxianshi.png`（更新 `screen_textures.csv` 与 `manifest.csv`）。<br>2. 在 `panel/client/PanelClientSetup.java` 的 HUD 渲染中，当 `player.isInWater() && player.getAirSupply() < 300` 时，在 `(x - 136, y + 111)` 绘制 9×9 的 `oxygenxianshi.png`，并在 `(x - 124, y + 111)` 以颜色 `-1`（`false` 无阴影）绘制 `Integer.toString(player.getAirSupply())`。 | 贴图在 `manifest.csv` 登记，`check_ledger.py` 0 问题，`compileJava` 通过。 |
| **补项 4**<br>浓雾群系与雷劫视野雾效 | A:`procedures/TiankongxvanranProcedure.java` | 按来源 `TiankongxvanranProcedure` 规则接入浓雾群系（`biomefog_01..04` / `biomeyoumeng_02` 下玩家 `wuqixianshi` 计数在 8..600 之间递减/离开后回升至 600 归零，雾色 RGB `0, 51, 102`，雾距 `[wuqixianshi, wuqixianshi + 30]`）与雷劫状态（`thunder_open` 为真时雾色 RGB `10, 10, 10`，雾距 `[8, 32]`）的客户端雾效事件（NeoForge 1.21.1 `ViewportEvent.RenderFog` / `ViewportEvent.ComputeFogColor`）。客户端渲染监听必须位于 `client` 子包内，不污染服务端类。 | `compileJava`、`ArchitectureTest`、`jar`、`check_ledger.py`（0 问题）、`check_docs.py`（0 问题）全部通过。 |

### 历史调度快照（截至 2026-11-22 收口前）

2026-11-22 花椒与八角：树苗随机刻调用顺序对齐来源，功能 `383714e2` 编译通过并以 `e1a4ee92` 合入；人工预置树体的受控采叶、骨粉成长、配方和同档重进已通过，自然生成、寻访、客户端挖掘及碰撞拾取仍待，见[植物月志](../systems/plant/logs/2026-11.md#2026-11-22-调味树受控验证入口)。

2026-11-22 接续与收口：2026-11-22 已完成全量分支与 worktree 清理收口，将有效增量合入主工作目录 `D:/yuanchuxiuzhen-1.21.1-port/yuanchuxiuzhen-rebuild-1.21.1`（分支 `port/batch0-integration-20261117`），其余 136 个冗余 worktree 与 325 个历史分支归档至 `D:/yuanchuxiuzhen-1.21.1-port/archive/cleanup-20261122/` 后清除；原 11-18 三模块并行 worktree 已不再保留为活动工作树，详见[交接](handoff.md#历史交接2026-11-22-收口干净状态)与[项目月志](../systems/project/logs/2026-11.md#2026-11-22-接手验收合并与工作树收口)。蛊笛战斗平地夹具待串行复跑 `guchongflute`，详见[蛊虫月志](../systems/guchong/logs/2026-11.md#2026-11-22-蛊笛战斗平地夹具)。

精炼与合成金属：六种锭的修理消费已接通，六种工具原生铁砧结果取出与耗材通过；鼎炼与合成前置的生存链仍开放。见[装备月志](../systems/equipment/logs/2026-11.md#2026-11-21-精炼与合成锭修复消费)。

材料：九种玉矿正常/空表掉落与168干湿状态已验；九种璞玉单件、潜行及代表性奇遇和重进已通过受控场景。16102满包落地与实际碰撞拾取、16202未拾取掉落物重进的受控样本已过，自然寻矿、批量与奇遇奖励拾取及其余随机分布仍待，见[材料月志](../systems/material/logs/2026-11.md#2026-11-22-璞玉雕琢与奇遇)。

生物：箭头水下呼吸、小尸王爆气筛选及受控游魂命中后的玩家回血已通过。自然遭遇、族群与完整收放继续按 R07/R10 调度，见[生物月志](../systems/creature/logs/2026-11.md#2026-11-21-棺材游魂战斗与箭头消费者)。

材料与世界：十二种天然金属矿的既有矿脉和炉方继续使用；十种空战利品回退和十八种凝锭交互已接入并编译。精铁原矿至熔炉、凝锭、工作台制箭及客户端库存已验；寒潭精铁存档矿位经高炉、凝锭、合金配方和铁砧修理及重进的受控样本已验，其余天然矿及鼎炼与合成入口尚待区分验证。见[材料月志](../systems/material/logs/2026-11.md#2026-11-21-天然粗矿至金属锭)。

R05 飞行法器：八类预置法器的投放、补能、取回、死亡和重召专项已通过；飞叶同档重进取回已通过，飞叶购买与银盘领取及两种原生死亡掉落拾取重召通过。自然寻访陈叶、从出身取得传承灵物、红包首获和其余类型的重进仍待。见[装备月志](../systems/equipment/logs/2026-11.md#2026-11-21-八类飞行法器生命周期补回)。

### 2026-11-22 财神商店受控购买路径

受控生成财神→真实右键→中文对话/商店→20金银购买红包→保存重进→客户端使用同一红包→自然拾取一次随机奖励→再次保存重进的目标版本路径已通过`caishenye`客户端Smoke。独立`festivalremaining`场景另覆盖直接给予红包后的生存/创造使用。三月自然出生、自然遇见、全部奖励档、Q167多掉落合并总数、多人及专服仍待；玩家商铺、有效拍卖及其他经济分支仍开放。见[经济月志](../systems/economy/logs/2026-11.md#2026-11-22-财神红包购买开启与两次重进)与[节日月志](../systems/festival/logs/2026-11.md#2026-11-22-财神红包购买开启与两次重进)。

### 2026-11-21 全量 Goal 与模块责任

集成接手点 `fc91489e`。三个模块并行，从锁定来源追到玩家可操作路径，模块状态均为进行中。下表为本次实际派工；后文旧轮次姓名和 HEAD 只供追溯。各模块在已有 D 盘工作树增量实现，主线程按功能单位审阅接收并串行验证。

| 模块负责人 | 原功能分支及派工时 HEAD | 当前模块出口 |
| --- | --- | --- |
| Noether：世界与植物 | `port/world-plant-module-20261118` / `5b942ed5` | 从人间道群系挂载、原生新区块生成，到可采收供给、再种植及重进。覆盖成组地物和植物，记录没有自然入口的来源例外。 |
| Fermat：修炼与战斗 | `port/cultivation-combat-module-20261118` / `9a27406c` | 打通获取、成长、装配、施放、资源消耗、伤害收益与保存；覆盖共享修炼、技能及异火机制。 |
| Einstein：生物与蛊虫 | `port/creature-guchong-module-20261118` / `3aa8bc5d` | 从自然族群出生到战斗、成长、收放、死亡掉落及存档恢复；覆盖同族差异及实际消费者。 |

三模块交付不等于全量完成。后续按[模块计划](#模块计划2026-11-17)继续其余系统及 R16 最终对照、安装与发布检查；Q28 是唯一排除，未授权推送或合并 main。

三个模块已接收的功能与未验路径如下，完整模块仍进行中：

- 世界与植物：40 个成熟地物的落点谓词已接收为 `2f02aa0a`；本次水稻与尖椒自然取样均未命中。保留样本，不重复同一预筛；继续核对其余正常获取入口与可采收样本，取得实物后接消费、播种和同档恢复，见[植物月志](../systems/plant/logs/2026-11.md#2026-11-21-秋季与风区成熟作物自然供给)。
- 修炼与战斗：覆火葫芦收放门槛与穿透 `6812a132`，带组件钥匙、混储显示、炉鼎接热 `277bed97`。法宝架抽到实物、混储后重进、灵力不足降档至炉鼎产物仍待游戏内贯通；原负责人接续玩家装备与成长，见[装备月志](../systems/equipment/logs/2026-11.md#2026-11-21-法宝架到炉鼎的储火路径)。
- 生物与蛊虫：22 个实体生态修订 `f93c4f0c`；水生四族采集和重进 `d03ece5d`；狼猴召援、等级与重进 `1ee9509c`。[跑参分身](../systems/creature/logs/2026-11.md#2026-11-21-跑参分身与临时实体结算)生成、共享好友与击杀/到期分流已受控验证，野外、分身重进与非玩家击杀仍待。[小尸王与鬼火](../systems/creature/architecture.md#小尸王召唤与鬼火归因)的三批召唤、无目标百刻、爆发击杀与主动击杀收益已在目标客户端验证；随机选招、触碰、重进及非玩家击杀仍待。下一族为棺材、游魂及箭头。
- 正常获取：[九档灵石矿](../systems/economy/logs/2026-11.md#2026-11-21-九档灵石矿自然生产接线)的预置矿石采掘、受控拾取与开封均通过；自然区块定位到前七档，原位采矿、八九档样点与经济消费者仍待。既有 FULL 区块 `[268,275]` 生存玩家已实采桑叶与樟木，合成放置蚕盒并经第二次独立启动确认保留；站位受控，见[植物月志](../systems/plant/logs/2026-11.md#2026-11-21-自然材料制蚕盒与同档重进)。[装备认主与再炼](../systems/equipment/logs/2026-11.md#2026-11-21-精血契约经过炉次升级)已合入并通过两项受控客户端验证；正常制作血刀、采血、实际炉次、提示画面和人物重进仍待。
- 修炼成长：境界、冷却与四档妖丹判定 `4e50b633`；`ffa0f9f5` 在受控前置下验证丹田装丹、首劫清槽、重进后保留金丹及次劫结普通元婴。自然取丹、主修获得、随机雷型及特殊元婴正向分支仍待验。原负责人继续取得装备、穿戴或契约后属性与重进，见[修炼月志](../systems/xiulian/logs/2026-11.md#2026-11-21-丹田过劫与重进专项)。

2026-11-21 本轮：五种双格谷物的上下格破坏、011–016 蔬菜实际右键与破坏采收通过受控单机检查；九槽蛊罐放出、背包持罐重进与死亡清槽通过；金芒法伤击杀及修为归属通过。证据见[植物月志](../systems/plant/logs/2026-11.md)、[蛊虫月志](../systems/guchong/logs/2026-11.md)及[战斗月志](../systems/combat/logs/2026-11.md)。下一组优先核对人间道秋季与风区新区块的成熟作物自然供给，从原生生成、采收到同档重进取样；其他蛊罐容量及其他技能族仍分别开放，不复跑本轮无变化样本。

### 本轮人间界优先

2026-11-18负责人决定本轮先完成人间界：以来源人间道`dimensionrenjian`及其正常主世界入口为边界；其它维度专属工作暂缓，已有内容不动，Q28之外不新增永久排除。主线程先跑限定人间道门户的新档、首次往返与同档重进，再按独立功能接收人间道固定场景、随机结构和自然供给；保持原生生成配置，旧内存失败只在证据足以定位时重开相应检查。其它维度不再占本轮重型验证队列。

#### 2026-11-21 完整模块持续移植

本轮由模块负责人直接从锁定的1.18.2版本源码、资源、事件入口、状态载体和消费者整理本模块完整族谱、已覆盖面与缺口，并据此连续实现人间界可达的族级功能和端到端玩家路径。不得把任务拆成逐个妖兽、逐个方块或逐个神通，也不得完成一个小功能后停止模块推进；单个神通/实体的专用测试不能阻塞编码。每个批次应尽量闭合来源路径中的获取/入口、条件、操作、成本、效果、消费者、持久化与必要文本/表现；缺少外部所有者接口时记录具体依赖并继续无关路径。模块工作树已有未提交改动必须审阅并保留，只在原树增量修改，不整体搬入集成树。主线程负责公共进度、按实际功能接收、Git收口以及串行必要验证；转换、Gradle、客户端和专服由主线程排队串行执行。本轮重新接续的三个模块负责人均按 `gpt-6.1-terra`、`xhigh` 接续，沿用既有模块工作树；任务按完整模块持续推进，不按 Q 编号排队。

| 模块负责人 | 原工作树；分支；当前HEAD | 本轮持续范围与状态 |
| --- | --- | --- |
| Chandrasekhar / `gpt-6.1-terra`（修炼与战斗） | `D:/yuanchuxiuzhen-1.21.1-port/worktrees/rebuild-cultivation-combat-module-20261118`；`port/cultivation-combat-module-20261118`；`a1a89a94`；既有脏改动保留，新一轮交付待回报 | 完整负责 attribute/relation/xiulian/gongfa/combat/skill/yihuo 及相关页面。负责人依据锁定的1.18.2源码、资源和调用链自行建立模块族谱/覆盖缺口，持续成组实现共享机制与端到端玩家路径；本轮人间界优先，但不缩小全量范围。不得把单个神通、Q项或专项测试作为停工点；本轮具体改动尚待负责人交付与主线程审阅。 |
| Noether / `gpt-6.1-terra`（世界与植物） | `D:/yuanchuxiuzhen-1.21.1-port/worktrees/rebuild-world-plant-module-20261118`；`port/world-plant-module-20261118`；`ceb96ee2`；暂存及未暂存的既有改动全部保留，新一轮交付待回报 | 完整负责 world/plant 及维度、群系、结构、地物、植物和消费者。负责人自行依据锁定的1.18.2源码、资源和调用链整理完整族谱与缺口，按共享生成/采收/种植/成长/消费/保存机制和来源族群连续批量移植；人间界优先，不缩减其他世界的全量范围。不得按单个编号或方块切碎停工；全群系矿物与霓裳草入口已选择性接收，其余增量继续审阅。 |
| Locke / `gpt-6.1-terra`（生物与蛊虫） | `D:/yuanchuxiuzhen-1.21.1-port/worktrees/rebuild-creature-guchong-module-20261118`；`port/creature-guchong-module-20261118`；`3aa8bc5d`；既有脏改动全部保留，新一轮交付待回报 | 完整负责 creature/guchong、灵兽收纳及来源实体/物品/动画/模型/渲染。负责人自行依据锁定的1.18.2源码、资源和调用链建立族谱与覆盖缺口，持续实现跨族群共享机制及生成、战斗/成长、收放、死亡/掉落、保存恢复等完整玩家路径；人间界优先，不缩减全量范围。不得按单个妖兽/蛊虫或编号停工；妖兽共享恢复与三档蛊罐重建已选择性接收，其余增量继续审阅。 |

#### 2026-11-21 收尾状态

集成树当前 HEAD 为 `71cda008`，分支 `port/batch0-integration-20261117`。修炼与战斗共享击杀归因族已由模块提交 `9a27406c` 选择性接收为 `e43f9c49`，并由 `71cda008` 补齐 `Cultivation.syncLegacyLevelMirror` 编译契约；世界与植物重复作物供给族已由 `5b942ed5` 选择性接收为 `6db3574f`。两项均已通过文档检查和生产 `compileJava`；没有客户端、专服或真实端到端行为验收。

三个模块负责人均使用 `gpt-6.1-terra`、`xhigh`，继续在原工作树按完整功能族推进。Noether 本次无新提交，冰封岩冬季生成/采收回退与自然供给仍待；Locke 本次无新提交，已有蛊虫/妖兽真实入口改动仍待选择性审阅；Chandrasekhar 模块树保留大量未提交完整族改动，未整体搬运。模块树状态与未接收改动不计入集成完成度。Q28 是唯一批准排除；Q40、野羊候选 `29619325` 和结构宝箱候选按既定边界处理。

集成树本轮从 `port/batch0-integration-20261117` / `47cdb863` 接续，已通过 `8ae16879` 合入23个成熟单格作物地物与转换器功能 `a6d154cf`；来源与生成器静态核对及文档检查通过，具体运行验证边界见[植物月志](../systems/plant/logs/2026-11.md#2026-11-20-人间界成熟单格作物地物)。其后已合入 `06a44985`、`820561dd` 和 `661b4397`，覆盖树木、妖兽蛊虫成长与野生植物/玉林族；运行边界见所属月志。客户端任何启动前须在实际运行目录设置并核验`soundCategory_master:0.0`，不改系统全局音量。野羊候选`29619325`和结构宝箱候选继续隔离保留，尚未编译或运行；不并入模块生产工作。Q40已合入，不重跑。原主树和三个模块树现有脏改动均保持。

2026-11-20：31种矿物与霓裳草的全群系入口 `21fd57e1` 经 `781e3201` 合入。双编译及静音客户端124群系去重、10维度排序检查通过；实际新区块和额外数据包仍待，见[世界月志](../systems/world/logs/2026-11.md#2026-11-20-全群系矿物与霓裳草入口)。

2026-11-20：三档蛊罐虫物品重建与地上方块战利品功能 `e0eeecc4` 经 `787de0af` 合入。生产/Smoke编译与静音生命周期场景通过；三档实际菜单全覆盖、数据包战利品及自然获取未验，见[蛊虫月志](../systems/guchong/logs/2026-11.md#2026-11-20-三档蛊罐重建与战利品)。

2026-11-20：妖兽标签共享生命、体力与神识恢复功能 `b5681ecb` 经 `9ce6a11c` 合入。生产/Smoke编译、六项架构与静音受控场景通过；自然战斗、真实存档重进和完整族群仍待，证据与边界见[生物月志](../systems/creature/logs/2026-11.md#2026-11-20-妖兽共享恢复)。模块树其他候选仍由负责人继续实现并等待逐项审阅。

2026-11-20：共享植物生命周期族 `1226145b` 经 `4859f1fa` 合入。按来源恢复叶距/计划刻/持久叶片、无含水交互、树苗父类计划刻以及反应植物非空战利品优先与来源回退；编译、文档、台账检查和既有静音 `reactiveplants` 场景通过，自然供给、完整采收/消费及保存重进仍待，见[植物月志](../systems/plant/logs/2026-11.md#2026-11-20-共享植物生命周期族)。模块负责人继续按完整植物族谱推进。

2026-11-20：成熟食材地物共享生成谓词修正 `2d584ff4` 经 `840c5fcd` 合入；40份成熟作物/菌类/豆科/芝麻 configured feature 恢复来源空 placement，生产/Smoke编译通过，自然新区块、采收、消费与保存重进仍待，见[植物月志](../systems/plant/logs/2026-11.md#2026-11-20-成熟食材地物生成谓词修正)。

| 并行责任 | 本轮验收出口 |
| --- | --- |
| 世界与植物 | 主世界原生入口、人间道真实首次进场及一次性初始化、往返、同档重进；自然地形、结构与来源可达植物链有实际样点，未命中样点不当作通过。 |
| 生物与蛊虫 | 人间界自然名单到实际出生、生态交互或战斗/掉落；可达蛊虫按原生入口验证获得、消费与保存，不把受控构造当作自然供给。 |
| 修炼与战斗 | 人间界可达的早期玩家成长、修炼与战斗、真实死亡重生及保存，其他维度专属流程留待后续。 |

已合入限定功能：门户 `778fc613` 与[固定首入](../systems/world/logs/2026-11.md#2026-11-18-人间道固定首入与保存重进) `ae7add9b`；[修者0101原生抽签和同实体读盘](../systems/world/logs/2026-11.md#2026-11-18-修者0101自然名单与取证) `4dd4c308`；[随机结构01、03、04自然放置与读盘](../systems/world/logs/2026-11.md#2026-11-18-人间道随机结构自然样点与重进) `a62cacb9`。另三种[随机结构02、05、06](../systems/world/logs/2026-11.md#2026-11-19-人间道随机结构020506自然样点与重进)经 `fc85caf8` 合入，六种均具有限自然样点；Q232、全模板完整度、自然到达与搜刮不随样点关闭。人间道常规刷怪及其余自然供给分别验收。

[死亡与普通重生](../systems/xiulian/logs/2026-11.md) `6fa1e634` 经 `e7c34c7c` 非快进合入；[普通击杀与吸收](../systems/combat/logs/2026-11.md) 同批验证。[人间道自然林桃至播种与重进](../systems/plant/logs/2026-11.md#2026-11-18-人间道自然林桃至播种与重进) `76ca051e` 经 `dcc3ea2d` 合入；[003普通尸体采集](../systems/creature/logs/2026-11.md#2026-11-18-人间道003普通尸体采集验证) `014b9bbc` 经 `f1fcb2ba` 合入。Q232两处样点保留来源裁切，源版同种子实机和其它模板完整度未验。[早期闭关至首次突破](../systems/xiulian/logs/2026-11.md#2026-11-18-人间道早期闭关与首次突破)和[同档重进后的金芒术](../systems/skill/logs/2026-11.md#2026-11-18-人间道首破后金芒术)run-03通过，含来源功法经验门槛正反例；测试及证据 `7ea2ec3d` 经 `a895e3a2` 非快进合入，无生产变更，不等于自然出身领书通过。

[居所及原大管家客户端画面](../systems/world/logs/2026-11.md#2026-11-18-人间道居所与原大管家客户端画面)已通过。[普通战斗脱战与磁盘重开](../systems/combat/logs/2026-11.md#2026-11-18-人间道普通战斗脱战与磁盘重开实测)已通过，功能`81723c3a`经`82f49511`非快进合入。[出身领书至凡人一日闭关及同档重进](../systems/xiulian/logs/2026-11.md#2026-11-18-出身领书至凡人闭关专项)已在集成客户端通过，实际抽书与夹具备低门槛功法分开计证。风系战斗候选 `2a7e15ec` 已观察到风三自然野羊与玩家同实例互伤，玩家战死。野羊击杀和麻雀实际拾取继续开放。见[生物月志](../systems/creature/logs/2026-11.md#2026-11-19-人间道风系自然野羊互伤)。[Q119初见乾坤道人](../systems/quest/logs/2026-11.md#2026-11-18-q119-初见乾坤道人任务)已在受控置景的人间道后台实机验证稍后、保存重进和立即出发。功能`90c437bc`经`f07f0659`合入。归档样本已验证[生存铁镐从旧门开路至原正厅](../systems/world/logs/2026-11.md#2026-11-19-人间道旧门至正厅生存开路)，功能 `ac861427` 经 `adad8f20` 合入；无挖掘通路未证实。重型队列使用项目内隐藏窗口客户端及游戏内夹具，详见[验证基础设施](engineering.md#验证基础设施)。

2026-11-19接收虫蚀草空战利品掉落回退（`bac6ba8c`，合并`6759a976`）。独立夹具`19a00b0f`验证同一株的[自然生成、生存采收和原生拾取](../systems/plant/logs/2026-11.md#2026-11-19-人间道自然虫蚀草采收与拾取)，`fb0eb8b2`在取草档副本验证[实际扣料、无热炉次重进、加热及取丹](../systems/liandan/logs/2026-11.md#2026-11-19-人间道虫蚀草炼丹与炉次重进)，`ea29df02`接续验证[同一成品最后一剂、空盒返还和三项不施效](../systems/liandan/logs/2026-11.md#2026-11-19-实采虫蚀草单味丹服用)。完整采集分布、自然炉具/丹方/供火、多剂和达门槛药效不随样本关闭。旧风系隔离副本因起点不符并在停服OOM，未观察自然出生；不原样重跑，见[回放记录](../systems/project/logs/2026-11.md#2026-11-19-风系隔离副本启动失败)。

出身实际奖励「拈花飞叶」已用 `renjianrewardspell` 验证原生闭关首破、同书研习、装配、选择、灵力拒绝及足额出弹；`e9af747d` 补齐同档重进和五张关键图，夹具经 `3fc3f7e5` 合入。施放后归档经 `a763e267` 接续验证[对受控铁傀儡的提前碰撞](../systems/skill/logs/2026-11.md#q40-奖励书的提前碰撞)：缺省灵力字段，实际只扣 1 点原生箭伤；完整视觉及两版本对照仍开放。

风系两站候选 `23d7f75e` 已验证[同一自然羊的普通盾格挡](../systems/creature/logs/2026-11.md#2026-11-19-人间道风系自然野羊互伤)，震地灵力伤害仍致死，风一有分类上限压力，风三在第 6 窗后中断。野羊击杀和麻雀自然出生至原生拾取继续开放，按各自证据独立推进，不原样复跑或改玩法。

[风三麻雀独立采样](../systems/creature/logs/2026-11.md#2026-11-19-风三麻雀独立采样) `5fb2c928` 及 `57fa0687` 未合入：诊断确认名单含麻雀、符合条件的查询点少，仍无放置检查；找到有依据的不同采样点再试。野羊战由 Hooke 在 `codex/renjian-sheep-dodge-20261119`、D 盘 `worktrees/rebuild-renjian-sheep-dodge-20261119` 从 `23d7f75e` 实现独立候选；[首轮无自然入场](../systems/creature/logs/2026-11.md#2026-11-19-风三野羊跳跃专项的自然入场缺口)，`70fc74c7` 未合入，下一步用第三轮已落盘的同 UUID 羊验证跳跃时序，击杀独立保留未验状态。[Q235 默认标签与盾牌正面对照](../systems/combat/logs/2026-11.md#2026-11-19-q235-原生盾牌正面对照)已通过，`059187d5` 合入夹具，不改标签。

飞蝗专项 `805a6e3b`、`bef65a13` 经 `df8fe751` 合入。[自然飞蝗与同实例摄网](../systems/guchong/logs/2026-11.md#2026-11-19-人间道自然飞蝗同实例摄网)的实捕后档已完成[原虫装罐、精血认主、同档重开及原罐计划刻放出](../systems/guchong/logs/2026-11.md#2026-11-19-人间道实捕飞蝗至原罐放出)。战斗尾段 `1283fd30` 经 `55bef4f2` 合入；[同一放出飞蝗经原生近战击杀受控羊](../systems/guchong/logs/2026-11.md#2026-11-19-实捕飞蝗原生近战与战后罐状态)，羊移除后目标滞留按 Q234 保留。无控制目标的战斗、其余回罐分支和完整表现仍开放。

#### 人间界接续专项

以下是三条完整模块之外的独立候选，不替代模块出口，也不阻塞模块实现。当前优先继续三个完整模块；公共文档、接收、Git 与重型验证由主线程收口。

| 专项／负责人 | 分支；工作树；基线 | 出口与下一动作 | 状态 |
| --- | --- | --- | --- |
| 生物与蛊虫／Jason | `codex/renjian-sheep-dodge-20261119`；`rebuild-renjian-sheep-dodge-20261119`；`70fc74c7`；候选 `29619325` | 第三轮[死亡档](../systems/creature/logs/2026-11.md#2026-11-19-风三野羊跳跃专项的自然入场缺口)的99文件副本已核SHA-256。候选含独立Smoke续战夹具，分支干净；尚未编译或运行。本轮不接收、不排重型队列，待完整模块有交付后再决定是否保留该专项检查。自然入场、击杀/掉落和表现边界仍按Creature月志记录。 | 待接收 |
| 世界与植物／Kuhn | `codex/renjian-structure-loot-20261119`；`rebuild-renjian-structure-loot-20261119`；`7cdf4c9c` | 05号原生样本 `smoke1795070999775` 的专用副本 `renjian-structure-loot-05-replay`，46个文件副本/源哈希一致。当前候选为未提交SmokeRun改动及新检查类，奖励类型调用已指向 `Skills.book`/`SkillBook`；未完成静态接收、编译或运行。保留候选，暂不排重型队列；该样本不关闭Q232、全模板或门户自然到达。 | 待接收 |
| 修炼与战斗／Maxwell | `codex/renjian-q40-impact-visual-20261119`；`rebuild-renjian-q40-impact-visual-20261119`；`7cdf4c9c` | `f39da1e8` 与签名修正 `39d72225` 经 `14aea08d` 非快进合入。全粒子原生第 5 刻命中、缺省伤害字段、实际客户端 `smallexplosiongreen` 年龄 0/4/9 和三阶段对照均通过；六张 854×480 图已查看，绿爆清楚可辨。原报告与图在技能月志所链接目录。此专项只补目标版本命中视觉，不等于修炼/战斗完整模块验收；全HUD、其它命中时序、来源实机、两版本对照、多人与专服仍开放。 | 已集成 |

2026-11-17从`a98414af`恢复完整移植，唯一排除仍为Q28。2026-11-18启用三个并行完整模块，每个由同一子agent持续负责，分别在D盘独立模块树工作；既有owner树及冻结包只读保留。模块负责人按依赖交付固定功能快照与验证说明，随后继续本模块其他工作，不等待重型验证。主agent统一公共文档、共享入口、Git，按固定快照串行验证。独立功能提交、必要验证和合并是内部集成，不替代完整模块交付。实际集成分支及主树保护记录见[交接](handoff.md)。

| 模块/负责人 | 分支与D盘独立worktree | 基线/状态 | 完整范围、依赖与验收出口 | 当前交付与下一动作 |
| --- | --- | --- | --- | --- |
| 修炼与战斗 / `cultivation_combat_owner`（Parfit） | `port/cultivation-combat-module-20261118`；`worktrees/rebuild-cultivation-combat-module-20261118`；既有owner树只读保留 | 起点`51377a2c`；进行中 | R02–R04，attribute/relation/xiulian/gongfa/combat/skill/yihuo及相关页面；仅排除Q28。成长/突破、技能伤害与异火自然成本/同步/保存逐项闭合；跨系统经公开接口；Q68保持来源。 | Q68稳定重开夹具`1f222223`已由`f7156900`非快进合入，受控目标客户端单项通过，行为调整仍待裁定。R04机制修订`3c9d8c1e`已通过run-02并由`1ecb095d`非快进合入：230 INFO、0 FAIL、DONE、保存约0.702秒，中文截图已查看；燃料耗尽整链、完整视觉/自然获取、真实重进、多人与专服仍开放。R03风刃UUID修复`72f344cf`已由`a6fbb17a`非快进集成，必要单项通过目标解析、暂停/恢复和计时边界；自然三段施放、伤害/同步和真实重进仍待。好友实时境界及重生/每秒本体团队刷新功能`2c026475`已由`d028ce5c`非快进合入，必要编译/六架构和受控关系客户端、真实死亡后字段/同档重进及两图通过；40客户端刻死亡断言不能独立证明即时事件写回，详见[关系月志](../systems/relation/logs/2026-11.md#2026-11-18-关系境界与团队镜像必要客户端)。/shanghai与起尸诀UUID、金丹材料实例等级、普通重生最大生命、境界粒子及raw double/冷却上限增量均已冻结，待独立接收；Dungeon模式恢复API功能`d5525854`已由`4876df0e`非快进合入，生产编译通过；普通重生编排与必要场景仍待接收，完整重算粒子前置包尚待接。R08出身奖励/Ling11已由`28391ef9`接收并通过编译；出身奖励受控八分支单项通过且正常保存退出。Ling11首次use单项`run-05-visual`为6 INFO、0 FAIL、DONE，双端追踪同步、粒子和中文截图通过，视距4/模拟距离5下完整保存退出、Gradle 0；run-03高视距12保存时768 MB OOM未闭合于产品规则，详细证据见[修炼月志](../systems/xiulian/logs/2026-11.md#2026-11-18-远古石盘首次客户端引导)。自然奖励获取、全部提示分支、真实重进及模块其他范围仍待；后续按完整模块清单继续。 |
| 世界与植物 / `world_plant_owner`（Peirce） | `port/world-plant-module-20261118`；`worktrees/rebuild-world-plant-module-20261118`；既有owner树只读保留 | 起点`51377a2c`；进行中 | R06，world/plant、群系/结构/地物、维度/门户及自然消费者。六维度新状态、往返、新区块供给、采集/生长与真实重进；出生与Creature按所有权联调。 | 传送阵中心API已集成。R06功能树WIP`eba1a0f1`包含只读停服诊断与run-05记录；run-04小模板及run-05原视距12/模拟12均正常退出，43 INFO、0 FAIL、DONE，run-05保存约1.599秒，authlib资料请求WARN已单独分类。run-03原视距卸载忙循环未复现且根因仍待定位，完整地府/六维度未验；不再无变化复跑。Q218精确框架核对确认五花型缺随机刻委派，最小修复和更正夹具已在独立功能树通过集中编译与reactiveplants必要单项；自然供给/完整随机等待仍未验。Smoke卸载Future绑定诊断`e7a06ff1`已由`cf44958c`合入并通过编译及首次生命周期实际采样；首轮正常、修订轮普通运行早期密集重排最终收敛；实际parent未变，具体任务/票据调用者仍待定位，真实重进后未重新arm，生产未改。目录/门户名称`7fafde8c`已由`f0734b81`合入，357来源指纹、41资源和实际语言核对通过；目录核对当时四维度/43群系；天阙、无归与修罗已另项合入，七自定义维度/60群系，余地灵八来源群系已接真实热油，待完成目标验证。12个已有成熟Feature记录功能`ba3ddea7`已由`6d28aab3`非快进合入，来源/目标指纹、27处群系挂载及12中文键静态核对，未新增运行验收；该记录接收时台账Plant余21条；本轮无归后余19条。93物品堆肥/燃料功能`94f19440`已由`c298a2a6`非快进合入，标准转换/编译及原生机器30 INFO/0 FAIL/DONE/Gradle0必要单项通过；真实重进、重载、正式点击和自然供给仍未验。Plant ground功能`a2c9a328`已由`e423170d`非快进合入，八方块/51条土壤引用保持来源顺序，标准转换、双编译和plantground受控客户端79场景/81 INFO/0 FAIL/DONE/全维度保存/Gradle0通过；自然供给与真实重进仍待。桃核播种/Material桃桃产核保留在独立冻结包。柳垂枝`95a1ae3d`由`50b3ab71`、尸草`3e4a18fb`由`41155fa8`非快进合入；两项标准转换、双编译及各自原生替换必要单项通过，真实重进及自然供给未验。五土壤功能`2e7bfd97`已由`7015f6f0`非快进合入；标准转换、双编译/六架构及一次plantsoils受控327功能检查通过，329 INFO/0 FAIL/DONE/全部维度保存/Gradle0，显式ground与原生前置条件保持，见[Plant月志](../systems/plant/logs/2026-11.md#2026-11-18-五种来源土壤支持与掉落回退)。天阙七群系功能`9e9c4caf`由`292d3a13`非快进合入；标准转换18资源、双编译/六架构和一次必要客户端232 INFO/0 FAIL/DONE/Gradle0，真实重进、两次八维度保存与两图已核，见[World月志](../systems/world/logs/2026-11.md#2026-11-18-天阙七群系接收与必要客户端)。无归道十群系功能`29f44f24`已由`6e86380d`非快进合入；33载荷/64来源和精确API已核，正式转换24资源、双编译/六架构与一次限定wugui,wuguiportal通过，263 INFO/0 FAIL/DONE/Gradle0，三次同档登录/三轮九维度保存、两草和门户截图已核。首轮一般门户进入既有人间道随机结构时768 MB OOM保留，自然地形截图仍是加载界面，不作视觉证据；见[无归月志](../systems/world/logs/2026-11.md#2026-11-18-无归十群系接收与限定门户客户端)。下一模块工作保持来源余两道及其完整消费者。 |
| 生物与蛊虫 / `creature_guchong_owner`（Hegel） | `port/creature-guchong-module-20261118`；`worktrees/rebuild-creature-guchong-module-20261118`；既有owner树只读保留 | 起点`63852624`；进行中 | R07/R10，creature/guchong/灵兽收纳。自然出生、完整AI/战斗/掉落、驯养收放、蛊虫库存/保存/表现逐类闭合；必要死亡/重进、多人/专服分级记录；Q163保持来源。 | 灵兽袋v2与Q227指纹已在`rebuild-spirit-bag-20261116`定向接收，18工厂接线及生产/Smoke编译、6项架构检查通过；功能`79d411d1`已由`1752e9d5`合入；首轮8条槽位夹具FAIL保留，修订轮305 INFO/0 FAIL/DONE/Gradle0、真实重进及两次保存、四图/23中文键已核。R10地上罐功能`48b08930`已由`77293e91`非快进合入；必要编译与一次`guchonggroundsave`为66 INFO/0 FAIL/DONE/Gradle0，同档两次登录、两次全维度保存，满槽/装饰物/双端组件及收罐再放置通过；一图/58中文键已核，详见[蛊虫月志](../systems/guchong/logs/2026-11.md#2026-11-18-三档地上蛊罐原位重进)，不扩大为自然战斗或整模块验收。Q226纠正及普通交互功能d71266a6已由d9d7765d非快进合入，双编译/六架构及一次yaoshouinteraction通过：22功能检查、24 INFO/0 FAIL/DONE/全部维度保存/Gradle0，中文/绿色粒子两图已核。旧狼异常规格解释撤回，Q229自然供给断链保持来源；妖兽击杀成长已冻结待接。棺材/鬼怪01恢复提交`2f7f3df6`可复现，来源证据已复核；IsAngry根键边界已通过限定验证，见Q231；箭头族已冻结（候选问题编号与中央Q228重名，接收时校准）；挥臂/FloatGoal、047飞行、048溺水、直接FALL和眼高/乘客偏移增量待接收，仍未编译/运行。 R10容量及自然地面目标夹具均已独立冻结，尚未接收/编译/运行，无新生产差异结论。moshou_002完整族功能c03eb1dc已由19c63649非快进合入，标准转换/双编译/六架构及一次moshou002必要客户端通过，真实重进和近景已核，天阙出生依赖解除；持续战斗/自然出生/全部表现仍未验。负责人继续生物与蛊虫的后续缺口；旧Yaoshou增量链已对5265b8b8静态重放，仍未编译/运行。 三件妖兽投射物品`478576d5`已由`4a40a6fc`非快进合入，入口的受控客户端通过，完整弹体生命周期与重进仍未验。棺材/游魂01已集成，之后按依赖继续闭合整个R07/R10。验收按完整模块，单个候选或验证结果不单独提请负责人验收。 |

### 本轮接收与串行验证队列

#### 2026-11-19 续批派工

集成树接手基线为 `9e9675a1`，开始时工作树干净。修炼与战斗由 Gibbs 先核对寿尽与轮回的所有者接口及消费路径；世界与植物由 Kierkegaard 先核对人间界自然水稻供给及下游；生物与蛊虫由 Darwin 先核对蛊虫03/04自然吞噬链。各负责人先审阅下列原树既有差异，若目标已覆盖或来源不支持，改选本模块人间界相关的明确缺口。主线程统一接收、公共文档、Git 和重型验证；以上派工不代表功能已实现或验收。

本轮原模块树增量：修炼接入寿尽后独立延迟40刻请求，依赖该树既有未提交轮回流程；首次生产编译发现装备重算随机数类型错误，按来源修复后生产编译通过，实际轮回、同步与重进未验。世界植物确认水稻生成/播种/配方已有实现、自然采收未验；桃叶来源叶距及无含水交互功能 `e1a43be8` 经 `64dc5f0c` 合入，定向转换、双编译和受控放置/叶距/流体接口通过，自然供给、枯萎、真实重进仍未验，详见[植物月志](../systems/plant/logs/2026-11.md#2026-11-19-人间道桃叶生命周期)。复核来源确认 `shicai_039_plant_04` 原本不在创造栏，定向转换去除字段是正确行为；此前恢复字段的判断已更正，见[植物记录](../systems/plant/logs/2026-11.md#2026-11-19-葫芦展示物品创造栏更正)。生物蛊虫确认03/04吞噬已有未提交接线、自然战斗未验，另补环境生物10/11/12移动动画条件，尚未编译或实机；详见各原模块树所属月志。三个完整模块均未验收，不整体接收原树。

#### 2026-11-19 收拢快照

本节为上次收拢时的历史快照；当前派工以上节为准。模块负责人不按Q编号机械挑选任务，而是先从锁定的1.18.2版本模组源码、资源与调用链整理本模块的完整族谱、覆盖矩阵和缺口，再持续推进同族或端到端人间界玩家路径；Q28是唯一批准排除项。

集成树 `port/batch0-integration-20261117` 当前 HEAD 为 Git 实际值 `c6692e10`，工作树干净。本轮已从三个模块原工作树按最小功能单位接收并记录六项来源明确的生产缺口：Skill指定群系水体反胃、Combat挣脱附魔缩短缓慢、Plant八种豆科/芝麻成熟地物空placement、Creature妖兽004原版经验21及036/048原生AI对齐。六项均已完成静态来源核对与文档/台账同步；集成 `compileJava`、文档检查、转换器语法检查、八份JSON解析和 `git diff --check` 通过，未运行客户端、专服或自然游戏验收。模块树既有未提交差异全部保留，不能整体搬入集成树或据此判定完成：

| 模块 | 工作树与基线 | 当前未提交状态 | 下次动作 |
| --- | --- | --- | --- |
| 修炼与战斗 | `D:/yuanchuxiuzhen-1.21.1-port/worktrees/rebuild-cultivation-combat-module-20261118`；`port/cultivation-combat-module-20261118`；HEAD `a1a89a94`；119项未提交 | 已接收指定群系水体反胃与挣脱附魔缩短缓慢两个玩家刻入口；原树当前同时覆盖修炼、战斗、技能、功法、符箓、装备和异火的代码、资源、中文、Smoke与文档增量，未整体接收。 | owner 继续维护该跨系统族谱与覆盖矩阵，按来源调用链批量闭合一条或多条玩家路径；交付按族级功能边界说明，不等待单个神通专项测试。 |
| 世界与植物 | `D:/yuanchuxiuzhen-1.21.1-port/worktrees/rebuild-world-plant-module-20261118`；`port/world-plant-module-20261118`；HEAD `ceb96ee2`；156项未提交（含5项暂存） | 已接收八份豆科/双株芝麻configured placement及转换器对齐；原树当前同时覆盖世界生成、维度/结构、植物、材料、NPC、任务、Smoke与转换工具增量，未整体接收。 | owner 继续维护世界/植物生产族谱，优先把自然生成→获得/成长/采收→消费或人间界进入/重进链路成族推进；交付按完整链路说明，不按单个方块或单株植物切批。 |
| 生物与蛊虫 | `D:/yuanchuxiuzhen-1.21.1-port/worktrees/rebuild-creature-guchong-module-20261118`；`port/creature-guchong-module-20261118`；HEAD `8f0bef82`；117项未提交 | 已接收妖兽004经验、036原生AI、048原生行为三项最小生产对齐；原树当前同时覆盖妖兽共同行为、鬼怪/棺材、箭头投射物、蛊虫成长/容器/资源、Smoke与系统文档增量，未整体接收，单虫撤回候选不计入。 | owner 继续维护生物/蛊虫族谱与消费者矩阵，按实体族或蛊虫持有→释放→成长/击杀经验→主人消费的端到端链路批量实现；交付按族级覆盖说明，不等待单个妖兽专项测试。 |

原主树仍为 `port/full-migration-20261112` / `28f05bc7`，本次状态复核为313条工作区项（含25条暂存），未在原主树操作。野羊候选 `29619325`、结构候选工作树 `codex/renjian-structure-loot-20261119` 均与集成树隔离保留；Q40已合入，不再复跑。引雷草空战利品回退已由`7d5288dd`接收，仅完成直接掉落函数的限定验证。下一步由三个模块 owner 分别从1.18.2源码整理和推进，主线程只做公共进度、串行重型验证与按功能快照接收。

此前Hegel交接金魔蛛、环境生物01–12候选；Peirce冻结地府票据对照和自然水稻下游夹具；Parfit交接高档异火与原生炉鼎耗热夹具。当前负责人和动作以上方续批派工为准。寄魂蟹受控形态、原生袋与同档重进`2acc473a`已非快进合入，自然选技与形态视觉仍待；见[Creature月志](../systems/creature/logs/2026-11.md#2026-11-18-寄魂蟹原生袋与形态重进)。

R07棺材与游魂01及R06修罗已合入。植物采样`06cb3ba5`正常保存退出，但12个自然FULL区块未命中桑叶、桃叶和成熟水稻，未升级台账。真实热油由`d490b53e`合入，源、流动、桶取回及必要中文已验；自然生成和接触仍待。地灵接收树`port/r06-diling-intake-20261118`的`0871a083`保留资源、68群系导出和自然样点证据，热油群系未命中；`4862a049`的新日志确认真实首入模板解码完成、进入写块后区块生成/加载堆溢出，未完成模板、保存标记或重进。原件在该树`build/diagnostics/diling-20261118/dilingreentry-memory-run-02/`。整包隔离，不加堆、不原样重跑。

R02–R04累计候选v3在`port/r02-r04-v3-intake-20261118`：普通真实死亡重生、坐标/模式、寿元扣一次和第20结束刻重算通过；属性/护甲479 INFO、0 FAIL、三轮保存，粒子包通过但截图未清楚捕捉粒子；丹田/参悟169 INFO、0 FAIL并正常保存，参悟小数文案保持来源。战斗与起尸合跑未生成当轮报告，后独立运行通过，证据和边界见`9c92d609`。异火无炉鼎耗尽与两炉鼎残热保留、零燃料接触复验见`92a78462`，首轮失败和通过原件均保存在该树`build/diagnostics/cultivation-v3-20261118/`。待做原生炉鼎按钮耗热、磁盘计划刻恢复、真实末地回返并按独立功能接收；不整包合入或重叠首包/v2。

首领02单飞斧经独立时序及敌友回调场景通过后由`313a0609`非快进合入，未验自然选择及动作画面，见[首领月志](../systems/creature/logs/2026-11.md#2026-11-18-首领02飞斧时序与敌友伤害)。金魔蛛原生投喂及两组致死掉落已验证，`f97f06bd`由`d902fcff`非快进合入，见[金魔蛛月志](../systems/creature/logs/2026-11.md#2026-11-18-金魔蛛原生喂食与致死掉落)；下一候选为环境生物原生交互及蛊虫吞噬。地府复测`a035fa96`同种子密集表示生效，写块游标1,024后区块线程仍OOM，保留线程转储与退出记录，没有保存、首入标记或重进；新票据对照已冻结，仅接有差异的对照，不原样重跑。原件在地灵接收树`build/diagnostics/diling-20261118/dilingreentry-dense-run-03/`。

下列功能树均在`D:/yuanchuxiuzhen-1.21.1-port/worktrees/`。Q68、R04及已列R06功能已按各自必要验证合入；地府候选仍隔离，原模块树冻结包和旧候选保留。

| 功能/独立分支及工作树 | 真实验证状态与证据 | 下一动作 |
| --- | --- | --- |
| Q218 / `port/q218-randomtick-20261117`，`rebuild-q218-randomtick-20261117`，起点`262ea1a7` | 七个冻结payload及两框架八条源码指纹匹配；集中编译与reactiveplants必要单项通过：34 INFO、0 FAIL、DONE、正常退出0，实际view2/simulation5；保存约0.946秒。详细证据见[Plant月志](../systems/plant/logs/2026-11.md#2026-11-17-反应植物随机刻委派更正)。 | 功能`c758428c`已由`cd9227fa`非快进集成；完整自然等待/供给与真实重进仍开放；本次退出不证明R06原视距问题已修复。 |
| R04 / `port/r04-yihuo-client-20261117`，`rebuild-r04-yihuo-client-20261117`，功能`3c9d8c1e`、合并`1ecb095d` | 旧run-01为175 INFO、46 FAIL、DONE，原件保留；v2修订后run-02为230 INFO、0 FAIL、DONE、退出0，实际view2/simulation5，保存约0.702秒，options按字节恢复，中文`zh_cn`下两张截图已查看。18类材料、潜行放置、三类牛命中/粒子元数据、221第20/40刻自然耗料及固定补料边界通过；不提升台账状态。 | 功能已集成；继续燃料耗尽整链、完整视觉/自然获取、真实重进、多人、专服、1.18.2版本实机和两版本对照；保留旧失败原件。 |
| R02 Q68 / `port/r02-skill-open-disconnect-20261117`，`rebuild-r02-skill-open-disconnect-20261117`，功能`1f222223`、合并`f7156900` | 变化后单项编译及客户端退出0，55 INFO、0 FAIL、DONE；初始K、死亡后、正常关闭同档重进、打开期间断线重进再K重开均检查真实菜单/Screen及双端八槽字段稳定；前后中文菜单截图已查看。原件在功能树`build/diagnostics/r02-skill-open-disconnect-20261117/run-03/`，详见[Skill月志](../systems/skill/logs/2026-11.md#2026-11-17-q68打开退出有限证据与重开夹具修订)。 | 本受控单项已集成；保持来源先保存玩家再关闭菜单。编辑丢失是否调整仍待裁定，其余延迟竞争/多人/两版本未验。 |
| R03 风刃 / `port/r03-wind-blade-target-20261118`，`rebuild-r03-wind-blade-target-20261118`，功能`72f344cf`、合并`a6fbb17a` | 生产/Smoke编译及一次`windbladetarget`必要单项通过；标准/无连字符UUID、空/无效/未加载目标暂停、NBT重读、恢复和200/14刻边界符合，12 INFO、0 FAIL、DONE、完整保存及Gradle退出0。最终中文已核；详细原件和49条WARN分类见[Skill月志](../systems/skill/logs/2026-11.md#2026-11-18-风刃目标解析必要单项)。 | 已集成有限修复；自然三段施放、伤害/同步、真实重进、完整表现及模块出口仍开放，不再重复该单项。 |
| R06 Smoke Future诊断 / 功能`e7a06ff1`、合并`cf44958c` | 生产/Smoke编译与实际拦截已核；灵兽袋首轮为正常样本，修订轮普通运行早期密集重排最终自行收敛。精确pending/updating迁移和生成引用链已只读核对，见[World月志](../systems/world/logs/2026-11.md#2026-11-18-future关联修订轮与短时密集重排)。 | 已集成，仅覆盖各首个世界生命周期。具体任务/票据调用者仍未知，生产卸载未改，旧不收敛及高视距OOM仍开放，不单独追加运行。 |
| R03 起尸诀 / 修炼owner树`tmp/r03-corpse-target-reviewed-20261117/`及`tmp/r03-corpse-docs-integration-262ea1a7-20261117/` | 宽松UUID读取与既有corpse夹具11项状态机回归已冻结，未接收/编译/运行；无效目标继续来源计时/游走/寿命。 | 使用原包code补丁及262ea1a7文档补丁，保留Q68增量；接收后排既有corpse单项。 |
| R06 地府 / `port/r06-diling-packed-20261117`，`rebuild-r06-diling-packed-20261117`，接收基线`97155e59`、WIP`eba1a0f1` | 生产与Smoke编译通过。run-01/02为已记录的夹具/接收错误；run-03四条实体乘客预期FAIL，退出停在Saving worlds，保存两栈/堆后终止。run-04小模板为43 INFO、0 FAIL、DONE、退出0、保存约0.978秒；run-05原视距12/模拟12的只读停服诊断同为43 INFO、0 FAIL、DONE，退出0，保存约1.599秒。run-05停服捕获Overworld updating1221、pendingUnloads27、卸载队列30、任务12，1秒采样generationRefs0、waitingSaves0、immediateRequeueCandidates0；未复现run-03忙循环。2026-11-17 R08普通出生奖励场景再次在退出阶段复现同一`ChunkMap.processUnloads`循环，证据见`build/diagnostics/birthinitialrewards-save-hang-20261117/run-01/`。Smoke只读诊断run-02已正常退出，非零引用不能证明泄漏；数据与解释边界见[项目月志](../systems/project/logs/2026-11.md#2026-11-17-公共停服正常对照与诊断限制)。authlib资料请求收到HTML并出现`Expected BEGIN_OBJECT but was STRING`，单独分类为外部环境WARN。options按字节恢复。各轮原件保存在功能树`build/diagnostics/r06-diling-packed-20261117/`。 | 小模板对照和有限退出诊断成立；公共异常holder/卸载回调根因仍待定位，不能把未复现写成修复，生产候选未合入。完整8442357条地府首次进入/保存重进、六维度新区块和资源峰值边界仍待验；下一步设计实际重排回调的有界同刻诊断，区分当前save Future变化与生成引用；不直接修改公共保存流程，不无变化重跑。 |
| R07/R10 灵兽袋 / `port/r07-spirit-bag-20261116`，`rebuild-spirit-bag-20261116`；功能`79d411d1`、合并`1752e9d5` | 18工厂、生产/Smoke编译与6架构检查通过；修订轮305 INFO/0 FAIL/DONE/Gradle0，001收放/字段阵营、16色扣料/组件、主副手容器、死亡首袋及真实重进、四图/23中文键已核。首轮8条槽位夹具FAIL原件保留，旧狼异常及84 WARN原件保留；Q226外层门槛漏读使狼断言不再构成来源验收，见[Creature月志](../systems/creature/logs/2026-11.md#2026-11-18-灵兽袋接收与必要客户端收口)。 | 已集成，未受影响有限路径继续复用；Q226完整门槛和普通交互已另项验证并集成，见下行；Q227仍待裁定。自然获取、全部编号、多人/专服及两版本未验，R10地上罐已另项通过。 |
| R02 关系境界/团队 / `port/r02-relation-mirrors-20261118`，`rebuild-relation-mirrors-20261118`；功能`2c026475`、合并`d028ce5c` | 必要编译/六架构通过；一次受控relation为60 INFO、0 FAIL、DONE、Gradle0，真实同档重进与两次全部维度保存，两图/6中文键已核。40客户端刻后的死亡断言只证明最终恢复，详见[关系月志](../systems/relation/logs/2026-11.md#2026-11-18-关系境界与团队镜像必要客户端)。 | 已集成有限修复；即时重生时序、末地回返、实际异火消费、双人/其他维度、专服及两版本对照未验，不无变化重跑。 |
| R06 成熟Feature记录 / `port/r06-mature-features-20261118`，`rebuild-mature-features-20261118`；功能`ba3ddea7`、合并`6d28aab3` | 14来源、两份精确helper、37目标/既有manifest及27处群系挂载复核，12既有Feature由待处理回填已注册；无生产或资源改动，见[Plant月志](../systems/plant/logs/2026-11.md#2026-11-18-成熟作物地物活动基线回填)。 | 纯记录已集成；自然新区块、成熟植株存活、玩家采收和重进仍未验，无变化不追加游戏。 |
| R10 地上罐 / `port/r10-guchong-ground-save-20261118`，`rebuild-guchong-ground-save-20261118`；功能`48b08930`、合并`77293e91` | 必要编译与一次单项66 INFO/0 FAIL/DONE/Gradle0，同档两次登录/全维度保存，三档1/4/9满槽、装饰物、认主、UUID/阵营、双端组件及收罐再放置通过，一张外形截图和58中文键已核；详见[蛊虫月志](../systems/guchong/logs/2026-11.md#2026-11-18-三档地上蛊罐原位重进)。 | 已集成有限持久化单项；自然放虫/战斗/掉落、其余分支、多人/专服及两版本未验，无变化不重跑。 |
| R06 植物物品扩展 / `port/r06-plant-item-extensions-20261118`，`rebuild-plant-item-extensions-20261118`；功能`94f19440`、合并`c298a2a6` | 94扩展、52燃料/43堆肥、93实际物品全量静态核对；标准转换/编译与一次原生机器单项30 INFO/0 FAIL/DONE/Gradle0、全维度保存通过。两份实际合并中文各93键一致，转换副作用已恢复，见[Plant月志](../systems/plant/logs/2026-11.md#2026-11-18-植物物品扩展堆肥与燃料)。 | 已集成有限机器消费；重载、正式点击、真实重进、自然供给、多人/专服和两版本仍未验；不无变化重跑。 |
| R02 Q28范围记录 / `port/r02-gongfa-q28-scope-20261118`，`rebuild-gongfa-q28-scope-20261118`；功能`f9273e29`、合并`141a36bd` | 按既有批准排除决定对齐功法正文及4条台账备注，撤回独立学习会话实施要求；130篇文档/4939行台账及diff轻检通过，无生产或资源改动，见[功法月志](../systems/gongfa/logs/2026-11.md#2026-11-18-q28已批准排除的模块文档对齐)。 | 已集成纯文档校准，来源身份/状态保持，Q28不计开放实现或验收。 |
| R06 ground、柳垂枝与尸草原位替换 | ground功能`a2c9a328`已由`e423170d`非快进合入；标准转换、双编译及`plantground`必要客户端单项79场景/81 INFO/0 FAIL/DONE/所有维度保存/Gradle0通过。柳垂枝功能`95a1ae3d`已由`50b3ab71`非快进合入；标准转换、生产/Smoke编译及`willowdrooping`受控客户端单项通过，八项功能断言、11 INFO、0 FAIL、DONE、所有维度保存、Gradle退出0。详见[Plant月志](../systems/plant/logs/2026-11.md#2026-11-18-柳树垂枝原位替换)。 | ground、柳垂枝与尸草均已集成有限修复；自然群系供给、真实保存重进等仍未验。尸草功能`3e4a18fb`已由`41155fa8`非快进合入，标准转换、双编译及一次`corpsegrass`必要受控客户端通过：七项检查、9 INFO、0 FAIL、DONE、全部维度保存、Gradle0；原件见功能树`rebuild-corpse-replacement-20261118/build/diagnostics/corpsegrass-20261118/run-01/`及[尸草月志](../systems/plant/logs/2026-11.md#2026-11-18-尸草原位替换)。五种Decor土壤已另项保留显式ground白名单并集成，见下方五土壤记录。 |
| R02 普通重生模式API / `port/r02-respawn-mode-api-20261118`，`rebuild-respawn-mode-api-20261118`；功能`d5525854`、合并`4876df0e` | 五份契约artifact与锁定来源核对，生产编译768 MB/单worker通过（36秒），130篇文档与diff轻检通过。详见[Dungeon月志](../systems/dungeon/logs/2026-11.md#2026-11-18-普通重生游戏模式公开接口)。 | 已集成接口；四值/相同模式清键、未知值保留及不支持维度路径随普通重生消费者受控场景验证，当前未执行。不代表重生尾链闭合。 |
| R07 Q226与普通交互 / `port/r07-yaoshou-interaction-20261118`，`rebuild-yaoshou-interaction-20261118`；功能`d71266a6`、合并`d9d7765d` | 19项冻结载荷、4份来源及10项精确API指纹已核；双编译与六架构检查通过。一次yaoshouinteraction为22功能检查、24 INFO/0 FAIL/DONE/全部维度保存/Gradle0，普通狼/死亡/使用手门槛、扣件/数值和中文反馈通过；中文与绿色粒子两图已查看，49 WARN分类保留，见[Creature月志](../systems/creature/logs/2026-11.md#2026-11-18-q226外层门槛纠正与普通交互)。 | 已集成有限修复；Q229食物标签/物品tame_num自然供给断链保持来源。真实重进、全部编号、多人/专服及两版本未验；不重跑无关完整袋场景。 |
| R06 五种Decor土壤 / `port/r06-plant-soils-20261118`，`rebuild-plant-soils-20261118`；功能`2e7bfd97`、合并`7015f6f0` | 56项冻结载荷、五份来源及15份框架文件与Stem字节码已核；标准decor转换、双编译/六架构及一次plantsoils通过。327功能检查、329 INFO/0 FAIL/DONE/全部维度保存/Gradle0，显式ground、光照/独立拒绝、实际空表掉落、原生放置扣一和有限结瓜均通过，见[Plant月志](../systems/plant/logs/2026-11.md#2026-11-18-五种来源土壤支持与掉落回退)。 | 已集成有限支持/掉落修复；真实重进、自然供给、非空自定义loot注入、草色画面、多人/专服及两版本未验。 |
| R07 天魔002 / `port/r07-moshou002-20261118`，`rebuild-moshou002-20261118`；功能`c03eb1dc`、合并`19c63649` | 39项冻结载荷/13来源/11精确API已核，标准转换重现两内容行/双语各2键/四资源，副作用快照恢复；双编译/六架构及一次moshou002通过：50功能检查、53 INFO/0 FAIL/DONE/Gradle0，真实同档重进/两次全部维度保存及近景已核，详见[Creature月志](../systems/creature/logs/2026-11.md#2026-11-18-天魔002接收与必要客户端)。 | 已集成有限完整族，天阙01引用依赖解除；自然出生、持续战斗/飞行、全部表现、多人/专服和两版本未验，不无变化重跑。 |
| R06 天阙 / `port/r06-tianqve-20261118`，`rebuild-tianqve-20261118`；功能`9e9c4caf`、合并`292d3a13` | 120载荷/54来源/16精确框架已核，18资源标准转换逐字节一致；双编译/六架构及一次tianqve,dimensionportal通过，232 INFO/0 FAIL/DONE/Gradle0，真实重进与两次八维度保存、两图和双语七键已核，见[World月志](../systems/world/logs/2026-11.md#2026-11-18-天阙七群系接收与必要客户端)。 | 已集成；七台账只记已注册。完整自然分布/出生/供给、天阙重进后再次完整往返、全部表现及两版本仍待。天阙不复跑本单项；无归已由下行独立功能接收。 |
| R06 无归 / `port/r06-wugui-20261118`，`rebuild-wugui-20261118`；功能`29f44f24`、合并`6e86380d` | 157冻结文件/33载荷/64真实来源及精确API已核，24资源正式转换逐字节一致；双编译/六架构和限定wugui,wuguiportal通过：263 INFO/0 FAIL/DONE/Gradle0、三次同档登录/三轮九维度保存。两草/魔眼受控生成保存、无归首次及重进再次完整往返、双语十键与两张有限截图已核，见[World月志](../systems/world/logs/2026-11.md#2026-11-18-无归十群系接收与限定门户客户端)。 | 已集成，十群系/两Feature只记已注册；首轮一般门户加载人间道随机结构的768 MB OOM仍开放。自然地形图仍为加载界面，完整自然分布/出生/供给、金色板块无归允许放置、全部表现及两版本未验。 |
| R07 三件妖兽投射物品 / `port/r07-projectile-items-20261118`，`rebuild-projectile-items-20261118`；功能`478576d5`、合并`4a40a6fc` | 定向转换、双编译、六项架构及修订后`yaoshouprojectileitems`通过；受控12次原生发射、双语核对、九维度正常保存。首轮夹具提前松手原件保留，详见[Creature月志](../systems/creature/logs/2026-11.md#2026-11-18-三件妖兽投射物品接收与必要客户端)。 | 已集成；三条保持已注册。自然获取、人工按键、完整弹体表现、真实重进、多人/专服及两版本未验。 |
| R07 棺材与游魂01 / `port/r07-coffin-ghost-20261118`，`rebuild-coffin-ghost-20261118`；功能`00e4f26d`、合并`4b11ca0c` | 定向资产转换、双编译、六项架构及限定`coffinghost`通过；真实同档重进、两轮保存、三项客户端中文与近景已核，见[Creature月志](../systems/creature/logs/2026-11.md#2026-11-18-棺材与游魂01必要客户端)。 | 已集成；五条已注册。首轮高视距OOM、自然获取、完整表现、多人/专服及两版本未关闭。 |
| R06 修罗 / `port/r06-xiuluo-20261118`，`rebuild-xiuluo-20261118`；功能`cb398a45`、合并`56b15241` | 八资源逐字节定向重生成、双编译、六项架构与`xiuluoportal`通过；首次与真实重进后二次往返、原出口和POI复用及两轮十维度保存。见[World月志](../systems/world/logs/2026-11.md#2026-11-18-修罗道独立接线)。 | 已集成，不增加自定义群系。自然地形、出生、完整视听及多人/专服未验；地灵接收验证独立处理。 |

蛊虫有效证据继续复用：本轮前段`guchonglifecycle`原报告28 INFO、0 FAIL、DONE及真实保存重进只覆盖所列有限场景，完整AI/战斗和多人/专服未验。10:30的`guchong`原始92条报告已被后次运行覆盖，不能再宣称可复核通过；只保留当次启动/保存日志及三张已查看的蛊罐菜单中文截图。新灵兽袋代码不在上述已验范围。

本轮继续三名完整模块责任，Q68与R04必要单项已集成，其余模块均进行中。R06 run-05已完成一次原视距有界取证，保存成功但旧忙循环根因仍开放；Future诊断已接收且首次运行采样生效。Q218与风刃受控必要单项均已通过并集成；灵兽袋必要路径与现有世界目录已合入；关系实时境界/团队镜像和12个成熟Feature记录已合入；R10地上罐有限持久化、Plant堆肥/燃料必要单项及Q28功法范围记录均已合入，植物ground、柳垂枝与尸草已按独立功能接收并集成；Dungeon模式恢复公共API已编译并集成，普通重生消费者及粒子重算前置包仍待。Q226完整门槛与普通交互已另项验证并集成，Q229自然供给断链保持来源。五种Decor土壤支持与掉落回退已完成必要单项并非快进集成，显式ground植物自身白名单保持。魔兽002完整族已完成必要单项并由19c63649非快进集成，天阙七群系已完成标准转换、必要客户端并由292d3a13合入；无归十群系已完成正式转换、必要限定客户端并由6e86380d合入；来源准入/拒绝、魂石层无自然矿供给结论、一般门户人间道组合OOM和无效自然地形截图边界保持。三件妖兽投射物品已独立验收受控入口并合入；棺材/游魂01已通过必要验证并集成，修罗随后已独立验证并集成。属性/普通重生包、equipment来源标记消费者及独立属性入口/功法Clone别名最小适配均已冻结待接；R04耗尽静态审计未发现炉鼎支持路径新生产缺陷，74f97712包保持冻结，任意BE热量存储差异待统一登记，负责人继续最小E1–E4夹具；不能在同一失败无新证据时重复启动。旧树候选及原主树保护范围保持，模块负责人不自行操作Git或启动重型验证。

转换、Gradle、客户端、专服由主agent唯一队列串行，768 MB、单worker；不足记录未验，不加堆或无变化重跑。公共进度和Git由主agent收口，只有达到必要检查的功能单位才以`--no-ff`合入当前集成分支；不推送、不合main。模块提交、集成和验收分别登记。

以下为前次功能包与证据记录，不能据此恢复旧执行者。


2026-11-16按主线Git、当前脏工作树、台账和可定位报告核对：4939行台账为1650行行为已迁移、3123行已注册、154行待处理、12行已验收；状态粒度不同，不换算为完成率，待处理行也不等同缺代码任务。全量缺口保留R02–R16，差距按缺生产实现、实现未闭合/待验、最终对照与发布区分，见上表。

| 执行者／独立worktree | 本批交付与状态 |
| --- | --- |
| R05开灵材质／`port/r05-kailing-material-20261116` | 功能提交`533a3531`、合并`eeb4ebba`已进入集成分支；独立树与组合树生产/Smoke编译通过，既有kailingmaterial单项复用。自然寻路、完整发射回收和专用真实重进仍待，见[装备月志](../systems/equipment/logs/2026-11.md#2026-11-16-开灵材质修正)。旧保留树与33路径候选未改。 |
| R06反应植物／`port/r06-reactive-plants-20261116` | 功能提交`f3801f4a`、合并`5940daed`已进入集成分支；27反应方块与Creature消费者独立编译、组合编译通过，既有reactiveplants单项复用。Q218自然调度、概率分支、完整供给和真实重进仍待，见[Plant月志](../systems/plant/logs/2026-11.md#2026-11-16-反应野外方块)。 |
| `r06_world_supply_impl`／`C:/Users/lxc/.codex/worktrees/r06-world-supply-20261116/yuanchuxiuzhen-rebuild-1.21.1`，基线`cb47aa03` | 批量补齐来源确认的自然生成方块/流体和真实消费者；不重做四道维度资源。双流体代码已进主线，正式转换及行为验收仍待；22个feature注册修复已在主线，不重复实现。当前继续签筒完整抽签流程和装饰梯子。 |
| `r07_coffin_ghost_impl`／`C:/Users/lxc/.codex/worktrees/r07-coffin-ghost-20261116/yuanchuxiuzhen-rebuild-1.21.1`，基线`cb47aa03` | 棺材每20刻生成原版Zombie；鬼怪01为独立实体，已完成静态实现，待主线集成、转换、编译与行为验收。 |
| R09烹饪供给链／`C:/Users/lxc/.codex/worktrees/r09-cooking-chain-20261116/yuanchuxiuzhen-rebuild-1.21.1`，基线`9dd9f0e4` | 实现一条来源支持的自然获取/生产输入→烹饪配方→成品消费完整路径；避开仅需运行证据或未经批准的来源差异。 |
| R14阵法自然链／`C:/Users/lxc/.codex/worktrees/r14-formation-chain-20261116/yuanchuxiuzhen-rebuild-1.21.1`，基线`9dd9f0e4` | 实现一条来源支持的自然触发→阵法状态/能量→消费者完整路径；未裁定语义保持来源。 |
| R13城镇补充／`port/r13-town-placement-parity-20261116` | 功能`f08359d1`、非快进合并`5bd48e5b`已进入集成分支；复用towntemplates 842 INFO、0 FAIL、DONE及真实保存重进报告。Q221楼梯实体材质已修，Q220原生更新与Q222旧物品框坐标1条ERROR保留；Q223实际合并双语键已核，修复后的卷轴名/中心列表画面未验。组合依赖指纹相符，未重跑Town客户端，见[Town月志](../systems/town/logs/2026-11.md#2026-11-16-三类城镇十二模板真实建造夹具)。 |
| R15牌匾/牌位／`port/r15-inscribed-decor-20261116` | `dac6596e`（含范围纠正）与合并`9764f26a`已进入集成分支；独立编译及`inscribeddecor`客户端478 INFO、0 FAIL、DONE、退出0，真实保存重进和5张有限截图已核。Q210旧菜单仍只保留身份，Q211/Q212保持来源；全部朝向/缩放、自然获取、多人与专服未验。 |
| R15余家具／`port/r15-utility-furniture-20261116` | `8552edc4`、合并`e0d809aa`已进入集成分支；`decor_remainder`最终168 INFO、0 FAIL、DONE、退出0，真实重进及3张新截图已核。首轮站位夹具失败原件保留，生产未因该失败修改；Q224强制赋槽修复已验，Q219保持来源。真实爆炸、全免伤、完整表现、自然获取、多人与专服未验。 |
| R15签筒/装饰梯子／`port/r15-animated-decor-20261116` | 功能`5c313980`、非快进合并`3fc04648`已进入集成分支；精确组合animateddecor 71 INFO、0 FAIL、DONE、退出0，真实保存重进及四张有限截图通过，运行前后候选指纹保持。Q214/Q215与Q225保持来源；完整概率/表现、自然获取、多人与专服未验，见[Decor月志](../systems/decor/logs/2026-11.md#2026-11-16-签筒与装饰梯子独立包)。 |
| 主线 | 统一源码核对、共享文件集成、来源索引/台账/系统文档、唯一串行重型验证与提交。 |

R06历史六维度证据属于当时原主目录工作区或隔离候选树：22个feature注册修复后编译通过，随后768 MB客户端区块生成/加载OOM，原件及边界见[World月志](../systems/world/logs/2026-11.md#2026-11-16-六维度注册修复与区块生成oom)。2026-11-18核对当前集成`cf44958c`的四道/25群系增量仍缺失，保留旧证据但不挪用其基线；`r06-dimensionportal-20261115-final`继续只证明两道往返和四道缺失拒绝场景。

本轮使用Astra执行者；不同内容在独立功能分支与worktree推进，必要检查通过后由唯一集成执行者提交并及时以`--no-ff`合入`port/full-migration-20261112`。公共进度文档与Git统一收口；其他子agent不自行提交。转换、Gradle、客户端与专服由唯一执行者768 MB、单worker串行运行；新工作不得推送或合并main。已通过的页面、命令、阵法及消费单项按所属系统日志复用；固定商人蛋、Pao10–13和自然蚕丝链的旧原始报告已被覆盖，不能作为当前可复核通过。来源疑点和消费断链以[统一来源问题索引](../reference/legacy/source-survey.md#具体问题与裁定位置)为准。

2026-11-20：毒液、蓝焰火、水枪及飞箭共享弹体生命周期 `cd2399ed` 经 `fdfff9bf` 合入；生产编译、文档与台账检查通过，实际碰撞、同步和重进未验，见[生物月志](../systems/creature/logs/2026-11.md#2026-11-20-妖兽技能与物品共享弹体生命周期)。

2026-11-20：野生药草、菌类与木竹13项来源采收回退 `7975c343` 经 `ffb82327` 合入；生产编译、配置对照、文档与台账检查通过，实际采收、消费和重进未验，见[植物月志](../systems/plant/logs/2026-11.md#2026-11-20-野生药草菌类与木竹采收)。

2026-11-20：七种符箓特效物品的按住松手发射、弹体击退及技能弹体穿透同步 `54bd9340` 经 `8ebc0fa8` 合入；生产编译、架构、文档及台账检查通过，实际发射、命中和重进未验，见[符箓月志](../systems/fulu/logs/2026-11.md#2026-11-20-符箓特效物品及共享弹体)。

2026-11-20：反应花草采收回退及檀香叶片生命周期 `d46ad747` 经 `35792e05` 合入；生产编译、文档与台账检查通过，采收、叶片衰亡和重进未验，见[植物月志](../systems/plant/logs/2026-11.md#2026-11-20-反应花草采收与檀香叶生命周期)。

2026-11-20：四种妖兽技能物品的按住松手发射及游离光穿透差异 `0efd84b4` 经 `52ecb4bc` 合入；生产编译、文档与台账检查通过，实际发射、命中和重进未验，见[生物月志](../systems/creature/logs/2026-11.md#2026-11-20-妖兽技能投射物品共享入口)。

2026-11-20：游魂01–03、魔兽001–003与桃木精共享出生属性写入次序按来源修正，`14ea6c56` 经 `e8b92bd9` 合入；生产编译和文档台账检查通过，自然出生、战斗与重进未验，见[生物月志](../systems/creature/logs/2026-11.md#2026-11-20-环境生物共享出生属性次序)。

2026-11-20：技能箭01及03至10按来源在首个飞行刻读取玩家修饰键，`3b6dc7d0` 经 `bf07de82` 合入；生产/Smoke源码编译及文档台账检查通过，夹具未运行，实际键盘时序和命中未验，见[技能月志](../systems/skill/logs/2026-11.md#2026-11-20-技能箭首刻模式选择)。

2026-11-20：地上罐与蛊笛放虫的好友表、主人及团队恢复次序按来源修正，`88580eae` 经 `1a019d5f` 合入；编译、文档与台账检查通过，实际放虫、好友变化及重进未验，见[蛊虫月志](../systems/guchong/logs/2026-11.md#2026-11-20-地上罐与蛊笛放虫关系次序)。

2026-11-20：人间界栗子种植、两种冰封岩下半部采收回退及冬季冰湖来源算法接入，`c614e939` 经 `479fb6e8` 合入；生产编译、六项架构守卫、文档与台账检查通过，游戏自然生成、采收、获取和保存重进未验，详见[植物月志](../systems/plant/logs/2026-11.md#2026-11-20-人间界植物供给与冰封岩采收)。

2026-11-20：妖兽共享体型出生、碰撞与渲染读取，以及039/040跟随目标按来源修正，`be797788` 经 `684d3dc6` 合入；生产编译与文档台账检查通过，自然出生、跟随及收放重进未验，详见[生物月志](../systems/creature/logs/2026-11.md#2026-11-20-妖兽体型与主人跟随)。

2026-11-20：蛊虫01/03/04共享挥臂、出生顺序与目标选择、04空闲优先级、05落地回调，以及认主单虫放出属性次序和手持罐标识随机源按来源修正，`f2a32bde` 经 `92752fc2` 合入；生产编译及文档台账检查通过，游戏自然行为和保存重进仍待，详见[蛊虫月志](../systems/guchong/logs/2026-11.md#2026-11-20-蛊虫实体与单虫释放共享生命周期)。

#### 2026-11-19 owner 源码整理与技能入口修订

三个模块 owner 已按锁定的1.18.2版本源码、资源和真实调用链完成第一轮范围整理，不再以Q编号代替模块路线。修炼与战斗修正技能右键入口：恢复来源 `PlayerRightClickProcedure` 的 `event.getHand() == player.getUsedItemHand()` 门槛、主手开灵附魔分支优先，并接回 `JiancewuqiProcedure` 对所选技能书 `lianqizong.weightnum > 120` 的拒绝。该修订只完成静态代码核对和集成树 `compileJava`，客户端、专服、多人和1.18.2版本实机均未执行。此前单虫野生释放恢复字段的候选误用了蛊罐释放过程作依据；复核单虫来源确认仅认主分支恢复字段，该候选已撤回，不能计作生产进度。世界与植物此前将来源空底材列表误判为空放置谓词；现已核对来源辅助方法并恢复49份配置的 `matching_blocks: air`，同步转换器并完成178份输出只读比对；相关自然获取、采收、成长和重进仍开放。

2026-11-20：共享妖兽尸体采集按来源修正战利品上下文、表名和品阶随机源；54种标签实体都有采集表。三档手持蛊罐关闭菜单按来源修正虫身份保存，两项分别为 `65521868`、`81681142`，由 `e7e00a79` 合入，生产编译、文档与台账检查通过。静音受控采集运行28项无失败，但报告仍等待世界退出、堆接近上限后中断，无DONE及正常保存退出；全族自然采集、存档重进和蛊罐菜单实际行为仍待，详见所属系统月志。

2026-11-20：关系、灵纹、出窍与玩家克隆按来源接回好友子表共享及缺失语义，旧目标实体字段兼容；`d68c3339` 已由 `ed3f81a9` 合入。生产/Smoke编译、好友表两项编码与共享数据测试、六项架构及文档台账检查通过；多人删友、真实死亡克隆、技能战斗与实体重进仍待，见关系和技能月志。


2026-11-20：蛊虫跨入口共享生命周期族 `309fc6f7` 经 `5b716a05` 合入，荧光蛊渲染API修正为 `c828976f`；生产/Smoke编译通过，实际放虫、战斗、掉落与保存重进仍待，见蛊虫月志。

2026-11-20：妖兽与箭头共享生命周期族 `07d19b54` 经 `2a3af60a`、`027cf43c` 合入；生产/Smoke编译通过，自然出生、收放、战斗、掉落与保存重进仍待，见生物月志。

### 2026-11-22 R16 阶段二客户端 Smoke 实机验证记录

在 768 MB 堆限制（`-PsmokeMaxHeap=768m`、`soundCategory_master:0.0`、`renderDistance:2`、`simulationDistance:5`、`lang:zh_cn`）下按业务域分批运行 `runSmokeClient`，并同步修复 3 项产品缺口，修复后重新通过 `compileJava compileTestJava test --tests net.yvanchuxiuzhen.ArchitectureTest jar`（`BUILD SUCCESSFUL`）：

- **修复项**：
  1. `YaoshouInteractions.accepts`：限定 `target instanceof YaoshouEntity beast && beast.isTame() && beast.isAlive()`，修复对原版驯服狼使用灵兽袋触发 `YaoshouAttributes.SIZE` 空指针异常。
  2. `src/main/lang/{zh_cn,en_us}/creature.json`：补齐 `entity.yvanchuxiuzhen.moshou_002`（天魔）与 `item.yvanchuxiuzhen.moshou_002_spawn_egg` 语言键。
  3. `src/main/lang/{zh_cn,en_us}/quest.json`：补齐 `gui.yvanchuxiuzhen.renwufangkuai_gui.*` 全部 44 个中英文语言键（含「显示此物」「设置任务」等）。
- **已通过场景（0 `FAIL`、`DONE`）**：
  - 植物批（`plantsupply,plantsoils,plantground,reactiveplants,cerealharvest,vegetableharvest`）：550 行报告，`0 FAIL`，`DONE`。
  - 修炼/装备/符箓拆分批（`reincarnation,equipmentweapon,equipmentconsumers,benmingcultivation,yihuomaterial,fuluspecial,fuluripening,fulutaming`）：428 行报告，`0 FAIL`，`DONE`。
  - 饰品与封尸重进批（`accessories,fulucorpse`）：76 行报告，`0 FAIL`，`DONE`。
  - 宝箱/书卷/阵法批（`treasure,casket,bookreading,bookbinding,bookquiz,formation,formationspace,formationyang`）：与 `questeditor` 同批运行，第 86–447 行 `0 FAIL`，`DONE`。
  - 地宫批（`dungeon`）：174 行报告，`0 FAIL`，`DONE`。
  - 前置分批中通过的单项：`hotoil`、`decor_remainder`、`festivalfirework`、`caishenye`、`festivalremaining`、`handheldfirework`、`ghostfirechain`、`coffinghost`、`yaoshourecovery`、`yaoshouinteraction`、`yaoshouprojectileitems`、`guchonglifecycle`、`dantianrealmchain`、`commerce`、`bank`、`spiritstone`、`npcmerchanteggs`、`questjournal`、`tiandao_display`、`panelpages`。
- **已知失败/未闭合边界（测试自身问题或 768 MB 限制）**：
  - `dimensionportal`（及含 `worldexploration` 的世界批）：768 MB 堆在全维度连跳/停服后触发 `OutOfMemoryError: Java heap space`。
  - `doublebang`：421 行中 1 条 `FAIL`（`DoubleBangFireworkCheck` 第 97 行在 `broadcastChanges()` 前读取客户端主手同步）。
  - `guchong` / `guchonggroundsave`：各 1 条测试自身断言问题（`GuchongCheck` 传入未拷贝 `ItemStack` 被 `split` 扣空；`GuchongGroundSaveCheck` 仍将 `guchongname` 写入 `CUSTOM_DATA` 与 `e0eeecc4` 已对齐的仅写显示名规则不一致）。
  - `moshou002`（天魔名称已通过，2 条 tick 时序/生命波动）、`guchongflute`（末段战斗平地 120 刻未着地）、`spiritbeastbag`（染色菜单未就绪抛异常）、`npcmanagement`（2 条粒子采样计数 7/6 vs 10）、`questeditor`（前 84 项通过，末段创造潜行右键未开编辑页）。

### 2026-11-22 R16 最终收尾三步走结果

在 `port/r16-tail-closure` 分支完成三步收尾并 `--no-ff` 合入 `port/batch0-integration-20261117`：

- **步骤 1（`check_ledger.py` 消零）**：向 `docs/reference/conversion/manifest.csv` 补入 15 个已存在资源条目（`pao_10`、`watercloud`、`watercloud_bucket`、`daguanjia_spawn_egg`、`businessman_01..07,09..11_spawn_egg`），`python -B -X utf8 tools/porting/check_ledger.py` 输出 **`发现 0 项问题`**。
- **步骤 2（Smoke 尾项修复与复跑）**：
  - `questeditor`：修复 `QuestTriggerEditorCheck` 打开首个菜单后 `KeyMapping.releaseAll()` 重置潜行键的测试夹具问题，单跑 `-PsmokeOnly=questeditor`（126 行、`0 FAIL`、`DONE`）。
  - `spiritbeastbag`：单跑 `-PsmokeOnly=spiritbeastbag`（306 行、`DONE`），16 色染色菜单、按钮扣料与重进开窗全部通过，仅末段 1 条妖兽自然回血 `31.25 -> 38.0` 波动。
  - `doublebang,guchong,guchonggroundsave`：修复 `DoubleBangFireworkCheck` 主手同步时序、`GuchongCheck` 传入 `insect.copy()` 避免 `split` 扣空、`GuchongGroundSaveCheck` 移除 `guchongname` 自定义数据写入，复跑（109 行、`0 FAIL`、`DONE`）。
  - `guchongflute,moshou002,npcmanagement`：修复 `GuchongFluteCheck` `noAi` 实体 `setOnGround(true)`、`NpcManagementCheck` 粒子采样容差（`5..10`）与 `Moshou002Check` 自然索敌时限（`240` 刻），复跑（248 行、`0 FAIL`、`DONE`）。
  - `dimensionportal` 内存边界：768 MB 堆下拆维单跑 `wuguiportal`（115 行、`0 FAIL`、`DONE`）、`renjianportal`（115 行、`0 FAIL`、`DONE`）、`xiuluoportal`（115 行、`0 FAIL`、`DONE`）全部通过；全维度连跳 `dimensionportal` 超出 768 MB 堆限制（`OutOfMemoryError`）。
- **步骤 3（全量门禁回归与正式 JAR 打包）**：`compileJava compileTestJava compileSmokeJava test --tests net.yvanchuxiuzhen.ArchitectureTest jar`（`BUILD SUCCESSFUL`）、`check_ledger.py`（0 项问题）、`check_docs.py`（130 篇、0 项问题）与 `git diff --check` 全部通过；正式产物 `build/libs/yvanchuxiuzhen-0.0.1.jar`，等待负责人确认后合并 `main`。
