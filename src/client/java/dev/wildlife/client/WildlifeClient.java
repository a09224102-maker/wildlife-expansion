package dev.wildlife.client;

import dev.wildlife.WildlifeEntities;
import dev.wildlife.WildlifeMod;
import dev.wildlife.entity.WildlifeCreature;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;

public final class WildlifeClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        register(WildlifeEntities.ANT);
        register(WildlifeEntities.TERMITE);
        register(WildlifeEntities.ORCHID_MANTIS);
        register(WildlifeEntities.GIRAFFE_WEEVIL);
        register(WildlifeEntities.GLASSWING_BUTTERFLY);
        register(WildlifeEntities.FIREFLY);
        register(WildlifeEntities.LADYBUG);
        register(WildlifeEntities.EARTHWORM);
        register(WildlifeEntities.SNAIL);

        WildlifeMod.LOGGER.info("Wildlife creature renderers registered.");
    }

    @SuppressWarnings("unchecked")
    private static void register(EntityType<WildlifeCreature> type) {
        Registry.register(
                BuiltInClientRegistries.ENTITY_RENDERER,
                BuiltInRegistries.ENTITY_TYPE.getKey(type),
                (EntityRendererProvider<WildlifeCreature>) WildlifeCreatureRenderer::new
        );
    }
}
