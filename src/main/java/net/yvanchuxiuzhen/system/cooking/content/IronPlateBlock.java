package net.yvanchuxiuzhen.system.cooking.content;

import net.yvanchuxiuzhen.platform.content.BlockTraits;
import net.yvanchuxiuzhen.platform.content.block.WaterloggedContentBlock;

/** 铁盘沿用含水与方向规则，战利品表无结果时保留来源的自身掉落。 */
public final class IronPlateBlock extends WaterloggedContentBlock {
    public IronPlateBlock(BlockTraits traits) {
        super(traits);
    }

}
