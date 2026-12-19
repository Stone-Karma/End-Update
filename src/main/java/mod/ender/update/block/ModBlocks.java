package mod.ender.update.block;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.*;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.feature.ConfiguredFeature;

import java.util.function.Function;

public class ModBlocks {
    public static final String MOD_ID = "end-update";

    public static final RegistryKey<ConfiguredFeature<?, ?>> BLUE_LICHEN_PATCH_BONEMEAL =
            RegistryKey.of(RegistryKeys.CONFIGURED_FEATURE, Identifier.of(MOD_ID, "blue_lichen_patch_bonemeal"));

    public static final Block SNOWBERRY_PLANT = register(
            "snowberry_plant",
            SnowberryPlantBlock::new,
            AbstractBlock.Settings.copy(Blocks.CHORUS_PLANT),
            true,
            null
    );

    public static final Block SNOWBERRY_FLOWER = register(
            "snowberry_flower",
            settings -> new SnowberryFlowerBlock(SNOWBERRY_PLANT, settings),
            AbstractBlock.Settings.copy(Blocks.CHORUS_FLOWER),
            true,
            null
    );

    public static final Block BLUE_LICHEN = register(
            "blue_lichen",
            settings -> new MossBlock(BLUE_LICHEN_PATCH_BONEMEAL, settings),
            AbstractBlock.Settings.copy(Blocks.MOSS_BLOCK).mapColor(MapColor.CYAN),
            true,
            null
    );
    public static final Block BLUE_LICHEN_CARPET = register(
            "blue_lichen_carpet",
            CarpetBlock::new,
            AbstractBlock.Settings.copy(Blocks.MOSS_CARPET).mapColor(MapColor.CYAN),
            true,
            null
    );


    public static final Block LICHENOUS_ENDSTONE = register(
            "lichenous_endstone",
            Block::new,
            AbstractBlock.Settings.copy(Blocks.END_STONE),
            true,
            Items.END_STONE
    );

    public static final Block LICHENOUS_ENDSTONE_BRICKS = register(
            "lichenous_endstone_bricks",
            Block::new,
            AbstractBlock.Settings.copy(Blocks.END_STONE_BRICKS),
            true,
            Items.END_STONE_BRICKS
    );

    public static final Block LICHENOUS_ENDSTONE_BRICK_SLAB = register(
            "lichenous_endstone_brick_slab",
            SlabBlock::new,
            AbstractBlock.Settings.copy(Blocks.END_STONE_BRICK_SLAB),
            true,
            Items.END_STONE_BRICK_SLAB
    );

    public static final Block LICHENOUS_ENDSTONE_BRICK_STAIR = register(
            "lichenous_endstone_brick_stair",
            settings -> new StairsBlock(LICHENOUS_ENDSTONE_BRICKS.getDefaultState(), settings),
            AbstractBlock.Settings.copy(Blocks.END_STONE_BRICK_STAIRS),
            true,
            Items.END_STONE_BRICK_STAIRS
    );

    public static final Block LICHENOUS_ENDSTONE_BRICK_WALL = register(
            "lichenous_endstone_brick_wall",
            WallBlock::new,
            AbstractBlock.Settings.copy(Blocks.END_STONE_BRICK_WALL),
            true,
            Items.END_STONE_BRICK_WALL
    );

    private static Block register(
            String name,
            Function<AbstractBlock.Settings, Block> blockFactory,
            AbstractBlock.Settings settings,
            boolean shouldRegisterItem,
            Item recipeRemainder
    ) {
        RegistryKey<Block> blockKey = keyOfBlock(name);
        Block block = blockFactory.apply(settings.registryKey(blockKey));

        if (shouldRegisterItem) {
            RegistryKey<Item> itemKey = keyOfItem(name);
            Item.Settings itemSettings = new Item.Settings()
                    .registryKey(itemKey)
                    .useBlockPrefixedTranslationKey();
            if (recipeRemainder != null) {
                itemSettings.recipeRemainder(recipeRemainder);
            }
            BlockItem blockItem = new BlockItem(block, itemSettings);
            Registry.register(Registries.ITEM, itemKey, blockItem);
        }

        return Registry.register(Registries.BLOCK, blockKey, block);
    }

    private static RegistryKey<Block> keyOfBlock(String name) {
        return RegistryKey.of(RegistryKeys.BLOCK, Identifier.of(MOD_ID, name));
    }

    private static RegistryKey<Item> keyOfItem(String name) {
        return RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, name));
    }

    public static void initialize() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(itemGroup -> {
            itemGroup.add(LICHENOUS_ENDSTONE);
            itemGroup.add(LICHENOUS_ENDSTONE_BRICKS);
            itemGroup.add(LICHENOUS_ENDSTONE_BRICK_SLAB);
            itemGroup.add(LICHENOUS_ENDSTONE_BRICK_STAIR);
            itemGroup.add(LICHENOUS_ENDSTONE_BRICK_WALL);
        });

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(itemGroup -> {
            itemGroup.add(SNOWBERRY_PLANT);
            itemGroup.add(SNOWBERRY_FLOWER);
            itemGroup.add(BLUE_LICHEN);
            itemGroup.add(BLUE_LICHEN_CARPET);
        });
    }
}
