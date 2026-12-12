package embinmc.mod.poosmp.misc;

import embinmc.mod.poosmp.PooSMPMod;
import embinmc.mod.strangeitems.StrangeRegistries;
import embinmc.mod.strangeitems.tracker.Trigger;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;

public interface PooTriggers {
    Trigger USE_BIOME_STICK = register("use_biome_stick");
    Trigger BIOME_FILLED = register("biome_filled");

    private static Trigger register(final String id) {
        Identifier identifier = PooSMPMod.id(id);
        return Registry.register(StrangeRegistries.TRIGGER, identifier, new Trigger(identifier));
    }

    static void init() {}
}
