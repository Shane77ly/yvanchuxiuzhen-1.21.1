package net.yvanchuxiuzhen.system.xiulian.api;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * 玩家先天体质、丹田已开启体质列表、属性修正字典、五行击杀统计与各系统运行时状态的强类型载体。
 */
public final class ConstitutionState {

    /** 丹田开启体质列表、分页游标及金丹/元婴展示信息。 */
    public record DantianState(
            List<ConstitutionEntry> openedConstitutions,
            int coreId,
            int nascentSoulId,
            double constitutionCount,
            int page,
            int maxPage,
            List<Integer> sortedIds,
            List<Integer> displayRowIds,
            boolean benmingVisible
    ) {
        public static final DantianState EMPTY = new DantianState(
                List.of(), 0, 0, 0, 0, 0, List.of(), List.of(), false);
        public static final Codec<DantianState> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                ConstitutionEntry.CODEC.listOf().optionalFieldOf("opened", List.of()).forGetter(DantianState::openedConstitutions),
                Codec.INT.optionalFieldOf("core_id", 0).forGetter(DantianState::coreId),
                Codec.INT.optionalFieldOf("nascent_soul_id", 0).forGetter(DantianState::nascentSoulId),
                Codec.DOUBLE.optionalFieldOf("constitution_count", 0.0).forGetter(DantianState::constitutionCount),
                Codec.INT.optionalFieldOf("page", 0).forGetter(DantianState::page),
                Codec.INT.optionalFieldOf("max_page", 0).forGetter(DantianState::maxPage),
                Codec.INT.listOf().optionalFieldOf("sorted_ids", List.of()).forGetter(DantianState::sortedIds),
                Codec.INT.listOf().optionalFieldOf("display_row_ids", List.of()).forGetter(DantianState::displayRowIds),
                Codec.BOOL.optionalFieldOf("benming_visible", false).forGetter(DantianState::benmingVisible)
        ).apply(instance, DantianState::new));

        public DantianState {
            openedConstitutions = List.copyOf(openedConstitutions);
            sortedIds = List.copyOf(sortedIds);
            displayRowIds = List.copyOf(displayRowIds);
        }

        public boolean hasConstitution(int id) {
            for (ConstitutionEntry entry : openedConstitutions) {
                if (entry.id() == id) {
                    return true;
                }
            }
            return false;
        }

        public int displayRowId(int oneBasedRow) {
            int idx = oneBasedRow - 1;
            return idx >= 0 && idx < displayRowIds.size() ? displayRowIds.get(idx) : 0;
        }

        public DantianState withOpenedConstitution(int id, boolean opened) {
            if (id <= 0) {
                return this;
            }
            List<ConstitutionEntry> next = new ArrayList<>(openedConstitutions);
            if (opened) {
                if (!hasConstitution(id)) {
                    next.add(new ConstitutionEntry(id));
                }
            } else {
                next.removeIf(entry -> entry.id() == id);
            }
            return new DantianState(next, coreId, nascentSoulId, constitutionCount, page, maxPage,
                    sortedIds, displayRowIds, benmingVisible);
        }

        public DantianState withCoreId(int value) {
            return new DantianState(openedConstitutions, value, nascentSoulId, constitutionCount, page, maxPage,
                    sortedIds, displayRowIds, benmingVisible);
        }

        public DantianState withNascentSoulId(int value) {
            return new DantianState(openedConstitutions, coreId, value, constitutionCount, page, maxPage,
                    sortedIds, displayRowIds, benmingVisible);
        }

        public DantianState withConstitutionCount(double value) {
            return new DantianState(openedConstitutions, coreId, nascentSoulId, value, page, maxPage,
                    sortedIds, displayRowIds, benmingVisible);
        }

        public DantianState withPages(int nextPage, int nextMaxPage) {
            return new DantianState(openedConstitutions, coreId, nascentSoulId, constitutionCount, nextPage, nextMaxPage,
                    sortedIds, displayRowIds, benmingVisible);
        }

        public DantianState withSortedAndDisplayed(List<Integer> nextSorted, List<Integer> nextDisplay) {
            return new DantianState(openedConstitutions, coreId, nascentSoulId, constitutionCount, page, maxPage,
                    nextSorted, nextDisplay, benmingVisible);
        }

        public DantianState withDisplayRowIds(List<Integer> nextDisplay) {
            return new DantianState(openedConstitutions, coreId, nascentSoulId, constitutionCount, page, maxPage,
                    sortedIds, nextDisplay, benmingVisible);
        }

        public DantianState withBenmingVisible(boolean visible) {
            return new DantianState(openedConstitutions, coreId, nascentSoulId, constitutionCount, page, maxPage,
                    sortedIds, displayRowIds, visible);
        }
    }

    /** 开局灵根与体质锁定状态。 */
    public record BirthLocks(
            boolean lockGold,
            boolean lockWater,
            boolean lockTree,
            boolean lockFire,
            boolean lockSoil,
            boolean constitutionLock,
            double extraLocks
    ) {
        public static final BirthLocks EMPTY = new BirthLocks(false, false, false, false, false, false, 0);
        public static final Codec<BirthLocks> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                Codec.BOOL.optionalFieldOf("lock_gold", false).forGetter(BirthLocks::lockGold),
                Codec.BOOL.optionalFieldOf("lock_water", false).forGetter(BirthLocks::lockWater),
                Codec.BOOL.optionalFieldOf("lock_tree", false).forGetter(BirthLocks::lockTree),
                Codec.BOOL.optionalFieldOf("lock_fire", false).forGetter(BirthLocks::lockFire),
                Codec.BOOL.optionalFieldOf("lock_soil", false).forGetter(BirthLocks::lockSoil),
                Codec.BOOL.optionalFieldOf("constitution_lock", false).forGetter(BirthLocks::constitutionLock),
                Codec.DOUBLE.optionalFieldOf("extra_locks", 0.0).forGetter(BirthLocks::extraLocks)
        ).apply(instance, BirthLocks::new));

        public boolean isRootLocked(CultivationValue root) {
            return switch (root) {
                case ROOT_GOLD -> lockGold;
                case ROOT_WATER -> lockWater;
                case ROOT_TREE -> lockTree;
                case ROOT_FIRE -> lockFire;
                case ROOT_SOIL -> lockSoil;
                default -> false;
            };
        }

        public BirthLocks withRootLocked(CultivationValue root, boolean locked) {
            return switch (root) {
                case ROOT_GOLD -> new BirthLocks(locked, lockWater, lockTree, lockFire, lockSoil, constitutionLock, extraLocks);
                case ROOT_WATER -> new BirthLocks(lockGold, locked, lockTree, lockFire, lockSoil, constitutionLock, extraLocks);
                case ROOT_TREE -> new BirthLocks(lockGold, lockWater, locked, lockFire, lockSoil, constitutionLock, extraLocks);
                case ROOT_FIRE -> new BirthLocks(lockGold, lockWater, lockTree, locked, lockSoil, constitutionLock, extraLocks);
                case ROOT_SOIL -> new BirthLocks(lockGold, lockWater, lockTree, lockFire, locked, constitutionLock, extraLocks);
                default -> this;
            };
        }

        public BirthLocks withConstitutionLock(boolean locked) {
            return new BirthLocks(lockGold, lockWater, lockTree, lockFire, lockSoil, locked, extraLocks);
        }

        public BirthLocks withExtraLocks(double value) {
            return new BirthLocks(lockGold, lockWater, lockTree, lockFire, lockSoil, constitutionLock, value);
        }
    }

    /** 单个五行要素的击杀数与熟练度积分。 */
    public record ElementKillCount(double kills, double points) {
        public static final ElementKillCount EMPTY = new ElementKillCount(0, 0);
        public static final Codec<ElementKillCount> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                Codec.DOUBLE.optionalFieldOf("kills", 0.0).forGetter(ElementKillCount::kills),
                Codec.DOUBLE.optionalFieldOf("points", 0.0).forGetter(ElementKillCount::points)
        ).apply(instance, ElementKillCount::new));

        public boolean isEmpty() {
            return kills == 0 && points == 0;
        }
    }

    /** 玩家符箓持续效果状态。 */
    public record FuluPlayerState(
            double activeCount,
            double fireballLevel,
            Map<FuluEffectKey, FuluEffectSlot> effects
    ) {
        public static final FuluPlayerState EMPTY = new FuluPlayerState(0, 0, Map.of());
        public static final Codec<FuluPlayerState> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                Codec.DOUBLE.optionalFieldOf("active_count", 0.0).forGetter(FuluPlayerState::activeCount),
                Codec.DOUBLE.optionalFieldOf("fireball_level", 0.0).forGetter(FuluPlayerState::fireballLevel),
                Codec.unboundedMap(FuluEffectKey.CODEC, FuluEffectSlot.CODEC).optionalFieldOf("effects", Map.of()).forGetter(FuluPlayerState::effects)
        ).apply(instance, FuluPlayerState::new));

        public FuluPlayerState {
            effects = Map.copyOf(effects);
        }

        public FuluEffectSlot slot(FuluEffectKey key) {
            return key == null ? FuluEffectSlot.EMPTY : effects.getOrDefault(key, FuluEffectSlot.EMPTY);
        }

        public FuluPlayerState withActiveCount(double count) {
            return new FuluPlayerState(count, fireballLevel, effects);
        }

        public FuluPlayerState withFireballLevel(double grade) {
            return new FuluPlayerState(activeCount, grade, effects);
        }

        public FuluPlayerState withSlot(FuluEffectKey key, FuluEffectSlot slot) {
            if (key == null) {
                return this;
            }
            Map<FuluEffectKey, FuluEffectSlot> next = effects.isEmpty() ? new EnumMap<>(FuluEffectKey.class) : new EnumMap<>(effects);
            if (slot.isEmpty()) next.remove(key);
            else next.put(key, slot);
            return new FuluPlayerState(activeCount, fireballLevel, next);
        }

        public FuluPlayerState clearAllActiveFlags() {
            Map<FuluEffectKey, FuluEffectSlot> next = new EnumMap<>(FuluEffectKey.class);
            effects.forEach((key, slot) -> {
                FuluEffectSlot updated = new FuluEffectSlot(false, slot.level(), slot.tick(), slot.volleyTick());
                if (!updated.isEmpty()) {
                    next.put(key, updated);
                }
            });
            return new FuluPlayerState(activeCount, fireballLevel, next);
        }
    }

    /** 升级界面的十行展示文本。 */
    public record LevelUpDisplay(List<String> lines) {
        public static final LevelUpDisplay EMPTY = new LevelUpDisplay(List.of());
        public static final Codec<LevelUpDisplay> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                Codec.STRING.listOf().optionalFieldOf("lines", List.of()).forGetter(LevelUpDisplay::lines)
        ).apply(instance, LevelUpDisplay::new));

        public LevelUpDisplay {
            lines = List.copyOf(lines);
        }

        public String line(int oneBased) {
            int idx = oneBased - 1;
            return idx >= 0 && idx < lines.size() ? lines.get(idx) : "";
        }

        public LevelUpDisplay withLine(int oneBased, String text) {
            int idx = oneBased - 1;
            if (idx < 0 || idx >= 10) {
                return this;
            }
            List<String> next = new ArrayList<>(10);
            for (int i = 0; i < 10; i++) {
                next.add(i < lines.size() ? lines.get(i) : "");
            }
            next.set(idx, text == null ? "" : text);
            return new LevelUpDisplay(next);
        }
    }

    /** 木人桩界面展示用防御快照。 */
    public record DummyDefense(double attackDef, double manaDef, double soulDef) {
        public static final DummyDefense EMPTY = new DummyDefense(0, 0, 0);
        public static final Codec<DummyDefense> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                Codec.DOUBLE.optionalFieldOf("attack_def", 0.0).forGetter(DummyDefense::attackDef),
                Codec.DOUBLE.optionalFieldOf("mana_def", 0.0).forGetter(DummyDefense::manaDef),
                Codec.DOUBLE.optionalFieldOf("soul_def", 0.0).forGetter(DummyDefense::soulDef)
        ).apply(instance, DummyDefense::new));

        public double byIndex(int index) {
            return switch (index) {
                case 0 -> attackDef;
                case 1 -> manaDef;
                case 2 -> soulDef;
                default -> 0;
            };
        }

        public DummyDefense withIndex(int index, double value) {
            return switch (index) {
                case 0 -> new DummyDefense(value, manaDef, soulDef);
                case 1 -> new DummyDefense(attackDef, value, soulDef);
                case 2 -> new DummyDefense(attackDef, manaDef, value);
                default -> this;
            };
        }
    }

    /** 修炼周期、闭关切换、渡劫标记与装备冷却状态。 */
    public record CultivationSchedule(
            double timer,
            double cultivationCooldown,
            double demonCooldown,
            double retreatDays,
            String switchMode,
            String dailyDate,
            double dailyExperience,
            boolean immediateBreakthrough,
            boolean skipTribulation,
            boolean ascensionToken,
            boolean traveledBefore,
            boolean benmingCastToggle,
            double whiskCooldown,
            double accessoryTick
    ) {
        public static final CultivationSchedule EMPTY = new CultivationSchedule(
                0, 0, 0, 0, "", "", 0, false, false, false, false, false, 0, 0);
        public static final Codec<CultivationSchedule> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                Codec.DOUBLE.optionalFieldOf("timer", 0.0).forGetter(CultivationSchedule::timer),
                Codec.DOUBLE.optionalFieldOf("cultivation_cooldown", 0.0).forGetter(CultivationSchedule::cultivationCooldown),
                Codec.DOUBLE.optionalFieldOf("demon_cooldown", 0.0).forGetter(CultivationSchedule::demonCooldown),
                Codec.DOUBLE.optionalFieldOf("retreat_days", 0.0).forGetter(CultivationSchedule::retreatDays),
                Codec.STRING.optionalFieldOf("switch_mode", "").forGetter(CultivationSchedule::switchMode),
                Codec.STRING.optionalFieldOf("daily_date", "").forGetter(CultivationSchedule::dailyDate),
                Codec.DOUBLE.optionalFieldOf("daily_experience", 0.0).forGetter(CultivationSchedule::dailyExperience),
                Codec.BOOL.optionalFieldOf("immediate_breakthrough", false).forGetter(CultivationSchedule::immediateBreakthrough),
                Codec.BOOL.optionalFieldOf("skip_tribulation", false).forGetter(CultivationSchedule::skipTribulation),
                Codec.BOOL.optionalFieldOf("ascension_token", false).forGetter(CultivationSchedule::ascensionToken),
                Codec.BOOL.optionalFieldOf("traveled_before", false).forGetter(CultivationSchedule::traveledBefore),
                Codec.BOOL.optionalFieldOf("benming_cast_toggle", false).forGetter(CultivationSchedule::benmingCastToggle),
                Codec.DOUBLE.optionalFieldOf("whisk_cooldown", 0.0).forGetter(CultivationSchedule::whiskCooldown),
                Codec.DOUBLE.optionalFieldOf("accessory_tick", 0.0).forGetter(CultivationSchedule::accessoryTick)
        ).apply(instance, CultivationSchedule::new));

        public CultivationSchedule withTimer(double v) {
            return new CultivationSchedule(v, cultivationCooldown, demonCooldown, retreatDays, switchMode, dailyDate,
                    dailyExperience, immediateBreakthrough, skipTribulation, ascensionToken, traveledBefore, benmingCastToggle, whiskCooldown, accessoryTick);
        }

        public CultivationSchedule withCultivationCooldown(double v) {
            return new CultivationSchedule(timer, v, demonCooldown, retreatDays, switchMode, dailyDate,
                    dailyExperience, immediateBreakthrough, skipTribulation, ascensionToken, traveledBefore, benmingCastToggle, whiskCooldown, accessoryTick);
        }

        public CultivationSchedule withDemonCooldown(double v) {
            return new CultivationSchedule(timer, cultivationCooldown, v, retreatDays, switchMode, dailyDate,
                    dailyExperience, immediateBreakthrough, skipTribulation, ascensionToken, traveledBefore, benmingCastToggle, whiskCooldown, accessoryTick);
        }

        public CultivationSchedule withRetreatDays(double v) {
            return new CultivationSchedule(timer, cultivationCooldown, demonCooldown, v, switchMode, dailyDate,
                    dailyExperience, immediateBreakthrough, skipTribulation, ascensionToken, traveledBefore, benmingCastToggle, whiskCooldown, accessoryTick);
        }

        public CultivationSchedule withSwitchMode(String v) {
            return new CultivationSchedule(timer, cultivationCooldown, demonCooldown, retreatDays, v == null ? "" : v, dailyDate,
                    dailyExperience, immediateBreakthrough, skipTribulation, ascensionToken, traveledBefore, benmingCastToggle, whiskCooldown, accessoryTick);
        }

        public CultivationSchedule withDailyDate(String v) {
            return new CultivationSchedule(timer, cultivationCooldown, demonCooldown, retreatDays, switchMode, v == null ? "" : v,
                    dailyExperience, immediateBreakthrough, skipTribulation, ascensionToken, traveledBefore, benmingCastToggle, whiskCooldown, accessoryTick);
        }

        public CultivationSchedule withDailyExperience(double v) {
            return new CultivationSchedule(timer, cultivationCooldown, demonCooldown, retreatDays, switchMode, dailyDate,
                    v, immediateBreakthrough, skipTribulation, ascensionToken, traveledBefore, benmingCastToggle, whiskCooldown, accessoryTick);
        }

        public CultivationSchedule withImmediateBreakthrough(boolean v) {
            return new CultivationSchedule(timer, cultivationCooldown, demonCooldown, retreatDays, switchMode, dailyDate,
                    dailyExperience, v, skipTribulation, ascensionToken, traveledBefore, benmingCastToggle, whiskCooldown, accessoryTick);
        }

        public CultivationSchedule withSkipTribulation(boolean v) {
            return new CultivationSchedule(timer, cultivationCooldown, demonCooldown, retreatDays, switchMode, dailyDate,
                    dailyExperience, immediateBreakthrough, v, ascensionToken, traveledBefore, benmingCastToggle, whiskCooldown, accessoryTick);
        }

        public CultivationSchedule withAscensionToken(boolean v) {
            return new CultivationSchedule(timer, cultivationCooldown, demonCooldown, retreatDays, switchMode, dailyDate,
                    dailyExperience, immediateBreakthrough, skipTribulation, v, traveledBefore, benmingCastToggle, whiskCooldown, accessoryTick);
        }

        public CultivationSchedule withTraveledBefore(boolean v) {
            return new CultivationSchedule(timer, cultivationCooldown, demonCooldown, retreatDays, switchMode, dailyDate,
                    dailyExperience, immediateBreakthrough, skipTribulation, ascensionToken, v, benmingCastToggle, whiskCooldown, accessoryTick);
        }

        public CultivationSchedule withBenmingCastToggle(boolean v) {
            return new CultivationSchedule(timer, cultivationCooldown, demonCooldown, retreatDays, switchMode, dailyDate,
                    dailyExperience, immediateBreakthrough, skipTribulation, ascensionToken, traveledBefore, v, whiskCooldown, accessoryTick);
        }

        public CultivationSchedule withWhiskCooldown(double v) {
            return new CultivationSchedule(timer, cultivationCooldown, demonCooldown, retreatDays, switchMode, dailyDate,
                    dailyExperience, immediateBreakthrough, skipTribulation, ascensionToken, traveledBefore, benmingCastToggle, v, accessoryTick);
        }

        public CultivationSchedule withAccessoryTick(double v) {
            return new CultivationSchedule(timer, cultivationCooldown, demonCooldown, retreatDays, switchMode, dailyDate,
                    dailyExperience, immediateBreakthrough, skipTribulation, ascensionToken, traveledBefore, benmingCastToggle, whiskCooldown, v);
        }
    }

    /** 异火、毒药累积、酒酿、自爆与奇遇等运行时状态。 */
    public record RuntimeEffects(
            double yihuoTimer,
            double yihuoShots,
            String fireAttackUuid,
            String fireTeam,
            String targetUuid,
            boolean slownessProcessed,
            boolean gunStuck,
            double dimensionOrigin,
            double fortuneChance,
            double fortuneEventId,
            double miasmaLevel,
            double dayDeathLevel,
            double corpsePoisonLevel,
            double wineAge,
            String wineItemId,
            SelfDestructState selfDestruct
    ) {
        public record SelfDestructState(double count, double cost) {
            public static final SelfDestructState EMPTY = new SelfDestructState(0, 0);
            public static final Codec<SelfDestructState> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                    Codec.DOUBLE.optionalFieldOf("count", 0.0).forGetter(SelfDestructState::count),
                    Codec.DOUBLE.optionalFieldOf("cost", 0.0).forGetter(SelfDestructState::cost)
            ).apply(instance, SelfDestructState::new));
        }

        public static final RuntimeEffects EMPTY = new RuntimeEffects(
                0, 0, "", "", "", false, false, 0, 0, 0, 0, 0, 0, 0, "", SelfDestructState.EMPTY);
        public static final Codec<RuntimeEffects> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                Codec.DOUBLE.optionalFieldOf("yihuo_timer", 0.0).forGetter(RuntimeEffects::yihuoTimer),
                Codec.DOUBLE.optionalFieldOf("yihuo_shots", 0.0).forGetter(RuntimeEffects::yihuoShots),
                Codec.STRING.optionalFieldOf("fire_attack_uuid", "").forGetter(RuntimeEffects::fireAttackUuid),
                Codec.STRING.optionalFieldOf("fire_team", "").forGetter(RuntimeEffects::fireTeam),
                Codec.STRING.optionalFieldOf("target_uuid", "").forGetter(RuntimeEffects::targetUuid),
                Codec.BOOL.optionalFieldOf("slowness_processed", false).forGetter(RuntimeEffects::slownessProcessed),
                Codec.BOOL.optionalFieldOf("gun_stuck", false).forGetter(RuntimeEffects::gunStuck),
                Codec.DOUBLE.optionalFieldOf("dimension_origin", 0.0).forGetter(RuntimeEffects::dimensionOrigin),
                Codec.DOUBLE.optionalFieldOf("fortune_chance", 0.0).forGetter(RuntimeEffects::fortuneChance),
                Codec.DOUBLE.optionalFieldOf("fortune_event_id", 0.0).forGetter(RuntimeEffects::fortuneEventId),
                Codec.DOUBLE.optionalFieldOf("miasma_level", 0.0).forGetter(RuntimeEffects::miasmaLevel),
                Codec.DOUBLE.optionalFieldOf("day_death_level", 0.0).forGetter(RuntimeEffects::dayDeathLevel),
                Codec.DOUBLE.optionalFieldOf("corpse_poison_level", 0.0).forGetter(RuntimeEffects::corpsePoisonLevel),
                Codec.DOUBLE.optionalFieldOf("wine_age", 0.0).forGetter(RuntimeEffects::wineAge),
                Codec.STRING.optionalFieldOf("wine_item_id", "").forGetter(RuntimeEffects::wineItemId),
                SelfDestructState.CODEC.optionalFieldOf("self_destruct", SelfDestructState.EMPTY).forGetter(RuntimeEffects::selfDestruct)
        ).apply(instance, RuntimeEffects::new));

        public double selfDestructCount() {
            return selfDestruct.count();
        }

        public double selfDestructCost() {
            return selfDestruct.cost();
        }

        public RuntimeEffects withYihuo(double timer, double shots) {
            return new RuntimeEffects(timer, shots, fireAttackUuid, fireTeam, targetUuid, slownessProcessed, gunStuck,
                    dimensionOrigin, fortuneChance, fortuneEventId, miasmaLevel, dayDeathLevel, corpsePoisonLevel,
                    wineAge, wineItemId, selfDestruct);
        }

        public RuntimeEffects withFireMark(String uuid, String team) {
            return new RuntimeEffects(yihuoTimer, yihuoShots, uuid == null ? "" : uuid, team == null ? "" : team, targetUuid,
                    slownessProcessed, gunStuck, dimensionOrigin, fortuneChance, fortuneEventId, miasmaLevel, dayDeathLevel,
                    corpsePoisonLevel, wineAge, wineItemId, selfDestruct);
        }

        public RuntimeEffects withTargetUuid(String v) {
            return new RuntimeEffects(yihuoTimer, yihuoShots, fireAttackUuid, fireTeam, v == null ? "" : v, slownessProcessed, gunStuck,
                    dimensionOrigin, fortuneChance, fortuneEventId, miasmaLevel, dayDeathLevel, corpsePoisonLevel,
                    wineAge, wineItemId, selfDestruct);
        }

        public RuntimeEffects withSlownessProcessed(boolean v) {
            return new RuntimeEffects(yihuoTimer, yihuoShots, fireAttackUuid, fireTeam, targetUuid, v, gunStuck,
                    dimensionOrigin, fortuneChance, fortuneEventId, miasmaLevel, dayDeathLevel, corpsePoisonLevel,
                    wineAge, wineItemId, selfDestruct);
        }

        public RuntimeEffects withGunStuck(boolean v) {
            return new RuntimeEffects(yihuoTimer, yihuoShots, fireAttackUuid, fireTeam, targetUuid, slownessProcessed, v,
                    dimensionOrigin, fortuneChance, fortuneEventId, miasmaLevel, dayDeathLevel, corpsePoisonLevel,
                    wineAge, wineItemId, selfDestruct);
        }

        public RuntimeEffects withDimensionOrigin(double v) {
            return new RuntimeEffects(yihuoTimer, yihuoShots, fireAttackUuid, fireTeam, targetUuid, slownessProcessed, gunStuck,
                    v, fortuneChance, fortuneEventId, miasmaLevel, dayDeathLevel, corpsePoisonLevel,
                    wineAge, wineItemId, selfDestruct);
        }

        public RuntimeEffects withFortune(double chance, double eventId) {
            return new RuntimeEffects(yihuoTimer, yihuoShots, fireAttackUuid, fireTeam, targetUuid, slownessProcessed, gunStuck,
                    dimensionOrigin, chance, eventId, miasmaLevel, dayDeathLevel, corpsePoisonLevel,
                    wineAge, wineItemId, selfDestruct);
        }

        public RuntimeEffects withMiasmaLevel(double v) {
            return new RuntimeEffects(yihuoTimer, yihuoShots, fireAttackUuid, fireTeam, targetUuid, slownessProcessed, gunStuck,
                    dimensionOrigin, fortuneChance, fortuneEventId, v, dayDeathLevel, corpsePoisonLevel,
                    wineAge, wineItemId, selfDestruct);
        }

        public RuntimeEffects withDayDeathLevel(double v) {
            return new RuntimeEffects(yihuoTimer, yihuoShots, fireAttackUuid, fireTeam, targetUuid, slownessProcessed, gunStuck,
                    dimensionOrigin, fortuneChance, fortuneEventId, miasmaLevel, v, corpsePoisonLevel,
                    wineAge, wineItemId, selfDestruct);
        }

        public RuntimeEffects withCorpsePoisonLevel(double v) {
            return new RuntimeEffects(yihuoTimer, yihuoShots, fireAttackUuid, fireTeam, targetUuid, slownessProcessed, gunStuck,
                    dimensionOrigin, fortuneChance, fortuneEventId, miasmaLevel, dayDeathLevel, v,
                    wineAge, wineItemId, selfDestruct);
        }

        public RuntimeEffects withWine(String itemId, double age) {
            return new RuntimeEffects(yihuoTimer, yihuoShots, fireAttackUuid, fireTeam, targetUuid, slownessProcessed, gunStuck,
                    dimensionOrigin, fortuneChance, fortuneEventId, miasmaLevel, dayDeathLevel, corpsePoisonLevel,
                    age, itemId == null ? "" : itemId, selfDestruct);
        }

        public RuntimeEffects withSelfDestruct(double count, double cost) {
            return new RuntimeEffects(yihuoTimer, yihuoShots, fireAttackUuid, fireTeam, targetUuid, slownessProcessed, gunStuck,
                    dimensionOrigin, fortuneChance, fortuneEventId, miasmaLevel, dayDeathLevel, corpsePoisonLevel,
                    wineAge, wineItemId, new SelfDestructState(count, cost));
        }
    }

    /** 弓箭蓄力、身法飞行与元婴出窍位置状态。 */
    public record MovementFlight(
            double drawTicks,
            boolean fullCharge,
            boolean arrowSkill,
            boolean swoopActive,
            double swoopSpeed,
            double superJet,
            double flyDrainTick,
            boolean airStep,
            boolean yuanyingOut,
            double chuqiaoX,
            double chuqiaoY,
            double chuqiaoZ,
            String chuqiaoMode
    ) {
        public static final MovementFlight EMPTY = new MovementFlight(
                0, false, false, false, 0, 0, 0, false, false, 0, 0, 0, "");
        public static final Codec<MovementFlight> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                Codec.DOUBLE.optionalFieldOf("draw_ticks", 0.0).forGetter(MovementFlight::drawTicks),
                Codec.BOOL.optionalFieldOf("full_charge", false).forGetter(MovementFlight::fullCharge),
                Codec.BOOL.optionalFieldOf("arrow_skill", false).forGetter(MovementFlight::arrowSkill),
                Codec.BOOL.optionalFieldOf("swoop_active", false).forGetter(MovementFlight::swoopActive),
                Codec.DOUBLE.optionalFieldOf("swoop_speed", 0.0).forGetter(MovementFlight::swoopSpeed),
                Codec.DOUBLE.optionalFieldOf("super_jet", 0.0).forGetter(MovementFlight::superJet),
                Codec.DOUBLE.optionalFieldOf("fly_drain_tick", 0.0).forGetter(MovementFlight::flyDrainTick),
                Codec.BOOL.optionalFieldOf("air_step", false).forGetter(MovementFlight::airStep),
                Codec.BOOL.optionalFieldOf("yuanying_out", false).forGetter(MovementFlight::yuanyingOut),
                Codec.DOUBLE.optionalFieldOf("chuqiao_x", 0.0).forGetter(MovementFlight::chuqiaoX),
                Codec.DOUBLE.optionalFieldOf("chuqiao_y", 0.0).forGetter(MovementFlight::chuqiaoY),
                Codec.DOUBLE.optionalFieldOf("chuqiao_z", 0.0).forGetter(MovementFlight::chuqiaoZ),
                Codec.STRING.optionalFieldOf("chuqiao_mode", "").forGetter(MovementFlight::chuqiaoMode)
        ).apply(instance, MovementFlight::new));

        public MovementFlight withDrawTicks(double v) {
            return new MovementFlight(v, fullCharge, arrowSkill, swoopActive, swoopSpeed, superJet,
                    flyDrainTick, airStep, yuanyingOut, chuqiaoX, chuqiaoY, chuqiaoZ, chuqiaoMode);
        }

        public MovementFlight withBowFlags(boolean nextArrowSkill, boolean nextFullCharge) {
            return new MovementFlight(drawTicks, nextFullCharge, nextArrowSkill, swoopActive, swoopSpeed, superJet,
                    flyDrainTick, airStep, yuanyingOut, chuqiaoX, chuqiaoY, chuqiaoZ, chuqiaoMode);
        }

        public MovementFlight withSwoop(boolean active, double speed, double jet) {
            return new MovementFlight(drawTicks, fullCharge, arrowSkill, active, speed, jet,
                    flyDrainTick, airStep, yuanyingOut, chuqiaoX, chuqiaoY, chuqiaoZ, chuqiaoMode);
        }

        public MovementFlight withFlyDrainTick(double v) {
            return new MovementFlight(drawTicks, fullCharge, arrowSkill, swoopActive, swoopSpeed, superJet,
                    v, airStep, yuanyingOut, chuqiaoX, chuqiaoY, chuqiaoZ, chuqiaoMode);
        }

        public MovementFlight withAirStep(boolean v) {
            return new MovementFlight(drawTicks, fullCharge, arrowSkill, swoopActive, swoopSpeed, superJet,
                    flyDrainTick, v, yuanyingOut, chuqiaoX, chuqiaoY, chuqiaoZ, chuqiaoMode);
        }

        public MovementFlight withYuanyingOrigin(boolean out, double x, double y, double z, String mode) {
            return new MovementFlight(drawTicks, fullCharge, arrowSkill, swoopActive, swoopSpeed, superJet,
                    flyDrainTick, airStep, out, x, y, z, mode == null ? "" : mode);
        }
    }

    public static final Codec<ConstitutionState> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            DantianState.CODEC.optionalFieldOf("dantian", DantianState.EMPTY).forGetter(s -> s.dantian),
            BirthLocks.CODEC.optionalFieldOf("locks", BirthLocks.EMPTY).forGetter(s -> s.locks),
            Codec.unboundedMap(ConstitutionModifier.CODEC, Codec.DOUBLE).optionalFieldOf("modifiers", Map.of()).forGetter(s -> s.modifiers),
            Codec.unboundedMap(KillElement.CODEC, ElementKillCount.CODEC).optionalFieldOf("kill_stats", Map.of()).forGetter(s -> s.killStats),
            FuluPlayerState.CODEC.optionalFieldOf("fulu", FuluPlayerState.EMPTY).forGetter(s -> s.fulu),
            LevelUpDisplay.CODEC.optionalFieldOf("level_up", LevelUpDisplay.EMPTY).forGetter(s -> s.levelUp),
            DummyDefense.CODEC.optionalFieldOf("dummy", DummyDefense.EMPTY).forGetter(s -> s.dummy),
            CultivationSchedule.CODEC.optionalFieldOf("schedule", CultivationSchedule.EMPTY).forGetter(s -> s.schedule),
            RuntimeEffects.CODEC.optionalFieldOf("effects", RuntimeEffects.EMPTY).forGetter(s -> s.effects),
            MovementFlight.CODEC.optionalFieldOf("movement", MovementFlight.EMPTY).forGetter(s -> s.movement)
    ).apply(instance, ConstitutionState::new));

    private DantianState dantian;
    private BirthLocks locks;
    private final Map<ConstitutionModifier, Double> modifiers = new EnumMap<>(ConstitutionModifier.class);
    private final Map<KillElement, ElementKillCount> killStats = new EnumMap<>(KillElement.class);
    private FuluPlayerState fulu;
    private LevelUpDisplay levelUp;
    private DummyDefense dummy;
    private CultivationSchedule schedule;
    private RuntimeEffects effects;
    private MovementFlight movement;

    public ConstitutionState() {
        this.dantian = DantianState.EMPTY;
        this.locks = BirthLocks.EMPTY;
        this.fulu = FuluPlayerState.EMPTY;
        this.levelUp = LevelUpDisplay.EMPTY;
        this.dummy = DummyDefense.EMPTY;
        this.schedule = CultivationSchedule.EMPTY;
        this.effects = RuntimeEffects.EMPTY;
        this.movement = MovementFlight.EMPTY;
    }

    private ConstitutionState(
            DantianState dantian,
            BirthLocks locks,
            Map<ConstitutionModifier, Double> modifiers,
            Map<KillElement, ElementKillCount> killStats,
            FuluPlayerState fulu,
            LevelUpDisplay levelUp,
            DummyDefense dummy,
            CultivationSchedule schedule,
            RuntimeEffects effects,
            MovementFlight movement
    ) {
        this.dantian = dantian;
        this.locks = locks;
        modifiers.forEach(this::setModifier);
        killStats.forEach((element, count) -> {
            if (!count.isEmpty()) {
                this.killStats.put(element, count);
            }
        });
        this.fulu = fulu;
        this.levelUp = levelUp;
        this.dummy = dummy;
        this.schedule = schedule;
        this.effects = effects;
        this.movement = movement;
    }

    public DantianState dantian() {
        return dantian;
    }

    public void setDantian(DantianState value) {
        this.dantian = value;
    }

    public BirthLocks locks() {
        return locks;
    }

    public void setLocks(BirthLocks value) {
        this.locks = value;
    }

    public double modifier(ConstitutionModifier modifier) {
        return modifiers.getOrDefault(modifier, 0.0);
    }

    public void setModifier(ConstitutionModifier modifier, double value) {
        if (value == 0.0) {
            modifiers.remove(modifier);
        } else {
            modifiers.put(modifier, value);
        }
    }

    public void addModifier(ConstitutionModifier modifier, double delta) {
        setModifier(modifier, modifier(modifier) + delta);
    }

    public Map<ConstitutionModifier, Double> modifiers() {
        return modifiers;
    }

    public ElementKillCount killStats(KillElement element) {
        return killStats.getOrDefault(element, ElementKillCount.EMPTY);
    }

    public void setKillStats(KillElement element, double kills, double points) {
        ElementKillCount next = new ElementKillCount(kills, points);
        if (next.isEmpty()) {
            killStats.remove(element);
        } else {
            killStats.put(element, next);
        }
    }

    public void addKillStats(KillElement element, double killDelta, double pointsDelta) {
        ElementKillCount current = killStats(element);
        setKillStats(element, current.kills() + killDelta, current.points() + pointsDelta);
    }

    public FuluPlayerState fulu() {
        return fulu;
    }

    public void setFulu(FuluPlayerState value) {
        this.fulu = value;
    }

    public LevelUpDisplay levelUp() {
        return levelUp;
    }

    public void setLevelUp(LevelUpDisplay value) {
        this.levelUp = value;
    }

    public DummyDefense dummy() {
        return dummy;
    }

    public void setDummy(DummyDefense value) {
        this.dummy = value;
    }

    public CultivationSchedule schedule() {
        return schedule;
    }

    public void setSchedule(CultivationSchedule value) {
        this.schedule = value;
    }

    public RuntimeEffects effects() {
        return effects;
    }

    public void setEffects(RuntimeEffects value) {
        this.effects = value;
    }

    public MovementFlight movement() {
        return movement;
    }

    public void setMovement(MovementFlight value) {
        this.movement = value;
    }

    public boolean hasConstitution(int id) {
        return dantian.hasConstitution(id);
    }

    public void setConstitutionOpened(int id, boolean opened) {
        this.dantian = this.dantian.withOpenedConstitution(id, opened);
    }

    public void clear() {
        this.dantian = DantianState.EMPTY;
        this.locks = BirthLocks.EMPTY;
        this.modifiers.clear();
        this.killStats.clear();
        this.fulu = FuluPlayerState.EMPTY;
        this.levelUp = LevelUpDisplay.EMPTY;
        this.dummy = DummyDefense.EMPTY;
        this.schedule = CultivationSchedule.EMPTY;
        this.effects = RuntimeEffects.EMPTY;
        this.movement = MovementFlight.EMPTY;
    }

    public void copyFrom(ConstitutionState source) {
        this.dantian = source.dantian;
        this.locks = source.locks;
        this.modifiers.clear();
        this.modifiers.putAll(source.modifiers);
        this.killStats.clear();
        this.killStats.putAll(source.killStats);
        this.fulu = source.fulu;
        this.levelUp = source.levelUp;
        this.dummy = source.dummy;
        this.schedule = source.schedule;
        this.effects = source.effects;
        this.movement = source.movement;
    }

    public ConstitutionState copy() {
        ConstitutionState copy = new ConstitutionState();
        copy.copyFrom(this);
        return copy;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof ConstitutionState other)) return false;
        return dantian.equals(other.dantian)
                && locks.equals(other.locks)
                && modifiers.equals(other.modifiers)
                && killStats.equals(other.killStats)
                && fulu.equals(other.fulu)
                && levelUp.equals(other.levelUp)
                && dummy.equals(other.dummy)
                && schedule.equals(other.schedule)
                && effects.equals(other.effects)
                && movement.equals(other.movement);
    }

    @Override
    public int hashCode() {
        return Objects.hash(dantian, locks, modifiers, killStats, fulu, levelUp, dummy, schedule, effects, movement);
    }
}
