package mod.ender.update.worldgen;

import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.feature.DefaultFeatureConfig;
import net.minecraft.world.gen.feature.Feature;

public final class ModFeatures {
    public static final Feature<DefaultFeatureConfig> SNOWBERRY_TREE = Registry.register(
            Registries.FEATURE,
            Identifier.of("end-update", "snowberry_tree"),
            new SnowberryTreeFeature(DefaultFeatureConfig.CODEC)
    );

    private ModFeatures() {
    }

    public static void register() {
    }
}
