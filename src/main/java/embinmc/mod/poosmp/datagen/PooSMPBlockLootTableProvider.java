package embinmc.mod.poosmp.datagen;

import embinmc.mod.poosmp.block.PooBlocks;
import embinmc.mod.poosmp.item.PooItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.loot.providers.number.ints.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProvider;
import net.minecraft.world.level.storage.loot.providers.number.ints.UniformGenerator;

import java.util.concurrent.CompletableFuture;

public class PooSMPBlockLootTableProvider extends FabricBlockLootSubProvider {
    protected PooSMPBlockLootTableProvider(FabricPackOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generate() {
        this.createSingleItemTableWithSilkTouch(PooBlocks.POOP_BLOCK, PooItems.POOPLET, this.constant(4));
        this.dropSelf(PooBlocks.MISSINGNO_BLOCK);
        this.dropSelf(PooBlocks.POOP_BRICKS);
        this.dropSelf(PooBlocks.POOP_BRICK_STAIRS);
        this.add(PooBlocks.POOP_BRICK_SLAB, this::createSlabItemTable);
        this.dropSelf(PooBlocks.POOP_BRICK_WALL);
        this.dropSelf(PooBlocks.RED_NETHER_BRICK_FENCE);
        this.dropSelf(PooBlocks.ANNOYANCE_SUS);
        this.dropSelf(PooBlocks.DDE_BLOCK);
        //this.add(PooBlocks.PENIS_BLOCK, block -> this.createSingleItemTableWithSilkTouch(block, Blocks.DIRT));
        this.dropSelf(PooBlocks.BANKERS_TABLE);
        this.dropSelf(PooBlocks.RED_POO_BLOCK);
        this.dropSelf(PooBlocks.DRAGON_ANNOYANCE);
        this.dropSelf(PooBlocks.FAKE_DIRT);
        this.dropSelf(PooBlocks.FAKE_GRASS_BLOCK);
        this.dropSelf(PooBlocks.FAKE_STONE);
        this.dropSelf(PooBlocks.RIGGED_STONE);
        this.dropSelf(PooBlocks.DIM_MOSS_BLOCK);
        this.dropSelf(PooBlocks.DIM_MOSS_CARPET);
        this.dropSelf(PooBlocks.DEHEED_ANNOYANCE);
        this.add(Blocks.GLASS, glass -> this.createSingleItemTableWithSilkTouch(glass, PooItems.GLASS_SHARD, this.uniform(this.constant(5), this.constant(9))));
        this.add(Blocks.GLASS_PANE, glass -> this.createSingleItemTableWithSilkTouch(glass, PooItems.GLASS_SHARD, this.uniform(this.constant(1), this.constant(3))));
        this.dropSelf(PooBlocks.BOOK_MASTERS_TABLE);
    }

    public Holder<ContextIntProvider> constant(int value) {
        return Holder.direct(new ConstantValue(value));
    }

    public Holder<ContextIntProvider> uniform(Holder<ContextIntProvider> min, Holder<ContextIntProvider> max) {
        return Holder.direct(new UniformGenerator(min, max));
    }
}
