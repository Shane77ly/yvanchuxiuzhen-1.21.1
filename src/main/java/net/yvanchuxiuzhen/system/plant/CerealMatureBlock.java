package net.yvanchuxiuzhen.system.plant;

import net.yvanchuxiuzhen.platform.content.BlockTraits;
import net.yvanchuxiuzhen.platform.content.block.ContentDoublePlant;

/** 成熟谷物仅下半格交付对应编号产物，不接受骨粉或生长推进。 */
public final class CerealMatureBlock extends ContentDoublePlant {
    private final CerealCrop crop;

    public CerealMatureBlock(BlockTraits traits, CerealCrop crop) {
        super(traits);
        this.crop = crop;
    }

}
