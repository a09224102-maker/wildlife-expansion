package dev.wildlife;

import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class WildlifeMod implements ModInitializer {
    public static final String MOD_ID = "wildlife";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    @Override
    public void onInitialize() {
        WildlifeEntities.register();
        WildlifeBlocks.register();
        WildlifeItems.register();
        WildlifeSpawns.register();

        LOGGER.info("Wildlife Expansion loaded: insects, decomposers, nests, and slime mold are ready.");
    }
}
