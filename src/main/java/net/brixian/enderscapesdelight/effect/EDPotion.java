package net.brixian.enderscapesdelight.effect;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.alchemy.Potion;

import java.util.ArrayList;
import java.util.List;

public class EDPotion {
    public static final List<Holder<Potion>> POTIONS = new ArrayList<>();

    public static final Holder<Potion> HIGH_GRAVITY = register(EDPotionids.HIGH_GRAVITY, "enderscape_low_gravity", new MobEffectInstance(EDEffects.HIGH_GRAVITY, 90 * 20));

    public static Holder.Reference<Potion> register(ResourceKey<Potion> key, String potionName, MobEffectInstance instance) {
        Holder.Reference<Potion> holder = Registry.registerForHolder(BuiltInRegistries.POTION, key, new Potion(potionName, instance));
        POTIONS.add(holder);
        return holder;
    }

    public static void register() {
    }
}
