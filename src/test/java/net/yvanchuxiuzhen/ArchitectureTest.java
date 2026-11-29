package net.yvanchuxiuzhen;

import com.tngtech.archunit.core.domain.Dependency;
import com.tngtech.archunit.core.domain.JavaClass;
import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.domain.JavaField;
import com.tngtech.archunit.core.domain.JavaFieldAccess;
import com.tngtech.archunit.core.domain.JavaMethod;
import com.tngtech.archunit.core.domain.JavaMethodCall;
import com.tngtech.archunit.core.domain.JavaModifier;
import com.tngtech.archunit.core.domain.JavaParameterizedType;
import com.tngtech.archunit.core.domain.JavaType;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.lang.ArchCondition;
import com.tngtech.archunit.lang.ConditionEvents;
import com.tngtech.archunit.lang.SimpleConditionEvent;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.junit.jupiter.api.Test;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;
import static com.tngtech.archunit.library.dependencies.SlicesRuleDefinition.slices;

/**
 * 工程结构守卫，对应 docs/development/engineering.md“边界与自动检查”的七条规则；违反时 gradlew check 失败。
 * 所属单位按包划分：system.&lt;系统&gt;、collection.&lt;内容族&gt;、panel、flow、platform 与根包中的两个 Mod 入口。
 */
class ArchitectureTest {
    private static final String ROOT = "net.yvanchuxiuzhen";
    private static final String COMMON_ENTRY = ROOT + ".YvanchuxiuzhenMod";
    private static final String CLIENT_ENTRY = ROOT + ".YvanchuxiuzhenClient";
    private static final JavaClasses CLASSES = new ClassFileImporter()
            .withImportOption(ImportOption.Predefined.DO_NOT_INCLUDE_TESTS)
            .importPackages(ROOT);

    /** 规则 1：系统之间只依赖对方的 api 包；flow、panel、collection 依赖系统时同样只用 api。 */
    @Test
    void otherSystemsAreReachedOnlyThroughApi() {
        classes().that().resideInAnyPackage(ROOT + ".system..", ROOT + ".flow..", ROOT + ".panel..", ROOT + ".collection..")
                .should(dependOnOtherSystemsOnlyThroughApi())
                .check(CLASSES);
    }

    /** 规则 2：client 包与客户端入口之外的类不依赖任何 client 包。 */
    @Test
    void clientCodeStaysInClientPackages() {
        noClasses().that().resideOutsideOfPackage(ROOT + "..client..")
                .and().doNotHaveFullyQualifiedName(CLIENT_ENTRY)
                .should().dependOnClassesThat()
                .resideInAnyPackage(ROOT + "..client..", "net.minecraft.client..", "net.neoforged.neoforge.client..")
                .check(CLASSES);
    }

    /** 规则 3：rule 包只放纯规则与公式，不依赖 Minecraft 与 NeoForge。 */
    @Test
    void rulePackagesArePure() {
        noClasses().that().resideInAPackage(ROOT + "..rule..")
                .should().dependOnClassesThat().resideInAnyPackage("net.minecraft..", "net.neoforged..")
                .allowEmptyShould(true)
                .check(CLASSES);
    }

    /** 规则 4：platform 只做平台适配，不依赖系统、流程、玩家面板与内容族。 */
    @Test
    void platformDoesNotDependOnGameplay() {
        noClasses().that().resideInAPackage(ROOT + ".platform..")
                .should().dependOnClassesThat()
                .resideInAnyPackage(ROOT + ".system..", ROOT + ".flow..", ROOT + ".panel..", ROOT + ".collection..")
                .check(CLASSES);
    }

    /** 规则 5：系统之间没有循环依赖。 */
    @Test
    void systemsAreFreeOfCycles() {
        slices().matching(ROOT + ".system.(*)..").should().beFreeOfCycles().check(CLASSES);
    }

    /** 规则 6：除两个 Mod 入口外，任何类不依赖其他内容族或玩家面板。 */
    @Test
    void collectionsAndPanelAreNotDependedOn() {
        classes().that().doNotHaveFullyQualifiedName(COMMON_ENTRY).and().doNotHaveFullyQualifiedName(CLIENT_ENTRY)
                .should(notDependOnOtherCollectionsOrPanel())
                .check(CLASSES);
    }

    /** 规则 7：业务包与流程包禁止使用 CustomData、DataComponents.CUSTOM_DATA、getPersistentData()、AttachmentType&lt;CompoundTag&gt;、DataComponentType&lt;CompoundTag&gt; 及套壳 CompoundTag / 多 Map&lt;String, ...&gt; 万能载体。 */
    @Test
    void gameplayPackagesBanCustomDataAndPersistentData() {
        classes().that().resideInAnyPackage(ROOT + ".system..", ROOT + ".flow..", ROOT + ".panel..", ROOT + ".collection..")
                .should(notUseCustomDataOrPersistentData(collectPersistentCarrierClassNames()))
                .check(CLASSES);
    }

    private static Set<String> collectPersistentCarrierClassNames() {
        Set<String> carriers = new HashSet<>();
        Deque<JavaClass> queue = new ArrayDeque<>();
        for (JavaClass clazz : CLASSES) {
            for (JavaField field : clazz.getFields()) {
                collectCarrierTypesFromWrapper(field.getType(), carriers, queue);
            }
        }
        while (!queue.isEmpty()) {
            JavaClass current = queue.poll();
            for (JavaField field : current.getFields()) {
                if (field.getModifiers().contains(JavaModifier.STATIC)) {
                    continue;
                }
                for (JavaClass involved : field.getType().getAllInvolvedRawTypes()) {
                    if (involved.getFullName().startsWith(ROOT + ".") && !involved.isEnum()
                            && !involved.getFullName().endsWith("CompoundTag")
                            && carriers.add(involved.getFullName())) {
                        queue.add(involved);
                    }
                }
            }
        }
        return carriers;
    }

    private static void collectCarrierTypesFromWrapper(JavaType type, Set<String> carriers, Deque<JavaClass> queue) {
        if (!(type instanceof JavaParameterizedType parameterized)) {
            return;
        }
        String rawName = parameterized.toErasure().getFullName();
        boolean isContainer = rawName.equals("net.neoforged.neoforge.attachment.AttachmentType")
                || rawName.equals("net.minecraft.core.component.DataComponentType");
        for (JavaType argument : parameterized.getActualTypeArguments()) {
            if (isContainer) {
                for (JavaClass involved : argument.getAllInvolvedRawTypes()) {
                    if (involved.getFullName().startsWith(ROOT + ".") && !involved.isEnum()
                            && carriers.add(involved.getFullName())) {
                        queue.add(involved);
                    }
                }
            }
            collectCarrierTypesFromWrapper(argument, carriers, queue);
        }
    }

    private static boolean isStringKeyMap(JavaField field) {
        if (!(field.getType() instanceof JavaParameterizedType parameterized)) {
            return false;
        }
        if (!field.getRawType().isAssignableTo(Map.class)) {
            return false;
        }
        List<JavaType> args = parameterized.getActualTypeArguments();
        return !args.isEmpty() && args.get(0).toErasure().getFullName().equals("java.lang.String");
    }

    private static ArchCondition<JavaClass> notUseCustomDataOrPersistentData(Set<String> carrierClassNames) {
        String nbtEditorData = ROOT + ".collection.tiandao.NbtEditorData";
        String nbtEditorBlockEntity = ROOT + ".collection.tiandao.NbtEditorBlockEntity";
        String sealedCorpse = ROOT + ".system.fulu.api.SealedCorpse";
        String questStoryFlags = ROOT + ".system.quest.api.QuestStoryFlags";
        return new ArchCondition<>("不使用 CustomData、DataComponents.CUSTOM_DATA、getPersistentData()、CompoundTag 套壳及万能 String Map 载体") {
            @Override
            public void check(JavaClass origin, ConditionEvents events) {
                for (Dependency dependency : origin.getDirectDependenciesFromSelf()) {
                    if (dependency.getTargetClass().getFullName().equals("net.minecraft.world.item.component.CustomData")) {
                        events.add(SimpleConditionEvent.violated(dependency, dependency.getDescription()));
                    }
                }
                for (JavaFieldAccess access : origin.getFieldAccessesFromSelf()) {
                    if (access.getTarget().getOwner().getFullName().equals("net.minecraft.core.component.DataComponents")
                            && access.getTarget().getName().equals("CUSTOM_DATA")) {
                        events.add(SimpleConditionEvent.violated(access, access.getDescription()));
                    }
                }
                for (JavaMethodCall call : origin.getMethodCallsFromSelf()) {
                    if (call.getTarget().getName().equals("getPersistentData")) {
                        events.add(SimpleConditionEvent.violated(call, call.getDescription()));
                    }
                }
                boolean isCarrier = carrierClassNames.contains(origin.getFullName());
                if (isCarrier) {
                    for (JavaMethod method : origin.getMethods()) {
                        String methodName = method.getName();
                        if (methodName.equals("toTag") || methodName.equals("fromTag")) {
                            events.add(SimpleConditionEvent.violated(method,
                                    "禁止持久载体继续使用手写 NBT 桥接方法 " + methodName + ": " + origin.getFullName()));
                        }
                    }
                }
                int stringKeyMaps = 0;
                for (JavaField field : origin.getFields()) {
                    if (!origin.getFullName().equals(nbtEditorData) && wrapsCompoundTagContainer(field.getType())) {
                        events.add(SimpleConditionEvent.violated(field, "禁止注册 CompoundTag 类型附件/组件: " + field.getFullName()));
                    }
                    boolean staticField = field.getModifiers().contains(JavaModifier.STATIC);
                    if (staticField) continue;
                    if (isCarrier && isStringKeyMap(field)) {
                        stringKeyMaps++;
                    }
                    String rawType = field.getRawType().getFullName();
                    if (origin.isRecord() && !origin.getFullName().equals(sealedCorpse)
                            && (rawType.equals("net.minecraft.nbt.CompoundTag")
                                    || field.getType().getAllInvolvedRawTypes().stream()
                                            .anyMatch(raw -> raw.getFullName().equals("net.minecraft.nbt.CompoundTag")))) {
                        events.add(SimpleConditionEvent.violated(field, "禁止 record 直接包裹 CompoundTag: " + field.getFullName()));
                    }
                    if (!origin.getFullName().equals(nbtEditorBlockEntity)
                            && origin.isAssignableTo("net.minecraft.world.level.block.entity.BlockEntity")
                            && rawType.equals("net.minecraft.nbt.CompoundTag")) {
                        events.add(SimpleConditionEvent.violated(field, "禁止 BlockEntity 持有套壳 CompoundTag 字段: " + field.getFullName()));
                    }
                }
                if (isCarrier && !origin.getFullName().equals(questStoryFlags) && stringKeyMaps >= 2) {
                    events.add(SimpleConditionEvent.violated(origin,
                            "禁止持久载体同时持有 " + stringKeyMaps + " 个 Map<String, ...> 万能容器: " + origin.getFullName()));
                }
            }
        };
    }

    private static boolean wrapsCompoundTagContainer(JavaType type) {
        if (!(type instanceof JavaParameterizedType parameterized)) {
            return false;
        }
        String rawName = parameterized.toErasure().getFullName();
        boolean isContainer = rawName.equals("net.neoforged.neoforge.attachment.AttachmentType")
                || rawName.equals("net.minecraft.core.component.DataComponentType");
        for (JavaType argument : parameterized.getActualTypeArguments()) {
            if (isContainer && argument.toErasure().getFullName().equals("net.minecraft.nbt.CompoundTag")) {
                return true;
            }
            if (wrapsCompoundTagContainer(argument)) {
                return true;
            }
        }
        return false;
    }

    private static ArchCondition<JavaClass> dependOnOtherSystemsOnlyThroughApi() {
        return new ArchCondition<>("只通过 api 包依赖其他系统") {
            @Override
            public void check(JavaClass origin, ConditionEvents events) {
                String from = unitOf(origin.getPackageName());
                for (Dependency dependency : origin.getDirectDependenciesFromSelf()) {
                    String targetPackage = dependency.getTargetClass().getPackageName();
                    String to = unitOf(targetPackage);
                    if (to != null && to.startsWith("system.") && !to.equals(from) && !isApiPackage(targetPackage, to)) {
                        events.add(SimpleConditionEvent.violated(dependency, dependency.getDescription()));
                    }
                }
            }
        };
    }

    private static ArchCondition<JavaClass> notDependOnOtherCollectionsOrPanel() {
        return new ArchCondition<>("不依赖其他内容族或玩家面板") {
            @Override
            public void check(JavaClass origin, ConditionEvents events) {
                String from = unitOf(origin.getPackageName());
                for (Dependency dependency : origin.getDirectDependenciesFromSelf()) {
                    String to = unitOf(dependency.getTargetClass().getPackageName());
                    if (to != null && (to.startsWith("collection.") || to.equals("panel")) && !to.equals(from)) {
                        events.add(SimpleConditionEvent.violated(dependency, dependency.getDescription()));
                    }
                }
            }
        };
    }

    private static boolean isApiPackage(String packageName, String unit) {
        String api = ROOT + "." + unit + ".api";
        return packageName.equals(api) || packageName.startsWith(api + ".");
    }

    /** 返回包所属单位，如 system.skill、collection.decor、panel，根包为空串；项目外的包返回 null。 */
    private static String unitOf(String packageName) {
        if (packageName.equals(ROOT)) {
            return "";
        }
        if (!packageName.startsWith(ROOT + ".")) {
            return null;
        }
        String[] parts = packageName.substring(ROOT.length() + 1).split("\\.");
        if ((parts[0].equals("system") || parts[0].equals("collection")) && parts.length > 1) {
            return parts[0] + "." + parts[1];
        }
        return parts[0];
    }
}
