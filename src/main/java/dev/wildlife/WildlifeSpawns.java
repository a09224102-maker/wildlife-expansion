package dev.wildlife;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.world.entity.MobCategory;

public final class WildlifeSpawns {
    private WildlifeSpawns() {}

    public static void register() {
        var overworld = BiomeSelectors.foundInOverworld();
        BiomeModifications.addSpawn(overworld, MobCategory.CREATURE, WildlifeEntities.ANT, 12, 2, 4);
        BiomeModifications.addSpawn(overworld, MobCategory.CREATURE, WildlifeEntities.TERMITE, 8, 2, 4);
        BiomeModifications.addSpawn(overworld, MobCategory.CREATURE, WildlifeEntities.ORCHID_MANTIS, 3, 1, 1);
        BiomeModifications.addSpawn(overworld, MobCategory.CREATURE, WildlifeEntities.GIRAFFE_WEEVIL, 4, 1, 2);
        BiomeModifications.addSpawn(overworld, MobCategory.CREATURE, WildlifeEntities.GLASSWING_BUTTERFLY, 8, 1, 2);
        BiomeModifications.addSpawn(overworld, MobCategory.CREATURE, WildlifeEntities.FIREFLY, 7, 2, 4);
        BiomeModifications.addSpawn(overworld, MobCategory.CREATURE, WildlifeEntities.LADYBUG, 7, 1, 2);
        BiomeModifications.addSpawn(overworld, MobCategory.CREATURE, WildlifeEntities.EARTHWORM, 5, 1, 2);
        BiomeModifications.addSpawn(overworld, MobCategory.CREATURE, WildlifeEntities.SNAIL, 4, 1, 2);
        for (int i = 0; i < WildlifeSpecies.ALL.size(); i++) {
            WildlifeSpecies.Species species = WildlifeSpecies.ALL.get(i);
            int weight = species.insect() ? 3 : 2;
            int groupMax = species.insect() ? 4 : 2;
            BiomeModifications.addSpawn(overworld, MobCategory.CREATURE,
                    WildlifeEntities.EXTRA_TYPES.get(i), weight, 1, groupMax);
        }
    }
}
