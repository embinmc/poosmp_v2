package embinmc.mod.poosmp.datagen.worldgen;

import embinmc.mod.poosmp.PooSMPMod;
import embinmc.mod.poosmp.block.PooBlocks;
import embinmc.mod.poosmp.misc.PooBiomes;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.material.VanillaMaterialConditions;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Noises;
import net.minecraft.world.level.levelgen.material.MaterialRules;
import net.minecraft.world.level.levelgen.material.condition.MaterialCondition;
import net.minecraft.world.level.levelgen.material.rule.MaterialRule;
import net.minecraft.world.level.levelgen.VerticalAnchor;

public interface PooSurfaceRules {
    ResourceKey<MaterialRule> HYRULE = createKey("hyrule");
    ResourceKey<MaterialRule> DIMWORLD = createKey("dimworld");
    ResourceKey<MaterialRule> MISSINGNO = createKey("missingno");

    private static ResourceKey<MaterialRule> createKey(String id) {
        return ResourceKey.create(Registries.MATERIAL_RULE, PooSMPMod.id(id));
    }

    static void bootstrap(BootstrapContext<MaterialRule> context) {
        context.register(HYRULE, modifiedOverworld(false, context));
        context.register(DIMWORLD, modifiedOverworld(true, context));
        context.register(MISSINGNO, bedrockFloor());
    }

    MaterialRule AIR = makeStateRule(Blocks.AIR);
    MaterialRule BEDROCK = makeStateRule(Blocks.BEDROCK);
    MaterialRule STONE = makeStateRule(Blocks.STONE);
    MaterialRule DEEPSLATE = makeStateRule(Blocks.DEEPSLATE);
    MaterialRule DIRT = makeStateRule(Blocks.DIRT);
    MaterialRule GRASS_BLOCK = makeStateRule(Blocks.GRASS_BLOCK);
    MaterialRule GRAVEL = makeStateRule(Blocks.GRAVEL);
    MaterialRule SAND = makeStateRule(Blocks.SAND);
    MaterialRule SANDSTONE = makeStateRule(Blocks.SANDSTONE);
    MaterialRule WATER = makeStateRule(Blocks.WATER);
    MaterialRule LAVA = makeStateRule(Blocks.LAVA);
    MaterialRule ROOTED_DIRT = makeStateRule(Blocks.ROOTED_DIRT);
    MaterialRule CLAY = makeStateRule(Blocks.CLAY);
    MaterialRule MUD = makeStateRule(Blocks.MUD);
    MaterialRule BLACKSTONE = makeStateRule(Blocks.BLACKSTONE);
    MaterialRule COARSE_DIRT = makeStateRule(Blocks.COARSE_DIRT);
    MaterialRule DIM_MOSS = makeStateRule(PooBlocks.DIM_MOSS_BLOCK);

    private static MaterialRule makeStateRule(final Block block) {
        return MaterialRules.state(block.defaultBlockState());
    }

    // kill me
    static MaterialRule modifiedOverworld(boolean includeBiomeSpecificRules, BootstrapContext<?> context) {
        HolderGetter<Biome> biomes = context.lookup(Registries.BIOME);
        HolderGetter<MaterialCondition> conditions = context.lookup(Registries.MATERIAL_CONDITION);
        MaterialCondition notUnderwater = MaterialRules.waterBlockCheck(-1, 0);
        MaterialCondition aboveWater = MaterialRules.waterBlockCheck(0, 0);
        MaterialCondition notUnderDeepWater = MaterialRules.waterStartCheck(-3, -1);
        MaterialRule surfaceGravel = MaterialRules.sequence(MaterialRules.ifTrue(MaterialRules.getCondition(conditions, VanillaMaterialConditions.ON_CEILING), STONE), GRAVEL);
        MaterialRule surfaceSand = MaterialRules.sequence(MaterialRules.ifTrue(MaterialRules.getCondition(conditions, VanillaMaterialConditions.ON_CEILING), SANDSTONE), SAND);
        MaterialRule surfaceUnderwater = MaterialRules.sequence(
            MaterialRules.ifTrue(surfaceNoiseAbove(1.3), CLAY),
            surfaceSand
        );
        MaterialRule surfaceShore = MaterialRules.sequence(
            MaterialRules.ifTrue(surfaceNoiseAbove(1.4), MUD),
            DIRT
        );
        MaterialRule surfaceLand = MaterialRules.sequence(MaterialRules.ifTrue(aboveWater, GRASS_BLOCK), DIRT);

        MaterialRule biomeSurfaceRule = includeBiomeSpecificRules ? MaterialRules.sequence(
            MaterialRules.ifTrue(
                MaterialRules.isBiome(biomes, PooBiomes.DIMWORLD_GRAVELY_FIELDS),
                MaterialRules.sequence(
                    MaterialRules.ifTrue(surfaceNoiseAbove(0.3), surfaceGravel),
                    MaterialRules.ifTrue(surfaceNoiseAbove(-0.4), DIM_MOSS)
                )
            ),
            MaterialRules.ifTrue(
                MaterialRules.isBiome(biomes, PooBiomes.DIMWORLD_BARRENS),
                MaterialRules.sequence(
                    MaterialRules.ifTrue(surfaceNoiseAbove(0.6), ROOTED_DIRT),
                    MaterialRules.ifTrue(surfaceNoiseAbove(0.2), BLACKSTONE),
                    MaterialRules.ifTrue(surfaceNoiseAbove(-0.7), COARSE_DIRT)
                )
            ),
            surfaceLand
        ) : surfaceLand;

        MaterialRule underSurfaceRule = includeBiomeSpecificRules ? MaterialRules.sequence(
            MaterialRules.ifTrue(
                MaterialRules.isBiome(biomes, PooBiomes.DIMWORLD_GRAVELY_FIELDS),
                MaterialRules.sequence(
                    MaterialRules.ifTrue(surfaceNoiseAbove(0.3), surfaceGravel),
                    MaterialRules.ifTrue(surfaceNoiseAbove(-0.4), DIM_MOSS)
                )
            ),
            MaterialRules.ifTrue(
                MaterialRules.isBiome(biomes, PooBiomes.DIMWORLD_BARRENS),
                MaterialRules.sequence(
                    MaterialRules.ifTrue(surfaceNoiseAbove(0.6), ROOTED_DIRT),
                    MaterialRules.ifTrue(surfaceNoiseAbove(0.2), BLACKSTONE),
                    MaterialRules.ifTrue(surfaceNoiseAbove(-0.7), COARSE_DIRT)
                )
            ),
            DIRT
        ) : DIRT;

        MaterialRule surfaceFinal = MaterialRules.sequence(
            MaterialRules.ifTrue(
                MaterialRules.getCondition(conditions, VanillaMaterialConditions.ON_FLOOR),
                MaterialRules.sequence(
                    MaterialRules.ifTrue(notUnderwater, biomeSurfaceRule),
                    MaterialRules.ifTrue(notUnderDeepWater, surfaceShore),
                    surfaceUnderwater
                )
            ),
            MaterialRules.ifTrue(
                notUnderDeepWater,
                MaterialRules.ifTrue(MaterialRules.getCondition(conditions, VanillaMaterialConditions.UNDER_FLOOR), underSurfaceRule)
            )
        );

        return MaterialRules.sequence(
            MaterialRules.ifTrue(MaterialRules.abovePreliminarySurface(), surfaceFinal), // final surface
            bedrockFloor(),
            MaterialRules.ifTrue(
                MaterialRules.verticalGradient("deepslate", VerticalAnchor.absolute(-25), VerticalAnchor.absolute(-20)),
                DEEPSLATE
            )
        );
    }

    static MaterialRule bedrockFloor() {
        return MaterialRules.ifTrue(
            MaterialRules.verticalGradient("bedrock_floor", VerticalAnchor.bottom(), VerticalAnchor.aboveBottom(5)),
            BEDROCK
        );
    }

    private static MaterialCondition surfaceNoiseAbove(final double threshold) {
        return MaterialRules.noiseCondition2d(Noises.SURFACE, threshold / 8.25, Double.MAX_VALUE);
    }
}
