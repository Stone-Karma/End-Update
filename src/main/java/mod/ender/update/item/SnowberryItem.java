package mod.ender.update.item;

import mod.ender.update.EndUpdate;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ConsumableComponent;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.Item;
import net.minecraft.item.consume.ApplyEffectsConsumeEffect;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

import java.util.List;

public class SnowberryItem extends Item {

    public static final RegistryKey<Item> SNOWBERRY_KEY = RegistryKey.of(
            RegistryKeys.ITEM,
            Identifier.of(EndUpdate.MOD_ID, "snowberry")
    );

    public static final FoodComponent FOOD_PROPERTIES = new FoodComponent.Builder()
            .nutrition(2)
            .saturationModifier(0.5f)
            .alwaysEdible()
            .build();

    public static final ConsumableComponent SNOWBERRY_CONSUMABLE = ConsumableComponent.builder()
            .consumeEffect(new ApplyEffectsConsumeEffect(
                    List.of(
                            new StatusEffectInstance(StatusEffects.POISON, 30, 0),
                            new StatusEffectInstance(StatusEffects.NAUSEA, 200, 0),
                            new StatusEffectInstance(StatusEffects.DARKNESS, 100, 0)
                    ),
                    1.0f
            ))
            .build();

    public SnowberryItem(Settings settings) {
        super(settings);
    }
}