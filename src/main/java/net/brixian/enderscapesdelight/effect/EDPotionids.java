package net.brixian.enderscapesdelight.effect;

import net.brixian.enderscapesdelight.EnderscapesDelight;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.alchemy.Potion;

public class EDPotionids {
    public static final ResourceKey<Potion> HIGH_GRAVITY = register("high_gravity");

    private static ResourceKey<Potion> register(String name) {
        return ResourceKey.create(Registries.POTION, EnderscapesDelight.id(name));
    }
}
