package dev.wildlife.block;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public class SlimeMoldBlock extends Block {
    public SlimeMoldBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (random.nextInt(3) != 0) {
            return;
        }

        for (int attempt = 0; attempt < 5; attempt++) {
            BlockPos target = pos.offset(random.nextInt(3) - 1, 0, random.nextInt(3) - 1);
            if (target.equals(pos) || !level.getBlockState(target).isAir()) {
                continue;
            }

            BlockState soil = level.getBlockState(target.below());
            if (soil.is(Blocks.DIRT)
                    || soil.is(Blocks.GRASS_BLOCK)
                    || soil.is(Blocks.MOSS_BLOCK)
                    || soil.is(Blocks.ROOTED_DIRT)
                    || soil.is(Blocks.PODZOL)) {
                level.setBlock(target, defaultBlockState(), 3);
                return;
            }
        }
    }
}
