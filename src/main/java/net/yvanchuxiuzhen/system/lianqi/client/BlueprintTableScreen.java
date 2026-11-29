package net.yvanchuxiuzhen.system.lianqi.client;

import com.mojang.blaze3d.systems.RenderSystem;
import java.text.DecimalFormat;
import java.util.Set;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.neoforged.neoforge.network.PacketDistributor;
import net.yvanchuxiuzhen.platform.ModId;
import net.yvanchuxiuzhen.platform.client.TextureButton;
import net.yvanchuxiuzhen.system.equipment.api.EquipmentRefinement;
import net.yvanchuxiuzhen.system.equipment.api.EquipmentStats;
import net.yvanchuxiuzhen.system.lianqi.content.BlueprintTableMenu;
import net.yvanchuxiuzhen.system.lianqi.network.BlueprintTableButtonPayload;

/** 天道图纸台保留来源画布、实际材料目录、十三行预览及本进程名称输入。 */
public final class BlueprintTableScreen extends AbstractContainerScreen<BlueprintTableMenu> {
    private EditBox name;

    public BlueprintTableScreen(BlueprintTableMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
        imageWidth = 480;
        imageHeight = 280;
    }

    @Override
    protected void init() {
        super.init();
        name = new EditBox(font, leftPos + 293, topPos + 1, 120, 20, text("lianqiname"));
        name.setMaxLength(32767);
        name.setHint(text("lianqiname"));
        name.setResponder(BlueprintTableMenu::inputName);
        BlueprintTableMenu.inputName("");
        addRenderableWidget(name);
        addButton(437, 127, 16, 16, "shuaxin01", 0, "刷新图纸预览");
        addButton(338, 163, 31, 18, "daoru01", 1, "保存图纸");
    }

    private void addButton(int x, int y, int width, int height, String texture, int operation, String label) {
        Button button = new TextureButton(leftPos + x, topPos + y, width, height,
                texture("atlas/imagebutton_" + texture), width, height * 2, pressed -> {
                    PacketDistributor.sendToServer(new BlueprintTableButtonPayload(menu.containerId, operation));
                    menu.press(minecraft.player, operation);
                });
        button.setMessage(Component.literal(label));
        addRenderableWidget(button);
    }

    @Override
    public boolean keyPressed(int key, int scanCode, int modifiers) {
        if (key == 256) {
            minecraft.player.closeContainer();
            return true;
        }
        return name.isFocused() ? name.keyPressed(key, scanCode, modifiers) : super.keyPressed(key, scanCode, modifiers);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        renderTooltip(graphics, mouseX, mouseY);
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        graphics.blit(texture("tiandaotuzhitai_gui"), leftPos, topPos, 0, 0, imageWidth, imageHeight, imageWidth, imageHeight);
        RenderSystem.disableBlend();
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        graphics.drawString(font, text("label_zhuang_bei"), 293, 163, -3368704, false);
        graphics.drawString(font, text("label_jian_jie"), 311, 163, -13408768, false);
        graphics.drawString(font, text("label_yu_jian"), 374, 163, -16751002, false);
        graphics.drawString(font, text("label_diu_qi"), 437, 163, -10092493, false);
        if (menu.table() == null) return;
        EquipmentRefinement data = menu.table().previewData();
        EquipmentStats stats = data.stats();
        boolean armor = Set.of("头盔", "胸甲", "裤子", "战靴").contains(data.identity().type());
        String support = armor ? "§b" : "§4";
        String attack = armor ? "§4" : "§b";
        String[] lines = {
            support + stat("血量上限", stats.health(), data.rawPools().heaNum()) + " " + stat("血量恢复", stats.recovery().health(), data.rawPools().heaRecNum()),
            support + stat("灵力上限", stats.power(), data.rawPools().powerNum()) + " " + stat("灵力恢复", stats.recovery().power(), data.rawPools().powerRecNum()),
            support + stat("精力上限", stats.soul(), data.rawPools().jingNum()) + " " + stat("精力恢复", stats.recovery().soul(), data.rawPools().jingRecNum()),
            attack + stat("物理攻击", stats.physicalAttack(), data.rawCombat().attNum()) + support + stat("物理防御", stats.physicalDefense(), data.rawCombat().attDefNum()),
            attack + stat("法术攻击", stats.spellAttack(), data.rawCombat().manaNum()) + support + stat("法术防御", stats.spellDefense(), data.rawCombat().manaDefNum()),
            attack + stat("精神攻击", stats.soulAttack(), data.rawCombat().soulNum()) + support + stat("精神防御", stats.soulDefense(), data.rawCombat().soulDefNum()),
            (data.rawPools().weightNum() > 100 ? "§4" : "§b") + "重量：" + data.rawPools().weightNum() + "§b" + percent("击退抗性", stats.knockbackResistance(), data.rawCombat().knockbackNum()),
            "§b" + percent("移动速度", stats.moveSpeed(), data.rawCombat().speNum()) + "§b" + percent("攻击速度", stats.attackSpeed(), data.rawCombat().attSpeedNum())
        };
        for (int row = 0; row < lines.length; row++) graphics.drawString(font, lines[row], 293, 37 + row * 9, -16777216, false);
        graphics.drawString(font, "§6" + data.identity().itemLevel() + "（" + data.identity().itemLevelNum() + "）" + data.identity().type(), 293, 28, -3368704, false);
        for (int row = 0; row < 4; row++) {
            graphics.drawString(font, enchantment(data, row * 2) + enchantment(data, row * 2 + 1), 293, 109 + row * 9, -16777216, false);
        }
    }

    private static String stat(String name, int value, double raw) {
        return name + "+" + value + "（" + (int) raw + "）";
    }

    private static String percent(String name, double value, double raw) {
        return name + "+" + new DecimalFormat("0").format(value * 100) + "%（" + raw + "）";
    }

    private static String enchantment(EquipmentRefinement data, int index) {
        EquipmentRefinement.EnchantmentSlot slot = data.enchantment(index);
        if (slot.name().isEmpty()) return "";
        String namespace = slot.namespace();
        if (namespace.equals("yvanchuxitong")) namespace = ModId.VALUE;
        int rawLevel = (int) slot.levelValue();
        return "§b" + Component.translatable("enchantment." + namespace + "." + slot.name()).getString()
                + "（LV" + rawLevel / 100 + "）(" + rawLevel + ")";
    }

    private static Component text(String suffix) {
        return Component.translatable("gui.yvanchuxiuzhen.tiandaotuzhitai_gui." + suffix);
    }

    private static ResourceLocation texture(String name) {
        return ResourceLocation.fromNamespaceAndPath(ModId.VALUE, "textures/screens/" + name + ".png");
    }
}
