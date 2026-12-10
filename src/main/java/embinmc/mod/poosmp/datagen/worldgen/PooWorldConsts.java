package embinmc.mod.poosmp.datagen.worldgen;

import embinmc.mod.poosmp.PooSMPMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.NoiseRouterData;
import net.minecraft.world.level.levelgen.NoiseSettings;
import net.minecraft.world.level.levelgen.OverworldFunctionSet;
import net.minecraft.world.level.levelgen.densityfunction.DensityFunction;

public interface PooWorldConsts {
    NoiseSettings NOISE_SETTINGS = new NoiseSettings(-128, 640);

    OverworldFunctionSet<ResourceKey<DensityFunction>> MODIFIED_OVERWORLD_FUNCTIONS = new OverworldFunctionSet<>(
        NoiseRouterData.LARGE_OVERWORLD_FUNCTIONS.temperature(),
        NoiseRouterData.LARGE_OVERWORLD_FUNCTIONS.vegetation(),
        NoiseRouterData.LARGE_OVERWORLD_FUNCTIONS.continents(),
        NoiseRouterData.LARGE_OVERWORLD_FUNCTIONS.erosion(),
        NoiseRouterData.LARGE_OVERWORLD_FUNCTIONS.offset(),
        NoiseRouterData.LARGE_OVERWORLD_FUNCTIONS.factor(),
        NoiseRouterData.LARGE_OVERWORLD_FUNCTIONS.jaggedness(),
        NoiseRouterData.LARGE_OVERWORLD_FUNCTIONS.depth(),
        PooDensityFunctions.SLOPED_CHEESE,
        NoiseRouterData.LARGE_OVERWORLD_FUNCTIONS.preliminarySurfaceLevel(),
        NoiseRouterData.LARGE_OVERWORLD_FUNCTIONS.chunkSurfaceLevel(),
        PooDensityFunctions.FINAL_DENSITY
    );

}
