package mod.ender.update.block;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.ChorusFlowerBlock;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;

public class SnowberryFlowerBlock extends ChorusFlowerBlock {
    private final Block plantBlock;

    public SnowberryFlowerBlock(Block plantBlock, Settings settings) {
        super(plantBlock, settings);
        this.plantBlock = plantBlock;
    }

    private boolean isSupport(BlockState state) {
        return state.isOf(ModBlocks.LICHENOUS_ENDSTONE) || state.isOf(Blocks.END_STONE);
    }

    @Override
    protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
        BlockState below = world.getBlockState(pos.down());
        if (below.isOf(this.plantBlock) || isSupport(below)) {
            return true;
        }
        if (!below.isAir()) {
            return false;
        }

        boolean foundStem = false;
        for (Direction dir : Direction.Type.HORIZONTAL) {
            BlockState side = world.getBlockState(pos.offset(dir));
            if (side.isOf(this.plantBlock)) {
                if (foundStem) {
                    return false;
                }
                foundStem = true;
            } else if (!side.isAir()) {
                return false;
            }
        }
        return foundStem;
    }

    @Override
    protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        int age = state.get(AGE);
        if (age >= 5) {
            return;
        }

        BlockPos above = pos.up();
        if (world.isAir(above) && above.getY() <= world.getTopYInclusive()) {
            BlockState below = world.getBlockState(pos.down());
            boolean canGrow = isSupport(below) || below.isOf(this.plantBlock) || below.isAir();

            if (canGrow && isOpenAround(world, above, null) && world.isAir(pos.up(2))) {
                world.setBlockState(pos, this.plantBlock.getDefaultState(), Block.NOTIFY_LISTENERS);
                world.setBlockState(above, this.getDefaultState().with(AGE, age), Block.NOTIFY_LISTENERS);
                return;
            }
        }

        if (age < 4) {
            int attempts = random.nextInt(4);
            boolean branched = false;
            for (int i = 0; i < attempts; i++) {
                Direction dir = Direction.Type.HORIZONTAL.random(random);
                BlockPos sidePos = pos.offset(dir);
                if (world.isAir(sidePos) && world.isAir(sidePos.down()) && isOpenAround(world, sidePos, dir.getOpposite())) {
                    world.setBlockState(sidePos, this.getDefaultState().with(AGE, age + 1), Block.NOTIFY_LISTENERS);
                    branched = true;
                }
            }
            if (branched) {
                world.setBlockState(pos, this.plantBlock.getDefaultState(), Block.NOTIFY_LISTENERS);
                return;
            }
        }

        world.setBlockState(pos, this.getDefaultState().with(AGE, 5), Block.NOTIFY_LISTENERS);
    }

    private static boolean isOpenAround(World world, BlockPos pos, Direction skip) {
        for (Direction dir : Direction.Type.HORIZONTAL) {
            if (dir != skip && !world.isAir(pos.offset(dir))) {
                return false;
            }
        }
        return true;
    }
}
