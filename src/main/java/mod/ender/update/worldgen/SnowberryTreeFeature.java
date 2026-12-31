package mod.ender.update.worldgen;

import com.mojang.serialization.Codec;
import mod.ender.update.block.ModBlocks;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.ChorusFlowerBlock;
import net.minecraft.block.ConnectingBlock;
import net.minecraft.state.property.Property;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.feature.DefaultFeatureConfig;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.util.FeatureContext;

public class SnowberryTreeFeature extends Feature<DefaultFeatureConfig> {

    public SnowberryTreeFeature(Codec<DefaultFeatureConfig> configCodec) {
        super(configCodec);
    }

    @Override
    public boolean generate(FeatureContext<DefaultFeatureConfig> context) {
        StructureWorldAccess world = context.getWorld();
        BlockPos origin = context.getOrigin();
        Random random = context.getRandom();

        BlockState ground = world.getBlockState(origin.down());
        if (!ground.isOf(Blocks.END_STONE) && !ground.isOf(ModBlocks.BLUE_LICHEN)) {
            return false;
        }
        if (!world.isAir(origin)) {
            return false;
        }

        int trunkHeight = 2 + random.nextInt(4);
        BlockPos cursor = origin;

        for (int y = 0; y < trunkHeight; y++) {
            if (!world.isAir(cursor)) {
                break;
            }
            world.setBlockState(cursor, ModBlocks.SNOWBERRY_PLANT.getDefaultState(), 2);

            if (y >= 1 && random.nextFloat() < 0.55f) {
                Direction dir = Direction.Type.HORIZONTAL.random(random);
                BlockPos armPos = cursor.offset(dir);
                BlockPos tipPos = armPos.up();
                if (world.isAir(armPos) && world.isAir(tipPos)) {
                    world.setBlockState(armPos, ModBlocks.SNOWBERRY_PLANT.getDefaultState(), 2);
                    world.setBlockState(
                            tipPos,
                            ModBlocks.SNOWBERRY_FLOWER.getDefaultState().with(ChorusFlowerBlock.AGE, random.nextInt(4)),
                            2
                    );
                }
            }
            cursor = cursor.up();
        }

        if (world.isAir(cursor)) {
            world.setBlockState(
                    cursor,
                    ModBlocks.SNOWBERRY_FLOWER.getDefaultState().with(ChorusFlowerBlock.AGE, random.nextInt(4)),
                    2
            );
        }

        BlockPos.iterateOutwards(origin.up(trunkHeight / 2), 3, trunkHeight + 2, 3).forEach(pos -> {
            BlockState current = world.getBlockState(pos);
            if (current.isOf(ModBlocks.SNOWBERRY_PLANT)) {
                world.setBlockState(pos, connectStem(world, pos, current), 2);
            }
        });

        return true;
    }

    private static BlockState connectStem(StructureWorldAccess world, BlockPos pos, BlockState state) {
        BlockState updated = state;
        for (Direction dir : Direction.values()) {
            Property<Boolean> prop = ConnectingBlock.FACING_PROPERTIES.get(dir);
            if (prop != null && updated.contains(prop)) {
                BlockState neighbor = world.getBlockState(pos.offset(dir));
                boolean connect = neighbor.isOf(ModBlocks.SNOWBERRY_PLANT)
                        || neighbor.isOf(ModBlocks.SNOWBERRY_FLOWER)
                        || (dir == Direction.DOWN && (neighbor.isOf(Blocks.END_STONE) || neighbor.isOf(ModBlocks.BLUE_LICHEN)));
                updated = updated.with(prop, connect);
            }
        }
        return updated;
    }
}
