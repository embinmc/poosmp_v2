package embinmc.mod.poosmp.datagen;

import embinmc.mod.poosmp.PooSMPMod;
import embinmc.mod.poosmp.block.PooBlockFamilies;
import embinmc.mod.poosmp.block.PooBlocks;
import embinmc.mod.poosmp.item.PooEquipmentAssets;
import embinmc.mod.poosmp.item.PooItems;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.color.item.Dye;
import net.minecraft.client.color.item.GrassColorSource;
import net.minecraft.client.color.item.ItemTintSources;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.model.*;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.client.renderer.item.SelectItemModel;
import net.minecraft.client.renderer.item.properties.select.TrimMaterialProperty;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;
import net.minecraft.world.item.equipment.trim.TrimMaterial;
import net.minecraft.world.item.equipment.trim.TrimMaterials;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import org.jspecify.annotations.NonNull;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class PooSMPModelProvider extends FabricModelProvider {
    public static final ModelTemplate TWO_LAYERED_HANDHELD = new ModelTemplate(Optional.of(Identifier.withDefaultNamespace("item/handheld")), Optional.empty(), TextureSlot.LAYER0, TextureSlot.LAYER1);
    public static final Identifier TRIM_PREFIX_SWORD = prefixForSlotTrim("sword");
    public static final Identifier TRIM_PREFIX_PICKAXE = prefixForSlotTrim("pickaxe");
    public static final Identifier TRIM_PREFIX_AXE = prefixForSlotTrim("axe");
    public static final Identifier TRIM_PREFIX_SHOVEL = prefixForSlotTrim("shovel");
    public static final Identifier TRIM_PREFIX_HOE = prefixForSlotTrim("hoe");
    protected @NonNull BlockModelGenerators bmg = null;
    protected @NonNull ItemModelGenerators img = null;

    public static Identifier prefixForSlotTrim(String string) {
        return PooSMPMod.id("trims/items/" + string + "_trim");
    }

    public PooSMPModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public @NonNull String getName() {
        return "PooSMP: " + super.getName();
    }

    @Override // FOR BLOCKS, STICKS, AND PREDEFINED ITEM MODELS
    public void generateBlockStateModels(@NonNull BlockModelGenerators gen) {
        this.bmg = gen;
        Identifier stickId = ModelLocationUtils.getModelLocation(Items.STICK);
        gen.registerSimpleItemModel(PooItems.POOP_STICK, stickId);
        gen.registerSimpleItemModel(PooItems.SERVER_SAYS_WHAT_STICK, stickId);
        gen.registerSimpleItemModel(PooItems.BIOME_STICK, stickId);
        gen.registerSimpleItemModel(PooItems.BOOM_STICK, stickId);
        gen.registerSimpleItemModel(PooItems.ZOMBIE_STICK, stickId);
        gen.registerSimpleItemModel(PooItems.WEDDING_RING, PooSMPMod.id("item/wedding_ring"));
        gen.registerSimpleItemModel(PooItems.WARP_STICK, stickId);
        gen.registerSimpleItemModel(PooItems.ZAP_STICK, stickId);
        gen.registerSimpleItemModel(PooItems.VILLAGER_STICK, stickId);
        gen.registerSimpleItemModel(PooItems.NULL_STICK, stickId);
        gen.registerSimpleItemModel(PooItems.JUMPSCARE_STICK, stickId);
        gen.registerSimpleItemModel(PooItems.FUN_STICK, stickId);
        gen.registerSimpleItemModel(PooItems.DIMWORLD_STICK, stickId);
        gen.registerSimpleItemModel(PooItems.FROG_STICK, stickId);
        gen.registerSimpleItemModel(PooItems.WIND_STICK, stickId);
        gen.registerSimpleItemModel(PooItems.FAKE_DIRT, ModelLocationUtils.getModelLocation(Blocks.DIRT));
        gen.registerSimpleTintedItemModel(PooBlocks.FAKE_GRASS_BLOCK, ModelLocationUtils.getModelLocation(Blocks.GRASS_BLOCK), new GrassColorSource());
        gen.registerSimpleItemModel(PooItems.FAKE_STONE, ModelLocationUtils.getModelLocation(Blocks.STONE));
        gen.registerSimpleItemModel(PooItems.RIGGED_STONE, ModelLocationUtils.getModelLocation(Blocks.STONE));
        gen.registerSimpleItemModel(PooItems.PENIS_BLOCK, PooSMPMod.id("block/penis"));

        gen.createTrivialCube(PooBlocks.POOP_BLOCK);
        gen.createTrivialCube(PooBlocks.MISSINGNO_BLOCK);
        gen.family(PooBlocks.POOP_BRICKS).generateFor(PooBlockFamilies.POOP_BRICKS);
        this.createCustomFence(PooBlocks.RED_NETHER_BRICK_FENCE, Blocks.RED_NETHER_BRICKS);
        gen.createTrivialCube(PooBlocks.ANNOYANCE_SUS);
        gen.createTrivialCube(PooBlocks.DDE_BLOCK);
        gen.createTrivialCube(PooBlocks.BANKERS_TABLE);
        gen.createTrivialCube(PooBlocks.RED_POO_BLOCK);
        gen.createTrivialCube(PooBlocks.DRAGON_ANNOYANCE);
        gen.createFullAndCarpetBlocks(PooBlocks.DIM_MOSS_BLOCK, PooBlocks.DIM_MOSS_CARPET);
        gen.createTrivialCube(PooBlocks.DEHEED_ANNOYANCE);
        gen.createTrivialCube(PooBlocks.BOOK_MASTERS_TABLE);
    }

    @Override // FOR NEW ITEMS
    public void generateItemModels(@NonNull ItemModelGenerators gen) {
        this.img = gen;
        this.generateTrimmedTools(gen);
        gen.generateFlatItem(PooItems.DIAMOND_SHARD, ModelTemplates.FLAT_ITEM);
        gen.generateFlatItem(PooItems.RED_NETHER_BRICK, ModelTemplates.FLAT_ITEM);
        gen.generateFlatItem(PooItems.POOP_BRICK, ModelTemplates.FLAT_ITEM);
        gen.generateFlatItem(PooItems.POOPLET, ModelTemplates.FLAT_ITEM);
        gen.generateFlatItem(PooItems.RING, ModelTemplates.FLAT_ITEM);
        gen.generateFlatItem(PooItems.TOTEM_OF_HEALTH, ModelTemplates.FLAT_ITEM);
        gen.generateFlatItem(PooItems.FILL_ARMOR_TRIM_TEMPLATE, ModelTemplates.FLAT_ITEM);
        gen.generateFlatItem(PooItems.DISC_TRIFECTA_CAP, ModelTemplates.FLAT_ITEM);
        gen.generateFlatItem(PooItems.DISC_BUTTERFLIES_INSTRUMENTAL, ModelTemplates.FLAT_ITEM);
        gen.generateFlatItem(PooItems.DISC_BUDDY_HOLLY, ModelTemplates.FLAT_ITEM);
        gen.generateFlatItem(PooItems.DISC_STEREO_MADNESS, ModelTemplates.FLAT_ITEM);
        gen.generateFlatItem(PooItems.DISC_NOT_LIKE_US, ModelTemplates.FLAT_ITEM);
        gen.generateFlatItem(PooItems.DISC_RESISTANCE_INSTR, ModelTemplates.FLAT_ITEM);
        gen.generateFlatItem(PooItems.TOTEM_OF_REACH, ModelTemplates.FLAT_ITEM);
        gen.generateFlatItem(PooItems.BLANK_MUSIC_DISC, ModelTemplates.FLAT_ITEM);
        gen.generateFlatItem(PooItems.ENCHANTED_TOTEM_OF_REACH, PooItems.TOTEM_OF_REACH, ModelTemplates.FLAT_ITEM);
        gen.generateFlatItem(PooItems.ENCHANTED_TOTEM_OF_HEALTH, PooItems.TOTEM_OF_HEALTH, ModelTemplates.FLAT_ITEM);
        gen.generateFlatItem(PooItems.DISC_BLISS_INSTRUMENTAL, ModelTemplates.FLAT_ITEM);
        gen.generateFlatItem(PooItems.DISC_ENDLESSLY_INSTRUMENTAL, ModelTemplates.FLAT_ITEM);
        gen.generateFlatItem(PooItems.DISC_ENDLESSLY, ModelTemplates.FLAT_ITEM);
        gen.generateFlatItem(PooItems.DISC_ENDLESSLY_STEREO, ModelTemplates.FLAT_ITEM);
        gen.generateFlatItem(PooItems.ONE_DOLLAR_BILL, ModelTemplates.FLAT_ITEM);
        gen.generateFlatItem(PooItems.TWO_DOLLAR_BILL, ModelTemplates.FLAT_ITEM);
        gen.generateFlatItem(PooItems.FIVE_DOLLAR_BILL, ModelTemplates.FLAT_ITEM);
        gen.generateFlatItem(PooItems.TEN_DOLLAR_BILL, ModelTemplates.FLAT_ITEM);
        gen.generateFlatItem(PooItems.TWENTY_FIVE_DOLLAR_BILL, ModelTemplates.FLAT_ITEM);
        gen.generateFlatItem(PooItems.FIFTY_DOLLAR_BILL, ModelTemplates.FLAT_ITEM);
        gen.generateFlatItem(PooItems.HUNDRED_DOLLAR_BILL, ModelTemplates.FLAT_ITEM);
        gen.generateFlatItem(PooItems.DISC_STORY_OF_UNDERTALE, ModelTemplates.FLAT_ITEM);
        gen.generateFlatItem(PooItems.RAW_RED_POO, ModelTemplates.FLAT_ITEM);
        gen.generateFlatItem(PooItems.RED_POO_INGOT, ModelTemplates.FLAT_ITEM);
        gen.generateFlatItem(PooItems.RED_POO_UPGRADE_TEMPLATE, ModelTemplates.FLAT_ITEM);
        gen.generateFlatItem(PooItems.BANANA, ModelTemplates.FLAT_ITEM);
        gen.generateFlatItem(PooItems.GEAR, ModelTemplates.FLAT_ITEM);
        gen.generateFlatItem(PooItems.SCREW, ModelTemplates.FLAT_ITEM);
        gen.generateFlatItem(PooItems.GLASS_SHARD, ModelTemplates.FLAT_ITEM);
        gen.generateFlatItem(PooItems.MAGIC_DEVICE, ModelTemplates.FLAT_ITEM);
        gen.generateFlatItem(PooItems.NULL_SHARD, ModelTemplates.FLAT_ITEM);
        gen.generateFlatItem(PooItems.ITEM_FORCING_BACKPACK_UPGRADE, ModelTemplates.FLAT_ITEM);
        gen.generateFlatItem(PooItems.CHEQUE, ModelTemplates.FLAT_ITEM);
        gen.generateFlatItem(PooItems.DISC_SKIBIDI_PENGUINMOD_SONG, ModelTemplates.FLAT_ITEM);
        gen.generateFlatItem(PooItems.DISC_HURT_SM64_SOUNDFONT, ModelTemplates.FLAT_ITEM);
        gen.generateFlatItem(PooItems.POOP_STAR, ModelTemplates.FLAT_ITEM);
        gen.generateFlatItem(PooItems.POOP_STAR_CORE, ModelTemplates.FLAT_ITEM);
        gen.generateFlatItem(PooItems.POOP_STAR_UPGRADE_TEMPLATE, ModelTemplates.FLAT_ITEM);
    }

    private void generateTrimmedTools(@NonNull ItemModelGenerators gen) {
        this.generateTrimmableTool(Items.WOODEN_SWORD  , TRIM_PREFIX_SWORD  , Map.of());
        this.generateTrimmableTool(Items.WOODEN_PICKAXE, TRIM_PREFIX_PICKAXE, Map.of());
        this.generateTrimmableTool(Items.WOODEN_AXE    , TRIM_PREFIX_AXE    , Map.of());
        this.generateTrimmableTool(Items.WOODEN_SHOVEL , TRIM_PREFIX_SHOVEL , Map.of());
        this.generateTrimmableTool(Items.WOODEN_HOE    , TRIM_PREFIX_HOE    , Map.of());

        this.generateTrimmableTool(Items.STONE_SWORD  , TRIM_PREFIX_SWORD  , Map.of());
        this.generateTrimmableTool(Items.STONE_PICKAXE, TRIM_PREFIX_PICKAXE, Map.of());
        this.generateTrimmableTool(Items.STONE_AXE    , TRIM_PREFIX_AXE    , Map.of());
        this.generateTrimmableTool(Items.STONE_SHOVEL , TRIM_PREFIX_SHOVEL , Map.of());
        this.generateTrimmableTool(Items.STONE_HOE    , TRIM_PREFIX_HOE    , Map.of());

        this.generateTrimmableTool(Items.COPPER_SWORD  , TRIM_PREFIX_SWORD  , Map.of(TrimMaterials.Palette.COPPER, TrimMaterials.Palette.COPPER_DARKER));
        this.generateTrimmableTool(Items.COPPER_PICKAXE, TRIM_PREFIX_PICKAXE, Map.of(TrimMaterials.Palette.COPPER, TrimMaterials.Palette.COPPER_DARKER));
        this.generateTrimmableTool(Items.COPPER_AXE    , TRIM_PREFIX_AXE    , Map.of(TrimMaterials.Palette.COPPER, TrimMaterials.Palette.COPPER_DARKER));
        this.generateTrimmableTool(Items.COPPER_SHOVEL , TRIM_PREFIX_SHOVEL , Map.of(TrimMaterials.Palette.COPPER, TrimMaterials.Palette.COPPER_DARKER));
        this.generateTrimmableTool(Items.COPPER_HOE    , TRIM_PREFIX_HOE    , Map.of(TrimMaterials.Palette.COPPER, TrimMaterials.Palette.COPPER_DARKER));

        this.generateTrimmableTool(Items.IRON_SWORD  , TRIM_PREFIX_SWORD  , Map.of(TrimMaterials.Palette.IRON, TrimMaterials.Palette.IRON_DARKER));
        this.generateTrimmableTool(Items.IRON_PICKAXE, TRIM_PREFIX_PICKAXE, Map.of(TrimMaterials.Palette.IRON, TrimMaterials.Palette.IRON_DARKER));
        this.generateTrimmableTool(Items.IRON_AXE    , TRIM_PREFIX_AXE    , Map.of(TrimMaterials.Palette.IRON, TrimMaterials.Palette.IRON_DARKER));
        this.generateTrimmableTool(Items.IRON_SHOVEL , TRIM_PREFIX_SHOVEL , Map.of(TrimMaterials.Palette.IRON, TrimMaterials.Palette.IRON_DARKER));
        this.generateTrimmableTool(Items.IRON_HOE    , TRIM_PREFIX_HOE    , Map.of(TrimMaterials.Palette.IRON, TrimMaterials.Palette.IRON_DARKER));

        this.generateTrimmableTool(Items.GOLDEN_SWORD  , TRIM_PREFIX_SWORD  , Map.of(TrimMaterials.Palette.GOLD, TrimMaterials.Palette.GOLD_DARKER));
        this.generateTrimmableTool(Items.GOLDEN_PICKAXE, TRIM_PREFIX_PICKAXE, Map.of(TrimMaterials.Palette.GOLD, TrimMaterials.Palette.GOLD_DARKER));
        this.generateTrimmableTool(Items.GOLDEN_AXE    , TRIM_PREFIX_AXE    , Map.of(TrimMaterials.Palette.GOLD, TrimMaterials.Palette.GOLD_DARKER));
        this.generateTrimmableTool(Items.GOLDEN_SHOVEL , TRIM_PREFIX_SHOVEL , Map.of(TrimMaterials.Palette.GOLD, TrimMaterials.Palette.GOLD_DARKER));
        this.generateTrimmableTool(Items.GOLDEN_HOE    , TRIM_PREFIX_HOE    , Map.of(TrimMaterials.Palette.GOLD, TrimMaterials.Palette.GOLD_DARKER));

        this.generateTrimmableTool(Items.DIAMOND_SWORD  , TRIM_PREFIX_SWORD  , Map.of(TrimMaterials.Palette.DIAMOND, TrimMaterials.Palette.DIAMOND_DARKER));
        this.generateTrimmableTool(Items.DIAMOND_PICKAXE, TRIM_PREFIX_PICKAXE, Map.of(TrimMaterials.Palette.DIAMOND, TrimMaterials.Palette.DIAMOND_DARKER));
        this.generateTrimmableTool(Items.DIAMOND_AXE    , TRIM_PREFIX_AXE    , Map.of(TrimMaterials.Palette.DIAMOND, TrimMaterials.Palette.DIAMOND_DARKER));
        this.generateTrimmableTool(Items.DIAMOND_SHOVEL , TRIM_PREFIX_SHOVEL , Map.of(TrimMaterials.Palette.DIAMOND, TrimMaterials.Palette.DIAMOND_DARKER));
        this.generateTrimmableTool(Items.DIAMOND_HOE    , TRIM_PREFIX_HOE    , Map.of(TrimMaterials.Palette.DIAMOND, TrimMaterials.Palette.DIAMOND_DARKER));

        this.generateTrimmableTool(Items.NETHERITE_SWORD  , TRIM_PREFIX_SWORD  , Map.of(TrimMaterials.Palette.NETHERITE, TrimMaterials.Palette.NETHERITE_DARKER));
        this.generateTrimmableTool(Items.NETHERITE_PICKAXE, TRIM_PREFIX_PICKAXE, Map.of(TrimMaterials.Palette.NETHERITE, TrimMaterials.Palette.NETHERITE_DARKER));
        this.generateTrimmableTool(Items.NETHERITE_AXE    , TRIM_PREFIX_AXE    , Map.of(TrimMaterials.Palette.NETHERITE, TrimMaterials.Palette.NETHERITE_DARKER));
        this.generateTrimmableTool(Items.NETHERITE_SHOVEL , TRIM_PREFIX_SHOVEL , Map.of(TrimMaterials.Palette.NETHERITE, TrimMaterials.Palette.NETHERITE_DARKER));
        this.generateTrimmableTool(Items.NETHERITE_HOE    , TRIM_PREFIX_HOE    , Map.of(TrimMaterials.Palette.NETHERITE, TrimMaterials.Palette.NETHERITE_DARKER));

        this.generateTrimmableTool(PooItems.RED_POO_SWORD     , TRIM_PREFIX_SWORD  , Map.of());
        this.generateTrimmableTool(PooItems.RED_POO_PICKAXE   , TRIM_PREFIX_PICKAXE, Map.of());
        this.generateTrimmableTool(PooItems.RED_POO_AXE       , TRIM_PREFIX_AXE    , Map.of());
        this.generateTrimmableTool(PooItems.RED_POO_SHOVEL    , TRIM_PREFIX_SHOVEL , Map.of());
        this.generateTrimmableTool(PooItems.RED_POO_HOE       , TRIM_PREFIX_HOE    , Map.of());
        gen.generateTrimmableItem( PooItems.RED_POO_HELMET    , ItemModelGenerators.TRIM_PREFIX_HELMET    , false, Map.of());
        gen.generateTrimmableItem( PooItems.RED_POO_CHESTPLATE, ItemModelGenerators.TRIM_PREFIX_CHESTPLATE, false, Map.of());
        gen.generateTrimmableItem( PooItems.RED_POO_LEGGINGS  , ItemModelGenerators.TRIM_PREFIX_LEGGINGS  , false, Map.of());
        gen.generateTrimmableItem( PooItems.RED_POO_BOOTS     , ItemModelGenerators.TRIM_PREFIX_BOOTS     , false, Map.of());

        this.generateTrimmableTool(PooItems.POOP_STAR_SWORD     , TRIM_PREFIX_SWORD  , Map.of());
        this.generateTrimmableTool(PooItems.POOP_STAR_PICKAXE   , TRIM_PREFIX_PICKAXE, Map.of());
        this.generateTrimmableTool(PooItems.POOP_STAR_AXE       , TRIM_PREFIX_AXE    , Map.of());
        this.generateTrimmableTool(PooItems.POOP_STAR_SHOVEL    , TRIM_PREFIX_SHOVEL , Map.of());
        this.generateTrimmableTool(PooItems.POOP_STAR_HOE       , TRIM_PREFIX_HOE    , Map.of());
        gen.generateTrimmableItem( PooItems.POOP_STAR_HELMET    , ItemModelGenerators.TRIM_PREFIX_HELMET    , false, Map.of());
        gen.generateTrimmableItem( PooItems.POOP_STAR_CHESTPLATE, ItemModelGenerators.TRIM_PREFIX_CHESTPLATE, false, Map.of());
        gen.generateTrimmableItem( PooItems.POOP_STAR_LEGGINGS  , ItemModelGenerators.TRIM_PREFIX_LEGGINGS  , false, Map.of());
        gen.generateTrimmableItem( PooItems.POOP_STAR_BOOTS     , ItemModelGenerators.TRIM_PREFIX_BOOTS     , false, Map.of());
    }

    private void createCustomFence(Block fence, Block fenceOf) {
        TextureMapping textureMapping = TextureMapping.particle(fenceOf).put(TextureSlot.TEXTURE, TextureMapping.getBlockTexture(fenceOf));
        MultiVariant multiVariant = BlockModelGenerators.plainVariant(
                ModelTemplates.CUSTOM_FENCE_POST.create(fence, textureMapping, this.bmg.modelOutput)
        );
        MultiVariant multiVariant2 = BlockModelGenerators.plainVariant(
                ModelTemplates.CUSTOM_FENCE_SIDE_NORTH.create(fence, textureMapping, this.bmg.modelOutput)
        );
        MultiVariant multiVariant3 = BlockModelGenerators.plainVariant(
                ModelTemplates.CUSTOM_FENCE_SIDE_EAST.create(fence, textureMapping, this.bmg.modelOutput)
        );
        MultiVariant multiVariant4 = BlockModelGenerators.plainVariant(
                ModelTemplates.CUSTOM_FENCE_SIDE_SOUTH.create(fence, textureMapping, this.bmg.modelOutput)
        );
        MultiVariant multiVariant5 = BlockModelGenerators.plainVariant(
                ModelTemplates.CUSTOM_FENCE_SIDE_WEST.create(fence, textureMapping, this.bmg.modelOutput)
        );
        this.bmg.blockStateOutput
                .accept(BlockModelGenerators.createCustomFence(fence, multiVariant, multiVariant2, multiVariant3, multiVariant4, multiVariant5));
        Identifier identifier = ModelTemplates.CUSTOM_FENCE_INVENTORY.create(fence, textureMapping, this.bmg.modelOutput);
        this.bmg.registerSimpleItemModel(fence, identifier);
    }

    private void createWall(Block wall, Block wallOf) {
        TextureMapping mapping = TexturedModel.CUBE.get(wallOf).getMapping();
        MultiVariant multiVariant = BlockModelGenerators.plainVariant(ModelTemplates.WALL_POST.create(wallOf, mapping, this.bmg.modelOutput));
        MultiVariant multiVariant2 = BlockModelGenerators.plainVariant(
                ModelTemplates.WALL_LOW_SIDE.create(wallOf, mapping, this.bmg.modelOutput)
        );
        MultiVariant multiVariant3 = BlockModelGenerators.plainVariant(
                ModelTemplates.WALL_TALL_SIDE.create(wallOf, mapping, this.bmg.modelOutput)
        );
        this.bmg.blockStateOutput.accept(BlockModelGenerators.createWall(wall, multiVariant, multiVariant2, multiVariant3));
        Identifier identifier = ModelTemplates.WALL_INVENTORY.create(wall, mapping, this.bmg.modelOutput);
        this.bmg.registerSimpleItemModel(wall, identifier);
    }

    public final void generateTrimmableTool(Item item, Identifier slotTrimPrefix, Map<TrimMaterials.Palette, TrimMaterials.Palette> trimPaletteReplacements) {
        Identifier modelLocation = ModelLocationUtils.getModelLocation(item);
        Material itemTexture = TextureMapping.getItemTexture(item);
        List<SelectItemModel.SwitchCase<ResourceKey<TrimMaterial>>> cases = new ArrayList<>(ItemModelGenerators.TRIM_MATERIAL_MODELS.size());

        for (ItemModelGenerators.TrimMaterialData material : ItemModelGenerators.TRIM_MATERIAL_MODELS) {
            Identifier trimModelLocation = modelLocation.withSuffix("_" + material.palette().suffix() + "_trim");
            TrimMaterials.Palette palette = trimPaletteReplacements.getOrDefault(material.palette(), material.palette());
            Material trimOverlayTexture = new Material(slotTrimPrefix.withSuffix("_" + palette.suffix()));
            ItemModel.Unbaked trimModel;
            this.generatedLayeredHandheld(trimModelLocation, itemTexture, trimOverlayTexture);
            trimModel = ItemModelUtils.plainModel(trimModelLocation);

            cases.add(ItemModelUtils.when(material.materialKey(), trimModel));
        }

        ItemModel.Unbaked untrimmedModel;
        ModelTemplates.FLAT_HANDHELD_ITEM.create(modelLocation, TextureMapping.layer0(itemTexture), this.img.modelOutput);
        untrimmedModel = ItemModelUtils.plainModel(modelLocation);

        this.img.itemModelOutput.accept(item, ItemModelUtils.select(new TrimMaterialProperty(), untrimmedModel, cases));
    }

    public Identifier generatedLayeredHandheld(Identifier target, Material layer0, Material layer1) {
        return TWO_LAYERED_HANDHELD.create(target, TextureMapping.layered(layer0, layer1), this.img.modelOutput);
    }
}
