package mod.ender.update.item;

import mod.ender.update.EndUpdate;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {
    public static final Item SNOWBERRY = registerItem(
            "snowberry",
            new SnowberryItem(
                    new Item.Settings()
                            .registryKey(SnowberryItem.SNOWBERRY_KEY)
                            .food(SnowberryItem.FOOD_PROPERTIES)
                            .component(DataComponentTypes.CONSUMABLE, SnowberryItem.SNOWBERRY_CONSUMABLE)
                            .maxCount(64)
            )
    );

    public static final Item STEWED_SNOWBERRY = registerItem(
            "stewed_snowberry",
            new StewedSnowberryItem(
                    new Item.Settings()
                            .registryKey(StewedSnowberryItem.STEWED_SNOWBERRY_KEY)
                            .food(StewedSnowberryItem.FOOD_PROPERTIES)
                            .component(DataComponentTypes.CONSUMABLE, StewedSnowberryItem.STEWED_SNOWBERRY_CONSUMABLE)
                            .maxCount(64)
            )
    );

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(EndUpdate.MOD_ID, name), item);
    }

    public static void register() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {
            entries.add(SNOWBERRY);
            entries.add(STEWED_SNOWBERRY);
        });
    }
}
