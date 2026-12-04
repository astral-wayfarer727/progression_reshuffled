package astro.progression_reshuffled.util;

import astro.progression_reshuffled.ProgressionReshuffled;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;

public class PRSound {
    public static final SoundEvent REVENANT_IDLE = registerSoundEvent("revenant_idle");
    public static final SoundEvent REVENANT_HURT = registerSoundEvent("revenant_hurt");
    public static final SoundEvent REVENANT_DEATH = registerSoundEvent("revenant_death");
    public static final SoundEvent REVENANT_STEP = registerSoundEvent("revenant_step");

    public static final SoundEvent ENDERSENT_IDLE = registerSoundEvent("endersent_idle");
    public static final SoundEvent ENDERSENT_HURT = registerSoundEvent("endersent_hurt");
    public static final SoundEvent ENDERSENT_ANGRY = registerSoundEvent("endersent_angry");
    public static final SoundEvent ENDERSENT_DEATH = registerSoundEvent("endersent_death");
    public static final SoundEvent ENDERSENT_STEP = registerSoundEvent("endersent_step");

    private static SoundEvent registerSoundEvent(String name) {
        Identifier id = Identifier.of(ProgressionReshuffled.MOD_ID, name);
        return Registry.register(Registries.SOUND_EVENT, id, SoundEvent.of(id));
    }

    public static void registerSounds() {
        ProgressionReshuffled.LOGGER.info("Registering Sounds for " + ProgressionReshuffled.MOD_ID);
    }
}
