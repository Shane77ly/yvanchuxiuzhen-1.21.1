package net.yvanchuxiuzhen.system.plant;

import net.yvanchuxiuzhen.platform.content.BlockTraits;
import net.yvanchuxiuzhen.platform.content.block.ContentFlower;

/** 成熟蔬菜通过破坏采收；仅芹菜与大蒜有空战利品回退。 */
public final class VegetableMatureBlock extends ContentFlower {
    private final VegetableCrop crop;

    public VegetableMatureBlock(BlockTraits traits, VegetableCrop crop) {
        super(traits);
        this.crop = crop;
    }

}
