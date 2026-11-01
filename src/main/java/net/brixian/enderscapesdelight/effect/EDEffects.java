package net.brixian.enderscapesdelight.effect;
import net.brixian.enderscapesdelight.EnderscapesDelight;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.penumbra.enderscape.Enderscape;
import net.penumbra.enderscape.registry.sound.EnderscapeMobEffectSounds;

public class EDEffects {

    public static final Holder<MobEffect> HIGH_GRAVITY = (Holder<MobEffect>) register("high_gravity", new HighGravityEffect()
            .addAttributeModifier(Attributes.GRAVITY, Enderscape.id("effect.low_gravity.gravity"), 2.6, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)
            .addAttributeModifier(Attributes.SAFE_FALL_DISTANCE, Enderscape.id("effect.low_gravity.fall_damage_multiplier"), 2.0, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)
            .withSoundOnAdded(EnderscapeMobEffectSounds.LOW_GRAVITY_APPLY)
    );

    private static Holder.Reference<MobEffect> register(String name, MobEffect effect) {
        return Registry.registerForHolder(BuiltInRegistries.MOB_EFFECT, EnderscapesDelight.id(name), effect);
    }


    public static void register() {
    }
}