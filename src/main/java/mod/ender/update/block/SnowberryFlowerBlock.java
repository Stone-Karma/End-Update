package mod.ender.update.block;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.ChorusFlowerBlock;
import net.minecraft.block.ConnectingBlock;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.property.Property;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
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
        BlockPos above = pos.up();
        if (!world.isAir(above) || above.getY() > world.getTopYInclusive()) {
            return;
        }

        int age = state.get(AGE);
        if (age >= 5) {
            return;
        }

        boolean grew = false;
        BlockState below = world.getBlockState(pos.down());

        if (isSupport(below)) {
            grew = true;
        } else if (below.isOf(this.plantBlock)) {
            int height = 1;
            for (int i = 0; i < 4; i++) {
                BlockState downState = world.getBlockState(pos.down(height + 1));
                if (!downState.isOf(this.plantBlock)) {
                    if (isSupport(downState)) {
                        grew = true;
                    }
                    break;
                }
                height++;
            }

            if (height < 2 || height <= random.nextInt(grew ? 5 : 4)) {
                grew = true;
            }
        } else if (below.isAir()) {
            grew = true;
        }

        // 1. Grow straight up (exact vanilla chorus behavior)
        if (grew && isSurroundedByAir(world, above, null) && world.isAir(pos.up(2))) {
            world.setBlockState(pos, buildConnectedPlantState(world, pos), Block.NOTIFY_LISTENERS);
            this.grow(world, above, age);
            return;
        }

        // 2. Branch sideways: place horizontal stem at sidePos, new flower at sidePos.up()
        if (age < 4) {
            int branches = random.nextInt(4);
            if (grew) {
                branches++;
            }

            boolean branched = false;
            for (int i = 0; i < branches; i++) {
                Direction dir = Direction.Type.HORIZONTAL.random(random);
                BlockPos sidePos = pos.offset(dir);
                BlockPos sideAbove = sidePos.up();

                if (world.isAir(sidePos)
                        && world.isAir(sideAbove)
                        && isSurroundedByAir(world, sidePos, dir.getOpposite())) {
                    this.grow(world, sideAbove, age + 1);
                    world.setBlockState(sidePos, buildConnectedPlantState(world, sidePos), Block.NOTIFY_LISTENERS);
                    branched = true;
                }
            }

            if (branched) {
                world.setBlockState(pos, buildConnectedPlantState(world, pos), Block.NOTIFY_LISTENERS);
                return;
            }
        }

        // 3. No more valid moves -> turn into dead flower (age 5)
        this.die(world, pos);
    }

    private void grow(ServerWorld world, BlockPos pos, int age) {
        world.setBlockState(pos, this.getDefaultState().with(AGE, age), Block.NOTIFY_LISTENERS);
        world.syncWorldEvent(1033, pos, 0);
    }

    private void die(ServerWorld world, BlockPos pos) {
        world.setBlockState(pos, this.getDefaultState().with(AGE, 5), Block.NOTIFY_LISTENERS);
        world.syncWorldEvent(1034, pos, 0);
    }

    private BlockState buildConnectedPlantState(ServerWorld world, BlockPos pos) {
        BlockState state = this.plantBlock.getDefaultState();
        for (Direction dir : Direction.values()) {
            Property<Boolean> prop = ConnectingBlock.FACING_PROPERTIES.get(dir);
            if (prop == null || !state.contains(prop)) {
                continue;
            }

            BlockPos neighborPos = pos.offset(dir);
            BlockState neighbor = world.getBlockState(neighborPos);
            boolean connect = neighbor.isOf(this.plantBlock)
                    || neighbor.isOf(this)
                    || (dir == Direction.DOWN && isSupport(neighbor));

            state = state.with(prop, connect);
        }
        return state;
    }

    private static boolean isSurroundedByAir(WorldView world, BlockPos pos, Direction exceptDirection) {
        for (Direction dir : Direction.Type.HORIZONTAL) {
            if (dir != exceptDirection && !world.isAir(pos.offset(dir))) {
                return false;
            }
        }
        return true;
    }
}
