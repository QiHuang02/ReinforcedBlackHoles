package com.mod.rbh.sound;

import com.mod.rbh.ReinforcedBlackHoles;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.ForgeRegistries;
import net.neoforged.neoforge.registries.RegistryObject;

public class RBHSounds {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
            DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, ReinforcedBlackHoles.MODID);

    public static final RegistryObject<SoundEvent> ELECTRIC_BUZZ_STEREO = registerSoundEvent("electric_buzz");
    public static final RegistryObject<SoundEvent> ELECTRIC_BUZZ_MONO = registerSoundEvent("electric_buzz_mono");
    public static final RegistryObject<SoundEvent> RIFLE_SHOOT = registerSoundEvent("rifle_shoot");
    public static final RegistryObject<SoundEvent> RIFLE_RELOAD = registerSoundEvent("reload_full");

    private static RegistryObject<SoundEvent> registerSoundEvent(String name) {
        ResourceLocation id = ResourceLocation.fromNamespaceAndPath(ReinforcedBlackHoles.MODID, name);
        return SOUND_EVENTS.register(name, () -> SoundEvent.createVariableRangeEvent(id));
    }

    public static void register(IEventBus eventBus) {
        SOUND_EVENTS.register(eventBus);
    }
}
