package mod.ender.update.worldgen;

import java.util.function.Predicate;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectionContext;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.world.biome.BiomeKeys;
import net.minecraft.world.gen.GenerationStep;

public final class ModWorldgen {
    private static final Predicate<BiomeSelectionContext> OUTER_END_BIOMES = BiomeSelectors.includeByKey(
            BiomeKeys.END_HIGHLANDS,
            BiomeKeys.END_MIDLANDS,
            BiomeKeys.END_BARRENS,
            BiomeKeys.SMALL_END_ISLANDS
    );

    private ModWorldgen() {
    }

    public static void register() {
        BiomeModifications.addFeature(
                OUTER_END_BIOMES,
                GenerationStep.Feature.VEGETAL_DECORATION,
                RegistryKey.of(RegistryKeys.PLACED_FEATURE, Identifier.of("end-update", "lichenous_endstone_patch"))
        );

        BiomeModifications.addFeature(
                OUTER_END_BIOMES,
                GenerationStep.Feature.VEGETAL_DECORATION,
                RegistryKey.of(RegistryKeys.PLACED_FEATURE, Identifier.of("end-update", "blue_lichen_patch"))
        );

        BiomeModifications.addFeature(
                OUTER_END_BIOMES,
                GenerationStep.Feature.VEGETAL_DECORATION,
                RegistryKey.of(RegistryKeys.PLACED_FEATURE, Identifier.of("end-update", "snowberry_tree"))
        );
    }
}
