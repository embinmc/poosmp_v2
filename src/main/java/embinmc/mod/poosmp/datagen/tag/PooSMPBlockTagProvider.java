package embinmc.mod.poosmp.datagen.tag;

import embinmc.mod.poosmp.block.PooBlockKeys;
import embinmc.mod.poosmp.block.PooBlockTags;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBlockItemTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.references.BlockItemIds;
import net.minecraft.tags.BlockItemTags;
import net.minecraft.tags.BlockTags;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;

public class PooSMPBlockTagProvider extends FabricTagsProvider.BlockTagsProvider {
    public PooSMPBlockTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public String toString() {
        return "PooSMP: " + super.toString();
    }

    @Override
    protected void addTags(HolderLookup.@NonNull Provider wrapperLookup) {
        this.builder(BlockTags.BLOCKS_MOTION_NO_LEAVES).setReplace(false)
            .add(PooBlockKeys.MISSINGNO_BLOCK)
            .add(PooBlockKeys.POOP_BRICKS)
            .add(PooBlockKeys.ANNOYANCE_SUS)
            .add(PooBlockKeys.DDE_BLOCK)
            .add(PooBlockKeys.RED_POO_BLOCK)
            .add(PooBlockKeys.RIGGED_STONE)
            .add(PooBlockKeys.ANNOYANCE_DRAGON)
            .add(PooBlockKeys.ANNOYANCE_DEHEED)
            .add(PooBlockKeys.DIM_MOSS_BLOCK)
            .add(PooBlockKeys.POOP_BLOCK)
            .add(PooBlockKeys.BANKERS_TABLE)
            .add(PooBlockKeys.BOOK_MASTERS_TABLE)
        ;
        this.builder(BlockTags.MINEABLE_WITH_PICKAXE).setReplace(false)
            .add(PooBlockKeys.MISSINGNO_BLOCK)
            .add(PooBlockKeys.POOP_BRICKS)
            .add(PooBlockKeys.POOP_BRICK_STAIRS)
            .add(PooBlockKeys.POOP_BRICK_SLAB)
            .add(PooBlockKeys.RED_NETHER_BRICK_FENCE)
            .add(PooBlockKeys.ANNOYANCE_SUS)
            .add(PooBlockKeys.DDE_BLOCK)
            .add(PooBlockKeys.RED_POO_BLOCK)
            .add(PooBlockKeys.RIGGED_STONE)
            .add(PooBlockKeys.ANNOYANCE_DRAGON)
            .add(PooBlockKeys.ANNOYANCE_DEHEED)
        ;
        this.builder(BlockItemTags.FENCES).setReplace(false)
            .add(PooBlockKeys.RED_NETHER_BRICK_FENCE)
        ;
        this.builder(ConventionalBlockItemTags.FENCES).setReplace(false)
            .add(PooBlockKeys.RED_NETHER_BRICK_FENCE)
        ;
        this.builder(ConventionalBlockItemTags.NETHER_BRICK_FENCES).setReplace(false)
            .add(PooBlockKeys.RED_NETHER_BRICK_FENCE)
        ;
        this.builder(BlockItemTags.STAIRS).setReplace(false)
            .add(PooBlockKeys.POOP_BRICK_STAIRS)
        ;
        this.builder(BlockItemTags.SLABS).setReplace(false)
            .add(PooBlockKeys.POOP_BRICK_SLAB)
        ;
        this.builder(BlockItemTags.WALLS).setReplace(false)
            .add(PooBlockKeys.POOP_BRICK_WALL)
        ;
        this.builder(BlockTags.SUPPORTS_SMALL_DRIPLEAF).setReplace(false)
            .add(BlockItemIds.MUD.block())
            .add(PooBlockKeys.POOP_BLOCK)
            .add(BlockItemIds.PALE_MOSS_BLOCK.block())
        ;
        this.builder(BlockTags.MINEABLE_WITH_AXE).setReplace(false)
            .add(PooBlockKeys.BANKERS_TABLE)
            .add(PooBlockKeys.BOOK_MASTERS_TABLE)
        ;
        this.builder(BlockTags.MINEABLE_WITH_SHOVEL).setReplace(false)
            .add(PooBlockKeys.POOP_BLOCK)
        ;
        this.builder(BlockTags.MINEABLE_WITH_HOE).setReplace(false)
            .add(PooBlockKeys.DIM_MOSS_BLOCK)
            .add(PooBlockKeys.DIM_MOSS_CARPET)
        ;
        this.builder(BlockTags.MOSS_REPLACEABLE).setReplace(false)
            .add(PooBlockKeys.POOP_BLOCK)
            .add(PooBlockKeys.ANNOYANCE_SUS)
        ;
        this.builder(BlockItemTags.MOSS_BLOCKS).setReplace(false)
            .add(PooBlockKeys.DIM_MOSS_BLOCK)
        ;
        this.builder(BlockTags.WASHED_AWAY_BY_FLUIDS)
            .add(PooBlockKeys.DIM_MOSS_CARPET)
        ;
        this.builder(PooBlockTags.INCORRECT_FOR_RED_POO_TOOLS);
        this.builder(PooBlockTags.INCORRECT_FOR_POOP_STAR_TOOLS);
        this.builder(BlockTags.ENDERMAN_HOLDABLE).setReplace(true);
    }
}
