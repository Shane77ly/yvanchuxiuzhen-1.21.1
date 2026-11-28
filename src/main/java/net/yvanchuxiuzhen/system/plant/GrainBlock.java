package net.yvanchuxiuzhen.system.plant;

import net.yvanchuxiuzhen.platform.content.BlockTraits;
import net.yvanchuxiuzhen.platform.content.block.ContentFlower;

/** 可采摘食材植株的花类属性与来源默认掉落；非空战利品表优先。 */
abstract class GrainBlock extends ContentFlower {
    protected final GrainCrop crop;
    private final boolean mature;

    GrainBlock(BlockTraits traits, GrainCrop crop, boolean mature) {
        super(traits);
        this.crop = crop;
        this.mature = mature;
    }

}
