package mod.ender.update.block;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.LeavesBlock;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;
import java.util.function.Function;

public class ModBlocks {
    public static final Block SNOWBERRY_PLANT = register(
            "snowberry_plant",
            Block::new,
            AbstractBlock.Settings.create()
                    .strength(0.4f, 0.4f)
                    .sounds(BlockSoundGroup.WOOD),
            true
    );

    public static final Block SNOWBERRY_FLOWER = register(
            "snowberry_flower",
            Block::new,
            AbstractBlock.Settings.create()
                    .strength(0.4f, 0.4f)
                    .sounds(BlockSoundGroup.WOOD)
                    .ticksRandomly(),
            true
    );

    public static final Block LICHENOUS_ENDSTONE = register(
           "lichenous_endstone",
           Block::new,
           AbstractBlock.Settings.create()
                   .strength(3.0f, 9.0f)
                   .sounds(BlockSoundGroup.STONE)
                   .requiresTool(),
    true
    );


    private static Block register(String name, Function<AbstractBlock.Settings, Block> blockFactory, AbstractBlock.Settings settings, boolean shouldRegisterItem) {
        RegistryKey<Block> blockKey = keyOfBlock(name);
        Block block = blockFactory.apply(settings.registryKey(blockKey));

        if (shouldRegisterItem) {
            RegistryKey<Item> itemKey = keyOfItem(name);
            BlockItem blockItem = new BlockItem(block, new Item.Settings().registryKey(itemKey).useBlockPrefixedTranslationKey());
            Registry.register(Registries.ITEM, itemKey, blockItem);
        }

        return Registry.register(Registries.BLOCK, blockKey, block);
    }

    private static RegistryKey<Block> keyOfBlock(String name) {
        return RegistryKey.of(RegistryKeys.BLOCK, Identifier.of("end-update", name));
    }

    private static RegistryKey<Item> keyOfItem(String name) {
        return RegistryKey.of(RegistryKeys.ITEM, Identifier.of("end-update", name));
    }

    public static void initialize() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register((itemGroup) -> {
            itemGroup.add(ModBlocks.LICHENOUS_ENDSTONE);
        });
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register((itemGroup) -> {
            itemGroup.add(ModBlocks.SNOWBERRY_PLANT);
        });
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register((itemGroup) -> {
            itemGroup.add(ModBlocks.SNOWBERRY_FLOWER);
        });

    }
}
