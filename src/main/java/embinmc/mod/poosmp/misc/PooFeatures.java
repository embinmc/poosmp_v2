package embinmc.mod.poosmp.misc;

import embinmc.mod.poosmp.PooSMPMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.feature.Feature;

public interface PooFeatures {
    ResourceKey<Feature> DIM_MOSS_PATCH_BONEMEAL = createKey("dim_moss_patch_bonemeal");

    static ResourceKey<Feature> createKey(String id) {
        return ResourceKey.create(Registries.FEATURE, PooSMPMod.id(id));
    }
}
