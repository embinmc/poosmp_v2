package embinmc.mod.poosmp.datagen.worldgen;

import embinmc.mod.poosmp.PooSMPMod;
import embinmc.mod.poosmp.block.PooBlocks;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.OverworldBiomeBuilder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.*;
import net.minecraft.world.level.levelgen.densityfunction.DensityFunction;
import net.minecraft.world.level.levelgen.material.rule.MaterialRule;

import java.util.List;
import java.util.Optional;

public interface PooNoiseGenSettings {
    ResourceKey<NoiseGeneratorSettings> MODIFIED_OVERWORLD = ResourceKey.create(Registries.NOISE_SETTINGS, PooSMPMod.id("modified_overworld"));
    ResourceKey<NoiseGeneratorSettings> MISSINGNO = ResourceKey.create(Registries.NOISE_SETTINGS, PooSMPMod.id("missingno"));
    ResourceKey<NoiseGeneratorSettings> DIMWORLD = ResourceKey.create(Registries.NOISE_SETTINGS, PooSMPMod.id("dimworld"));

    static void bootstrap(final BootstrapContext<NoiseGeneratorSettings> context) {
        context.register(MODIFIED_OVERWORLD, overworld(context, Blocks.STONE, PooSurfaceRules.HYRULE));
        context.register(MISSINGNO, overworld(context, PooBlocks.MISSINGNO_BLOCK, PooSurfaceRules.MISSINGNO));
        context.register(DIMWORLD, overworld(context, Blocks.STONE, PooSurfaceRules.DIMWORLD));
    }

    private static NoiseGeneratorSettings overworld(final BootstrapContext<?> context, final Block baseBlock, final ResourceKey<MaterialRule> materialRule) {
        HolderGetter<DensityFunction> functions = context.lookup(Registries.DENSITY_FUNCTION);
        OverworldFunctionSet<ResourceKey<DensityFunction>> functionNames;
        functionNames = PooWorldConsts.MODIFIED_OVERWORLD_FUNCTIONS;

        Holder<DensityFunction> weirdness = functions.getOrThrow(NoiseRouterData.RIDGES);
        List<SpawnTargetPoint> spawnTarget = new OverworldBiomeBuilder().spawnTarget(functionNames.map(functions::getOrThrow), weirdness);
        NoiseRouter router = NoiseRouterData.overworld(functions, functionNames);
        return new NoiseGeneratorSettings(
            PooWorldConsts.NOISE_SETTINGS,
            baseBlock.defaultBlockState(),
            Blocks.WATER.defaultBlockState(),
            router,
            context.lookup(Registries.MATERIAL_RULE).getOrThrow(materialRule),
            spawnTarget,
            63,
            false,
            Optional.empty(),
            false,
            new NoiseGeneratorSettings.DebugFunctions(
                List.of(
                    new NoiseGeneratorSettings.DebugFunctionEntry("N", router.finalDensity()),
                    new NoiseGeneratorSettings.DebugFunctionEntry("T", router.temperature()),
                    new NoiseGeneratorSettings.DebugFunctionEntry("V", router.vegetation()),
                    new NoiseGeneratorSettings.DebugFunctionEntry("C", router.continents()),
                    new NoiseGeneratorSettings.DebugFunctionEntry("E", router.erosion()),
                    new NoiseGeneratorSettings.DebugFunctionEntry("D", router.depth()),
                    new NoiseGeneratorSettings.DebugFunctionEntry("W", router.ridges()),
                    new NoiseGeneratorSettings.DebugFunctionEntry("PV", NoiseRouterData.peaksAndValleys(router.ridges())),
                    new NoiseGeneratorSettings.DebugFunctionEntry("PS", NoiseRouterData.getFunction(functions, functionNames.preliminarySurfaceLevel()))
                )
            )
        );
    }
}
