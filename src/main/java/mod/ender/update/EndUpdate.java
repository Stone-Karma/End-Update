package mod.ender.update;

import mod.ender.update.block.ModBlocks;
import mod.ender.update.item.ModItems;
import net.fabricmc.api.ModInitializer;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static mod.ender.update.block.ModBlocks.initialize;

public class EndUpdate implements ModInitializer {
	public static final String MOD_ID = "end-update";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		initialize();
		ModItems.register();
		LOGGER.info("Hello Fabric world!");
	}

	public static Identifier id(String path) {
		return Identifier.of(MOD_ID, path);
	}
}
