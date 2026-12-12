package embinmc.mod.poosmp.datagen.tag;

import embinmc.mod.poosmp.item.PooItemKeys;
import embinmc.mod.poosmp.item.PooItemTags;
import embinmc.mod.strangeitems.tracker.TrackerItemTags;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBlockItemTags;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.references.BlockItemIds;
import net.minecraft.references.ItemIds;
import net.minecraft.tags.BlockItemTags;
import net.minecraft.tags.ItemTags;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;

public class PooSMPItemTagProvider extends FabricTagsProvider.ItemTagsProvider {
    public PooSMPItemTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public String toString() {
        return "PooSMP: " + super.toString();
    }

    @Override
    protected void addTags(HolderLookup.@NonNull Provider wrapperLookup) {
        this.builder(BlockItemTags.FENCES).setReplace(false)
            .add(PooItemKeys.RED_NETHER_BRICK_FENCE)
        ;
        this.builder(ConventionalBlockItemTags.FENCES).setReplace(false)
            .add(PooItemKeys.RED_NETHER_BRICK_FENCE)
        ;
        this.builder(ConventionalBlockItemTags.NETHER_BRICK_FENCES).setReplace(false)
            .add(PooItemKeys.RED_NETHER_BRICK_FENCE)
        ;
        this.builder(BlockItemTags.STAIRS).setReplace(false)
            .add(PooItemKeys.POOP_BRICK_STAIRS)
        ;
        this.builder(BlockItemTags.SLABS).setReplace(false)
            .add(PooItemKeys.POOP_BRICK_SLAB)
        ;
        this.builder(BlockItemTags.WALLS).setReplace(false)
            .add(PooItemKeys.POOP_BRICK_WALL)
        ;
        this.builder(BlockItemTags.MOSS_BLOCKS).setReplace(false)
            .add(PooItemKeys.DIM_MOSS_BLOCK)
        ;

        this.builder(ItemTags.SWORDS).setReplace(false)
            .add(PooItemKeys.RED_POO_SWORD)
            .add(PooItemKeys.POOP_STAR_SWORD)
        ;
        this.builder(ItemTags.PICKAXES).setReplace(false)
            .add(PooItemKeys.RED_POO_PICKAXE)
            .add(PooItemKeys.POOP_STAR_PICKAXE)
        ;
        this.builder(ItemTags.AXES).setReplace(false)
            .add(PooItemKeys.RED_POO_AXE)
            .add(PooItemKeys.POOP_STAR_AXE)
        ;
        this.builder(ItemTags.SHOVELS).setReplace(false)
            .add(PooItemKeys.RED_POO_SHOVEL)
            .add(PooItemKeys.POOP_STAR_SHOVEL)
        ;
        this.builder(ItemTags.HOES).setReplace(false)
            .add(PooItemKeys.RED_POO_HOE)
            .add(PooItemKeys.POOP_STAR_HOE)
        ;
        this.builder(ItemTags.HEAD_ARMOR).setReplace(false)
            .add(PooItemKeys.RED_POO_HELMET)
            .add(PooItemKeys.POOP_STAR_HELMET)
        ;
        this.builder(ItemTags.CHEST_ARMOR).setReplace(false)
            .add(PooItemKeys.RED_POO_CHESTPLATE)
            .add(PooItemKeys.POOP_STAR_CHESTPLATE)
        ;
        this.builder(ItemTags.LEG_ARMOR).setReplace(false)
            .add(PooItemKeys.RED_POO_LEGGINGS)
            .add(PooItemKeys.POOP_STAR_LEGGINGS)
        ;
        this.builder(ItemTags.FOOT_ARMOR).setReplace(false)
            .add(PooItemKeys.RED_POO_BOOTS)
            .add(PooItemKeys.POOP_STAR_BOOTS)
        ;

        this.builder(PooItemTags.RED_POO_ARMOR_SET)
            .add(PooItemKeys.RED_POO_HELMET)
            .add(PooItemKeys.RED_POO_CHESTPLATE)
            .add(PooItemKeys.RED_POO_LEGGINGS)
            .add(PooItemKeys.RED_POO_BOOTS)
        ;
        this.builder(PooItemTags.RED_POO_TOOL_SET)
            .add(PooItemKeys.RED_POO_SWORD)
            .add(PooItemKeys.RED_POO_PICKAXE)
            .add(PooItemKeys.RED_POO_AXE)
            .add(PooItemKeys.RED_POO_SHOVEL)
            .add(PooItemKeys.RED_POO_HOE)
        ;
        this.builder(PooItemTags.RED_POO_SET)
            .addTag(PooItemTags.RED_POO_TOOL_SET)
            .addTag(PooItemTags.RED_POO_ARMOR_SET)
        ;

        this.builder(ItemTags.TRIMMABLE_ARMOR).setReplace(false)
            .add(ItemIds.WOODEN_SWORD)
            .add(ItemIds.WOODEN_PICKAXE)
            .add(ItemIds.WOODEN_AXE)
            .add(ItemIds.WOODEN_SHOVEL)
            .add(ItemIds.WOODEN_HOE)
            .add(ItemIds.STONE_SWORD)
            .add(ItemIds.STONE_PICKAXE)
            .add(ItemIds.STONE_AXE)
            .add(ItemIds.STONE_SHOVEL)
            .add(ItemIds.STONE_HOE)
            .add(ItemIds.COPPER_SWORD)
            .add(ItemIds.COPPER_PICKAXE)
            .add(ItemIds.COPPER_AXE)
            .add(ItemIds.COPPER_SHOVEL)
            .add(ItemIds.COPPER_HOE)
            .add(ItemIds.IRON_SWORD)
            .add(ItemIds.IRON_PICKAXE)
            .add(ItemIds.IRON_AXE)
            .add(ItemIds.IRON_SHOVEL)
            .add(ItemIds.IRON_HOE)
            .add(ItemIds.GOLDEN_SWORD)
            .add(ItemIds.GOLDEN_PICKAXE)
            .add(ItemIds.GOLDEN_AXE)
            .add(ItemIds.GOLDEN_SHOVEL)
            .add(ItemIds.GOLDEN_HOE)
            .add(ItemIds.DIAMOND_SWORD)
            .add(ItemIds.DIAMOND_PICKAXE)
            .add(ItemIds.DIAMOND_AXE)
            .add(ItemIds.DIAMOND_SHOVEL)
            .add(ItemIds.DIAMOND_HOE)
            .add(ItemIds.NETHERITE_SWORD)
            .add(ItemIds.NETHERITE_PICKAXE)
            .add(ItemIds.NETHERITE_AXE)
            .add(ItemIds.NETHERITE_SHOVEL)
            .add(ItemIds.NETHERITE_HOE)
            .addTag(PooItemTags.RED_POO_SET)
            .addTag(PooItemTags.POOP_STAR_SET)
        ;

        this.builder(PooItemTags.BANK_NOTES)
            .add(PooItemKeys.ONE_DOLLAR_BILL)
            .add(PooItemKeys.TWO_DOLLAR_BILL)
            .add(PooItemKeys.FIVE_DOLLAR_BILL)
            .add(PooItemKeys.TEN_DOLLAR_BILL)
            .add(PooItemKeys.TWENTY_FIVE_DOLLAR_BILL)
            .add(PooItemKeys.FIFTY_DOLLAR_BILL)
            .add(PooItemKeys.HUNDRED_DOLLAR_BILL)
            .add(PooItemKeys.CHEQUE)
        ;
        this.builder(PooItemTags.DOESNT_SHOW_SELL_VALUE_TOOLTIP)
                .addTag(PooItemTags.BANK_NOTES)
        ;
        this.builder(PooItemTags.CONVERTIBLE_DISCS)
                .add(PooItemKeys.BLANK_MUSIC_DISC)
                .add(ItemIds.MUSIC_DISC_13)
        ;
        this.builder(PooItemTags.MAKES_NETHER_BRICKS_RED)
                .add(ItemIds.DYE.red())
                .add(BlockItemIds.NETHER_WART.item())
                .addOptionalTag(ConventionalItemTags.RED_DYES)
        ;
        this.builder(PooItemTags.POOSMP_DISCS)
            .add(PooItemKeys.DISC_TRIFECTA_CAP)
            .add(PooItemKeys.DISC_BUTTERFLIES_INSTRUMENTAL)
            .add(PooItemKeys.DISC_BUDDY_HOLLY)
            .add(PooItemKeys.DISC_STEREO_MADNESS)
            .add(PooItemKeys.DISC_NOT_LIKE_US)
            .add(PooItemKeys.DISC_RESISTANCE_INSTR)
            .add(PooItemKeys.DISC_BLISS_INSTRUMENTAL)
            .add(PooItemKeys.DISC_ENDLESSLY_INSTRUMENTAL)
            .add(PooItemKeys.DISC_ENDLESSLY)
            .add(PooItemKeys.DISC_ENDLESSLY_STEREO)
            .add(PooItemKeys.DISC_STORY_OF_UNDERTALE)
            .add(PooItemKeys.DISC_SKIBIDI_PENGUINMOD_SONG)
            .add(PooItemKeys.DISC_HURT_SM64_SOUNDFONT)
        ;
        this.builder(ItemTags.CREEPER_DROP_MUSIC_DISCS).setReplace(false).addTag(PooItemTags.POOSMP_DISCS);

        this.builder(PooItemTags.RED_POO_CONVERTIBLE_SWORD)
            .add(ItemIds.  DIAMOND_SWORD)
            .add(ItemIds.NETHERITE_SWORD);
        this.builder(PooItemTags.RED_POO_CONVERTIBLE_PICKAXE)
            .add(ItemIds.  DIAMOND_PICKAXE)
            .add(ItemIds.NETHERITE_PICKAXE);
        this.builder(PooItemTags.RED_POO_CONVERTIBLE_AXE)
            .add(ItemIds.  DIAMOND_AXE)
            .add(ItemIds.NETHERITE_AXE);
        this.builder(PooItemTags.RED_POO_CONVERTIBLE_SHOVEL)
            .add(ItemIds.  DIAMOND_SHOVEL)
            .add(ItemIds.NETHERITE_SHOVEL);
        this.builder(PooItemTags.RED_POO_CONVERTIBLE_HOE)
            .add(ItemIds.  DIAMOND_HOE)
            .add(ItemIds.NETHERITE_HOE);
        this.builder(PooItemTags.RED_POO_CONVERTIBLE_HELMET)
            .add(ItemIds.  DIAMOND_HELMET)
            .add(ItemIds.NETHERITE_HELMET);
        this.builder(PooItemTags.RED_POO_CONVERTIBLE_CHESTPLATE)
            .add(ItemIds.  DIAMOND_CHESTPLATE)
            .add(ItemIds.NETHERITE_CHESTPLATE);
        this.builder(PooItemTags.RED_POO_CONVERTIBLE_LEGGINGS)
            .add(ItemIds.  DIAMOND_LEGGINGS)
            .add(ItemIds.NETHERITE_LEGGINGS);
        this.builder(PooItemTags.RED_POO_CONVERTIBLE_BOOTS)
            .add(ItemIds.  DIAMOND_BOOTS)
            .add(ItemIds.NETHERITE_BOOTS);
        this.builder(PooItemTags.RED_POO_REPAIR_ITEMS).add(PooItemKeys.RED_POO_INGOT);

        this.builder(PooItemTags.POOP_STAR_ARMOR_SET)
            .add(PooItemKeys.POOP_STAR_HELMET)
            .add(PooItemKeys.POOP_STAR_CHESTPLATE)
            .add(PooItemKeys.POOP_STAR_LEGGINGS)
            .add(PooItemKeys.POOP_STAR_BOOTS)
        ;
        this.builder(PooItemTags.POOP_STAR_TOOL_SET)
            .add(PooItemKeys.POOP_STAR_SWORD)
            .add(PooItemKeys.POOP_STAR_PICKAXE)
            .add(PooItemKeys.POOP_STAR_AXE)
            .add(PooItemKeys.POOP_STAR_SHOVEL)
            .add(PooItemKeys.POOP_STAR_HOE)
        ;
        this.builder(PooItemTags.POOP_STAR_SET)
            .addTag(PooItemTags.POOP_STAR_TOOL_SET)
            .addTag(PooItemTags.POOP_STAR_ARMOR_SET)
        ;
        this.builder(PooItemTags.POOP_STAR_CONVERTIBLE_SWORD)
            .add(ItemIds.DIAMOND_SWORD)
            .add(ItemIds.NETHERITE_SWORD)
            .add(PooItemKeys.RED_POO_SWORD)
        ;
        this.builder(PooItemTags.POOP_STAR_CONVERTIBLE_PICKAXE)
            .add(ItemIds.DIAMOND_PICKAXE)
            .add(ItemIds.NETHERITE_PICKAXE)
            .add(PooItemKeys.RED_POO_PICKAXE)
        ;
        this.builder(PooItemTags.POOP_STAR_CONVERTIBLE_AXE)
            .add(ItemIds.DIAMOND_AXE)
            .add(ItemIds.NETHERITE_AXE)
            .add(PooItemKeys.RED_POO_AXE)
        ;
        this.builder(PooItemTags.POOP_STAR_CONVERTIBLE_SHOVEL)
            .add(ItemIds.DIAMOND_SHOVEL)
            .add(ItemIds.NETHERITE_SHOVEL)
            .add(PooItemKeys.RED_POO_SHOVEL)
        ;
        this.builder(PooItemTags.POOP_STAR_CONVERTIBLE_HOE)
            .add(ItemIds.DIAMOND_HOE)
            .add(ItemIds.NETHERITE_HOE)
            .add(PooItemKeys.RED_POO_HOE)
        ;
        this.builder(PooItemTags.POOP_STAR_CONVERTIBLE_HELMET)
            .add(ItemIds.DIAMOND_HELMET)
            .add(ItemIds.NETHERITE_HELMET)
            .add(PooItemKeys.RED_POO_HELMET)
        ;
        this.builder(PooItemTags.POOP_STAR_CONVERTIBLE_CHESTPLATE)
            .add(ItemIds.DIAMOND_CHESTPLATE)
            .add(ItemIds.NETHERITE_CHESTPLATE)
            .add(PooItemKeys.RED_POO_CHESTPLATE)
        ;
        this.builder(PooItemTags.POOP_STAR_CONVERTIBLE_LEGGINGS)
            .add(ItemIds.DIAMOND_LEGGINGS)
            .add(ItemIds.NETHERITE_LEGGINGS)
            .add(PooItemKeys.RED_POO_LEGGINGS)
        ;
        this.builder(PooItemTags.POOP_STAR_CONVERTIBLE_BOOTS)
            .add(ItemIds.DIAMOND_BOOTS)
            .add(ItemIds.NETHERITE_BOOTS)
            .add(PooItemKeys.RED_POO_BOOTS)
        ;
        this.builder(PooItemTags.TRACKERS_BIOME_STICK)
            .add(PooItemKeys.BIOME_STICK)
        ;
        this.builder(TrackerItemTags.TRACKER_BLOCKS_MINED)
            .forceAddTag(PooItemTags.TRACKERS_BIOME_STICK)
        ;
        this.builder(PooItemTags.POOP_STAR_REPAIR_ITEMS).add(PooItemKeys.POOP_STAR);
    }
}
