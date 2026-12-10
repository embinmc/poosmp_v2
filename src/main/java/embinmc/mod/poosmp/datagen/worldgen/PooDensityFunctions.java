package embinmc.mod.poosmp.datagen.worldgen;

import embinmc.mod.poosmp.PooSMPMod;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.NoiseRouterData;
import net.minecraft.world.level.levelgen.Noises;
import net.minecraft.world.level.levelgen.densityfunction.DensityFunction;
import net.minecraft.world.level.levelgen.densityfunction.DensityFunctions;
import net.minecraft.world.level.levelgen.synth.NormalNoise;

public interface PooDensityFunctions {
    ResourceKey<DensityFunction> CAVE_ENTRANCES = create("caves/entrances");
    ResourceKey<DensityFunction> CAVE_NOODLE = create("caves/noodle");
    ResourceKey<DensityFunction> SLOPED_CHEESE = create("sloped_cheese");
    ResourceKey<DensityFunction> FINAL_DENSITY = create("final_density");
    ResourceKey<DensityFunction> DEPTH = create("depth");

    private static ResourceKey<DensityFunction> create(String id) {
        return ResourceKey.create(Registries.DENSITY_FUNCTION, PooSMPMod.id(id));
    }

    static void bootstrap(BootstrapContext<DensityFunction> context) {
        HolderGetter<DensityFunction> functions = context.lookup(Registries.DENSITY_FUNCTION);
        HolderGetter<NormalNoise> noises = context.lookup(Registries.NOISE);
        context.register(CAVE_ENTRANCES, DensityFunctions.constant(0.25f));
        context.register(CAVE_NOODLE, DensityFunctions.constant(0.25f));
        context.register(SLOPED_CHEESE, DensityFunctions.clamp(
            DensityFunctions.add(
                DensityFunctions.mul(
                    DensityFunctions.constant(4f),
                    DensityFunctions.quarterNegative(
                        DensityFunctions.mul(
                            DensityFunctions.add(
                                NoiseRouterData.getFunction(functions, NoiseRouterData.LARGE_OVERWORLD_FUNCTIONS.depth()),
                                DensityFunctions.mul(
                                    NoiseRouterData.getFunction(functions, NoiseRouterData.LARGE_OVERWORLD_FUNCTIONS.jaggedness()),
                                    DensityFunctions.halfNegative(
                                        DensityFunctions.noise(noises.getOrThrow(Noises.JAGGED), 1500, 0)
                                    )
                                )
                            ),
                            NoiseRouterData.getFunction(functions, NoiseRouterData.LARGE_OVERWORLD_FUNCTIONS.factor())
                        )
                    )
                ),
                NoiseRouterData.getFunction(functions, NoiseRouterData.BASE_3D_NOISE_OVERWORLD)
            ),
            -1_000_000f, 1.5f
        ));
        DensityFunction slopedCheese = NoiseRouterData.getFunction(functions, SLOPED_CHEESE);
        DensityFunction surfaceWithEntrances = DensityFunctions.min(slopedCheese, NoiseRouterData.getFunction(functions, CAVE_ENTRANCES).mul(5.0F));
        DensityFunction caves = DensityFunctions.rangeChoice(slopedCheese, -1000000.0F, 1.5625F, surfaceWithEntrances, underground(functions, noises, slopedCheese));
        context.register(
            FINAL_DENSITY,
            DensityFunctions.add(
                DensityFunctions.min(
                    NoiseRouterData.postProcess(NoiseRouterData.slideOverworld(false, caves), 4, 8),
                    NoiseRouterData.getFunction(functions, CAVE_NOODLE)
                ),
                DensityFunctions.beardifier()
            )
        );
        context.register(DEPTH, DensityFunctions.rangeChoice(
            NoiseRouterData.getFunction(functions, NoiseRouterData.Y),
            -128, 0,
            DensityFunctions.constant(-1f),
            DensityFunctions.rangeChoice(
                NoiseRouterData.getFunction(functions, NoiseRouterData.Y),
                380, 512,
                DensityFunctions.constant(1f),
                DensityFunctions.constant(0f)
            )
        ));
    }

    private static DensityFunction underground(
        final HolderGetter<DensityFunction> functions, final HolderGetter<NormalNoise> noises, final DensityFunction slopedCheese
    ) {
        DensityFunction spaghetti2DFunction = NoiseRouterData.getFunction(functions, NoiseRouterData.SPAGHETTI_2D);
        DensityFunction spaghettiRoughnessFunction = NoiseRouterData.getFunction(functions, NoiseRouterData.SPAGHETTI_ROUGHNESS_FUNCTION);
        DensityFunction layerNoiseSource = DensityFunctions.noise(noises.getOrThrow(Noises.CAVE_LAYER), 8.0);
        DensityFunction layerizedCavernsFunction = layerNoiseSource.square().mul(4.0F);
        DensityFunction cheese = DensityFunctions.noise(noises.getOrThrow(Noises.CAVE_CHEESE), 0.6666666666666666);
        DensityFunction solidifedCheeseWithTopSlide = DensityFunctions.add(cheese.add(0.27F).clamp(-1.0F, 1.0F), slopedCheese.mul(-0.64F).add(1.5F).clamp(0.0F, 0.5F));
        DensityFunction baseCaveDensity = DensityFunctions.add(layerizedCavernsFunction, solidifedCheeseWithTopSlide);
        DensityFunction undergroundSubtractions = DensityFunctions.min(
            DensityFunctions.min(baseCaveDensity, NoiseRouterData.getFunction(functions, CAVE_ENTRANCES)), DensityFunctions.add(spaghetti2DFunction, spaghettiRoughnessFunction)
        );
        DensityFunction pillarsWithoutCutoff = NoiseRouterData.getFunction(functions, NoiseRouterData.PILLARS);
        DensityFunction pillars = DensityFunctions.rangeChoice(pillarsWithoutCutoff, -1000000.0F, 0.03F, DensityFunctions.constant(-1000000.0F), pillarsWithoutCutoff);
        return DensityFunctions.max(undergroundSubtractions, pillars);
    }
}
