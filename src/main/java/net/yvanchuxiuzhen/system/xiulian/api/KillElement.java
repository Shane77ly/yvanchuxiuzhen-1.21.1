package net.yvanchuxiuzhen.system.xiulian.api;

import com.mojang.serialization.Codec;
import net.minecraft.util.StringRepresentable;

/**
 * 丹田与战斗系统统计的五行击杀与熟练度要素。
 */
public enum KillElement implements StringRepresentable {
    GOLD("gold"),
    WATER("water"),
    TREE("tree"),
    FIRE("fire"),
    SOIL("soil");

    public static final Codec<KillElement> CODEC = StringRepresentable.fromEnum(KillElement::values);

    private final String serializedName;

    KillElement(String serializedName) {
        this.serializedName = serializedName;
    }

    public String elementKey() {
        return serializedName;
    }

    @Override
    public String getSerializedName() {
        return serializedName;
    }
}
