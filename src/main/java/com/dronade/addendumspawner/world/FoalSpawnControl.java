package com.dronade.addendumspawner.world;

import com.dronade.addendumspawner.AddendumSpawner;
import com.dronade.addendumspawner.ModConfig;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraftforge.event.entity.living.MobSpawnEvent;
import net.minecraftforge.registries.ForgeRegistries;

public final class FoalSpawnControl {
    // when spawnFoals is false, we mark natural foals to make them adults when tracked
    private static final String FORCE_ADULT_TAG = "addendumspawner.force_adult";

    private FoalSpawnControl() {}

    public static void onFinalizeSpawn(MobSpawnEvent.FinalizeSpawn event) {
        if (ModConfig.spawnFoals()) return;

        // foals are only marked for natural world spawns, not player-created ones (i.e. breeding).
        MobSpawnType spawnType = event.getSpawnType();
        if (spawnType != MobSpawnType.NATURAL && spawnType != MobSpawnType.CHUNK_GENERATION) return;

        ResourceLocation entityId = ForgeRegistries.ENTITY_TYPES.getKey(event.getEntity().getType());
        if (entityId == null || !AddendumSpawner.SPAWNED_ENTITY_IDS.contains(entityId)) return;

        if (!(event.getEntity() instanceof AgeableMob)) return;

        event.getEntity().getPersistentData().putBoolean(FORCE_ADULT_TAG, true);
    }

    // we convert them to adults when a player starts tracking them for reliability,
    // cause the server may not have loaded the entity yet when it spawns
    public static void onPlayerStartTrackingTarget(Entity entity) {
        if (ModConfig.spawnFoals()) return;
        if (!(entity instanceof AgeableMob ageable)) return;
        if (!entity.getPersistentData().getBoolean(FORCE_ADULT_TAG)) return;

        if (ageable.isBaby()) {
            ageable.setAge(0);
        }
        // removing the tag so they're the same as any other adult horse & aren't rechecked
        entity.getPersistentData().remove(FORCE_ADULT_TAG);
    }
}

