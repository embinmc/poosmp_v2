package embinmc.mod.poosmp.datagen.worldgen;

import embinmc.mod.poosmp.PooSMPMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.valueproviders.*;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.carver.CaveWorldCarver;
import net.minecraft.world.level.levelgen.carver.WorldCarver;
import net.minecraft.world.level.levelgen.heightproviders.ConstantHeight;

public interface PooCarvers {
    ResourceKey<WorldCarver> CAVE = create("cave");
    ResourceKey<WorldCarver> CAVE_EXTRA_UNDERGROUND = create("cave_extra_underground");
    ResourceKey<WorldCarver> CANYON = create("canyon");

    private static ResourceKey<WorldCarver> create(String id) {
        return ResourceKey.create(Registries.CARVER, PooSMPMod.id(id));
    }

    static void bootstrap(final BootstrapContext<WorldCarver> context) {
        context.register(CAVE, new CaveWorldCarver(
            0.01f,
            ConstantHeight.of(VerticalAnchor.absolute(0)),
            new ConstantInt(0),
            constantFloat(0f),
            false,
            constantFloat(0f),
            constantFloat(0f),
            constantFloat(0f),
            constantFloat(0f),
            constantFloat(0f)
        ));
        context.register(CAVE_EXTRA_UNDERGROUND, new CaveWorldCarver(
            0.01f,
            ConstantHeight.of(VerticalAnchor.absolute(0)),
            new ConstantInt(0),
            constantFloat(0f),
            false,
            constantFloat(0f),
            constantFloat(0f),
            constantFloat(0f),
            constantFloat(0f),
            constantFloat(0f)
        ));
        context.register(CANYON, new CaveWorldCarver(
            0.01f,
            ConstantHeight.of(VerticalAnchor.absolute(0)),
            new ConstantInt(0),
            constantFloat(0f),
            false,
            constantFloat(0f),
            constantFloat(0f),
            constantFloat(0f),
            constantFloat(0f),
            constantFloat(0f)
        ));
    }

    private static FloatProvider constantFloat(float value) {
        return new ConstantFloat(value);
    }
}
