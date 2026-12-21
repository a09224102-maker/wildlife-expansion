package dev.wildlife.client;

import dev.wildlife.WildlifeEntities;
import dev.wildlife.WildlifeMod;
import dev.wildlife.entity.WildlifeCreature;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.world.entity.EntityType;

public final class WildlifeClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        register(WildlifeEntities.ANT); register(WildlifeEntities.TERMITE);
        register(WildlifeEntities.ORCHID_MANTIS); register(WildlifeEntities.GIRAFFE_WEEVIL);
        register(WildlifeEntities.GLASSWING_BUTTERFLY); register(WildlifeEntities.FIREFLY);
        register(WildlifeEntities.LADYBUG); register(WildlifeEntities.EARTHWORM);
        register(WildlifeEntities.SNAIL);
        WildlifeEntities.EXTRA_TYPES.forEach(WildlifeClient::register);
        WildlifeMod.LOGGER.info("Registered renderers for all 209 wildlife species.");
    }

    private static void register(EntityType<WildlifeCreature> type) {
        EntityRendererRegistry.register(type, WildlifeCreatureRenderer::new);
    }
}
