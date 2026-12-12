package embinmc.mod.poosmp.datagen;

import embinmc.mod.poosmp.PooSMPMod;
import embinmc.mod.poosmp.datagen.tag.*;
import embinmc.mod.poosmp.datagen.worldgen.PooCarvers;
import embinmc.mod.poosmp.datagen.worldgen.PooDensityFunctions;
import embinmc.mod.poosmp.datagen.worldgen.PooNoiseGenSettings;
import embinmc.mod.poosmp.datagen.worldgen.PooSurfaceRules;
import embinmc.mod.poosmp.economy.ShopCategories;
import embinmc.mod.poosmp.misc.PooBiomes;
import embinmc.mod.poosmp.misc.PooPaintings;
import embinmc.mod.poosmp.misc.PooRegistries;
import embinmc.mod.poosmp.misc.PooTrackers;
import embinmc.mod.poosmp.trading.PooTradeSets;
import embinmc.mod.poosmp.trading.PooTrades;
import embinmc.mod.poosmp.upgrade.Upgrades;
import embinmc.mod.strangeitems.StrangeRegistryKeys;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.equipment.trim.TrimPatterns;

public class PooSMPModDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();
		pack.addProvider(PooSMPPaintingProvider::new);
		pack.addProvider(PooSMPBlockTagProvider::new);
		pack.addProvider(PooSMPDamageTypeTagProvider::new);
		pack.addProvider(PooSMPEnchantmentTagProvider::new);
		pack.addProvider(PooSMPEntityTypeTagProvider::new);
		pack.addProvider(PooSMPItemTagProvider::new);
		pack.addProvider(PooSMPPaintingTagProvider::new);
		pack.addProvider(PooSMPPoiTagProvider::new);
		pack.addProvider(PooSMPBiomeTagProvider::new);
		pack.addProvider(PooSMPTradeTagProvider::new);

		pack.addProvider(PooSMPRegistriesProvider::new);

		pack.addProvider(PooSMPBlockLootTableProvider::new);
		pack.addProvider(PooSMPRecipeProvider::new);
		pack.addProvider(PooSMPModelProvider::new);
	}

	@Override
	public void buildRegistry(RegistrySetBuilder registryBuilder) {
		registryBuilder.add(Registries.PAINTING_VARIANT, PooPaintings::bootstrap);
		registryBuilder.add(Registries.BIOME, PooBiomes::bootstrap);
		registryBuilder.add(Registries.ENCHANTMENT, PooSMPRegistriesProvider::enchantmentBootstrap);
		registryBuilder.add(Registries.DAMAGE_TYPE, PooSMPRegistriesProvider::damageTypeBootstrap);
		registryBuilder.add(Registries.TRIM_PATTERN, bootstrapContext -> {
			TrimPatterns.register(bootstrapContext, ResourceKey.create(Registries.TRIM_PATTERN, PooSMPMod.id("fill")));
		});
		registryBuilder.add(PooRegistries.Keys.SHOP_CATEGORY, ShopCategories::bootstrap);
		registryBuilder.add(PooRegistries.Keys.MARRIAGE, PooSMPRegistriesProvider::marriageBootstrap);
		registryBuilder.add(PooRegistries.Keys.UPGRADE, Upgrades::bootstrap);
		registryBuilder.add(Registries.MATERIAL_RULE, PooSurfaceRules::bootstrap);
		registryBuilder.add(Registries.CARVER, PooCarvers::bootstrap);
		registryBuilder.add(Registries.DENSITY_FUNCTION, PooDensityFunctions::bootstrap);
		registryBuilder.add(Registries.NOISE_SETTINGS, PooNoiseGenSettings::bootstrap);
		registryBuilder.add(StrangeRegistryKeys.TRACKER_NEW, PooTrackers::bootstrap);
		registryBuilder.add(Registries.VILLAGER_TRADE, PooTrades::bootstrap);
		registryBuilder.add(Registries.TRADE_SET, PooTradeSets::bootstrap);
	}
}
