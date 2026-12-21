package dev.wildlife;

import java.util.ArrayList;
import java.util.List;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;

public final class WildlifeItems {
    public static final Item ANT_SPAWN_EGG = egg("ant_spawn_egg", WildlifeEntities.ANT);
    public static final Item TERMITE_SPAWN_EGG = egg("termite_spawn_egg", WildlifeEntities.TERMITE);
    public static final Item ORCHID_MANTIS_SPAWN_EGG = egg("orchid_mantis_spawn_egg", WildlifeEntities.ORCHID_MANTIS);
    public static final Item GIRAFFE_WEEVIL_SPAWN_EGG = egg("giraffe_weevil_spawn_egg", WildlifeEntities.GIRAFFE_WEEVIL);
    public static final Item GLASSWING_BUTTERFLY_SPAWN_EGG = egg("glasswing_butterfly_spawn_egg", WildlifeEntities.GLASSWING_BUTTERFLY);
    public static final Item FIREFLY_SPAWN_EGG = egg("firefly_spawn_egg", WildlifeEntities.FIREFLY);
    public static final Item LADYBUG_SPAWN_EGG = egg("ladybug_spawn_egg", WildlifeEntities.LADYBUG);
    public static final Item EARTHWORM_SPAWN_EGG = egg("earthworm_spawn_egg", WildlifeEntities.EARTHWORM);
    public static final Item SNAIL_SPAWN_EGG = egg("snail_spawn_egg", WildlifeEntities.SNAIL);
    public static final List<Item> EXTRA_EGGS = new ArrayList<>();

    private WildlifeItems() {}

    private static Item egg(String name, EntityType<?> type) {
        var id = WildlifeMod.id(name);
        var key = ResourceKey.create(Registries.ITEM, id);
        return Registry.register(BuiltInRegistries.ITEM, id,
                new SpawnEggItem(new Item.Properties().setId(key).spawnEgg(type)));
    }

    public static void register() {
        for (int i = 0; i < WildlifeSpecies.ALL.size(); i++) {
            WildlifeSpecies.Species species = WildlifeSpecies.ALL.get(i);
            EXTRA_EGGS.add(egg(species.id() + "_spawn_egg", WildlifeEntities.EXTRA_TYPES.get(i)));
        }
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.SPAWN_EGGS).register(output -> {
            output.accept(ANT_SPAWN_EGG); output.accept(TERMITE_SPAWN_EGG);
            output.accept(ORCHID_MANTIS_SPAWN_EGG); output.accept(GIRAFFE_WEEVIL_SPAWN_EGG);
            output.accept(GLASSWING_BUTTERFLY_SPAWN_EGG); output.accept(FIREFLY_SPAWN_EGG);
            output.accept(LADYBUG_SPAWN_EGG); output.accept(EARTHWORM_SPAWN_EGG);
            output.accept(SNAIL_SPAWN_EGG);
            EXTRA_EGGS.forEach(output::accept);
        });
    }
}
