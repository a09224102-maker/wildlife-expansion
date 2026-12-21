package dev.wildlife;

import dev.wildlife.entity.WildlifeCreature;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public final class WildlifeEntities {
    public static final EntityType<WildlifeCreature> ANT = create("ant", 0.28F, 0.22F, 3.0D, 0.19D);
    public static final EntityType<WildlifeCreature> TERMITE = create("termite", 0.30F, 0.24F, 4.0D, 0.16D);
    public static final EntityType<WildlifeCreature> ORCHID_MANTIS = create("orchid_mantis", 0.42F, 0.62F, 8.0D, 0.23D);
    public static final EntityType<WildlifeCreature> GIRAFFE_WEEVIL = create("giraffe_weevil", 0.34F, 0.38F, 4.0D, 0.17D);
    public static final EntityType<WildlifeCreature> GLASSWING_BUTTERFLY = create("glasswing_butterfly", 0.42F, 0.34F, 3.0D, 0.20D);
    public static final EntityType<WildlifeCreature> FIREFLY = create("firefly", 0.25F, 0.22F, 2.0D, 0.18D);
    public static final EntityType<WildlifeCreature> LADYBUG = create("ladybug", 0.30F, 0.24F, 4.0D, 0.16D);
    public static final EntityType<WildlifeCreature> EARTHWORM = create("earthworm", 0.34F, 0.16F, 2.0D, 0.08D);
    public static final EntityType<WildlifeCreature> SNAIL = create("snail", 0.34F, 0.28F, 4.0D, 0.06D);

    public static final List<EntityType<WildlifeCreature>> EXTRA_TYPES = new ArrayList<>();

    private WildlifeEntities() {}

    private static EntityType<WildlifeCreature> create(
            String name, float width, float height, double health, double speed) {
        var id = WildlifeMod.id(name);
        var key = ResourceKey.create(Registries.ENTITY_TYPE, id);
        EntityType<WildlifeCreature> type = Registry.register(
                BuiltInRegistries.ENTITY_TYPE, id,
                EntityType.Builder.of(WildlifeCreature::new, MobCategory.CREATURE)
                        .sized(width, height).build(key)
        );
        FabricDefaultAttributeRegistry.register(type, WildlifeCreature.createAttributes(health, speed));
        return type;
    }

    static EntityType<WildlifeCreature> createExtra(String name, boolean insect) {
        float width = insect ? 0.32F : 0.72F;
        float height = insect ? 0.30F : 0.78F;
        double health = insect ? 4.0D : 16.0D;
        double speed = insect ? 0.20D : 0.22D;
        if (name.contains("whale") || name.equals("african_elephant") || name.equals("hippopotamus")) {
            width = 1.8F; height = 1.5F; health = 40.0D; speed = 0.16D;
        }
        if (name.contains("butterfly") || name.contains("moth") || name.contains("dragonfly")) {
            width = 0.46F; height = 0.34F;
        }
        return create(name, width, height, health, speed);
    }

    public static void register() {
        for (WildlifeSpecies.Species species : WildlifeSpecies.ALL) {
            EXTRA_TYPES.add(createExtra(species.id(), species.insect()));
        }
    }
}
