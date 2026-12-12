package embinmc.mod.poosmp.trading;

import embinmc.mod.poosmp.PooSMPMod;
import embinmc.mod.poosmp.item.PooEnchantments;
import embinmc.mod.poosmp.item.PooItems;
import embinmc.mod.poosmp.misc.QuickBootstrapLoader;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.OminousBottleAmplifier;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.trading.TradeCost;
import net.minecraft.world.item.trading.VillagerTrade;
import net.minecraft.world.item.trading.VillagerTrades;
import net.minecraft.world.level.storage.loot.functions.LootItemFunction;

import java.util.List;

public interface PooTrades {
    ResourceKey<VillagerTrade> BANKER_GENERAL_ENCHANTED_BOOK_LOW = create("banker/general/enchanted_book_low");
    ResourceKey<VillagerTrade> BANKER_GENERAL_ENCHANTED_BOOK_MID = create("banker/general/enchanted_book_mid");
    ResourceKey<VillagerTrade> BANKER_GENERAL_ENCHANTED_BOOK_HIGH = create("banker/general/enchanted_book_high");
    ResourceKey<VillagerTrade> FARMER_5_SHULKER_SHELL = create("farmer/5/shulker_shell");
    ResourceKey<VillagerTrade> FARMER_5_BANANA = create("farmer/5/banana");
    ResourceKey<VillagerTrade> BANKER_1_ENDER_PEARL = create("banker/1/ender_pearl");
    ResourceKey<VillagerTrade> BANKER_1_WARP_STICK = create("banker/1/warp_stick");
    ResourceKey<VillagerTrade> BANKER_1_OMINOUS_BOTTLE = create("banker/1/ominous_bottle");
    ResourceKey<VillagerTrade> BANKER_2_EXPERIENCE_BOTTLE = create("banker/2/experience_bottle");
    ResourceKey<VillagerTrade> BANKER_2_PHANTOM_MEMBRANE = create("banker/2/phantom_membrane");
    ResourceKey<VillagerTrade> BANKER_2_DRAGON_ANNOYANCE = create("banker/2/dragon_annoyance");
    ResourceKey<VillagerTrade> BANKER_2_OMINOUS_BOTTLE = create("banker/2/ominous_bottle");
    ResourceKey<VillagerTrade> BANKER_3_BLUE_ICE = create("banker/3/blue_ice");
    ResourceKey<VillagerTrade> BANKER_3_ECHO_SHARD = create("banker/3/echo_shard");
    ResourceKey<VillagerTrade> BANKER_3_FLOW_ARMOR_TRIM = create("banker/3/flow_armour_trim");
    ResourceKey<VillagerTrade> BANKER_5_SILENCE_ARMOR_TRIM = create("banker/5/silence_armor_trim");
    ResourceKey<VillagerTrade> BANKER_4_EYE_ARMOR_TRIM = create("banker/4/eye_armor_trim");
    ResourceKey<VillagerTrade> BANKER_3_DIMWORLD_STICK = create("banker/3/dimworld_stick");
    ResourceKey<VillagerTrade> BANKER_4_HURT_DISC = create("banker/4/hurt_disc");
    ResourceKey<VillagerTrade> BANKER_5_ELYTRA = create("banker/5/elytra");
    ResourceKey<VillagerTrade> BANKER_5_RAW_RED_POO = create("banker/5/raw_red_poo");
    ResourceKey<VillagerTrade> BANKER_5_RED_POO_UPGRADE_TEMPLATE = create("banker/5/red_poo_upgrade_template");
    ResourceKey<VillagerTrade> BANKER_5_POOP_STAR_UPGRADE_TEMPLATE = create("banker/5/poop_star_upgrade_template");
    ResourceKey<VillagerTrade> BANKER_4_MELEE_PROTECTION = create("banker/4/melee_protection");
    ResourceKey<VillagerTrade> BANKER_4_HEART_OF_THE_SEA = create("banker/4/heart_of_the_sea");
    ResourceKey<VillagerTrade> BANKER_4_NAUTILUS_SHELL = create("banker/4/nautilus_shell");
    ResourceKey<VillagerTrade> BOOK_MASTER_PROTECTION = create("book_master/protection");
    ResourceKey<VillagerTrade> BOOK_MASTER_FIRE_PROTECTION = create("book_master/fire_protection");
    ResourceKey<VillagerTrade> BOOK_MASTER_BLAST_PROTECTION = create("book_master/blast_protection");
    ResourceKey<VillagerTrade> BOOK_MASTER_PROJECTILE_PROTECTION = create("book_master/projectile_protection");
    ResourceKey<VillagerTrade> BOOK_MASTER_EFFICIENCY = create("book_master/efficiency");
    ResourceKey<VillagerTrade> BOOK_MASTER_EFFICIENCY_4 = create("book_master/efficiency_4");
    ResourceKey<VillagerTrade> BOOK_MASTER_UNBREAKING = create("book_master/unbreaking");
    ResourceKey<VillagerTrade> BOOK_MASTER_MENDING = create("book_master/mending");
    ResourceKey<VillagerTrade> BOOK_MASTER_SILK_TOUCH = create("book_master/silk_touch");
    ResourceKey<VillagerTrade> BOOK_MASTER_FORTUNE = create("book_master/fortune");
    ResourceKey<VillagerTrade> BOOK_MASTER_SHARPNESS = create("book_master/sharpness");
    ResourceKey<VillagerTrade> BOOK_MASTER_SMITE = create("book_master/smite");
    ResourceKey<VillagerTrade> BOOK_MASTER_LOOTING = create("book_master/looting");
    ResourceKey<VillagerTrade> BOOK_MASTER_SWEEPING_EDGE = create("book_master/sweeping_edge");
    ResourceKey<VillagerTrade> BOOK_MASTER_KNOCKBACK = create("book_master/knockback");
    ResourceKey<VillagerTrade> BOOK_MASTER_FIRE_ASPECT = create("book_master/fire_aspect");
    ResourceKey<VillagerTrade> BOOK_MASTER_WIND_BURST = create("book_master/wind_burst");
    ResourceKey<VillagerTrade> BOOK_MASTER_RESPIRATION = create("book_master/respiration");
    ResourceKey<VillagerTrade> BOOK_MASTER_AQUA_AFFINITY = create("book_master/aqua_affinity");
    ResourceKey<VillagerTrade> BOOK_MASTER_THORNS = create("book_master/thorns");
    ResourceKey<VillagerTrade> BOOK_MASTER_SWIFT_SNEAK = create("book_master/swift_sneak");
    ResourceKey<VillagerTrade> BOOK_MASTER_FEATHER_FALLING = create("book_master/feather_falling");
    ResourceKey<VillagerTrade> BOOK_MASTER_DEPTH_STRIDER = create("book_master/depth_strider");
    ResourceKey<VillagerTrade> BOOK_MASTER_SOUL_SPEED = create("book_master/soul_speed");
    ResourceKey<VillagerTrade> BOOK_MASTER_FROST_WALKER = create("book_master/frost_walker");

    private static ResourceKey<VillagerTrade> create(final String path) {
        return ResourceKey.create(Registries.VILLAGER_TRADE, PooSMPMod.id(path));
    }

    static void bootstrap(final BootstrapContext<VillagerTrade> context) {
        new QuickBootstrapLoader<VillagerTrade>(context) {
            final HolderGetter<Enchantment> enchantments = this.context.lookup(Registries.ENCHANTMENT);
            final HolderGetter<Item> items = this.context.lookup(Registries.ITEM);

            @Override
            public void bootstrap() {
                this.createBasicTrade(
                    BANKER_GENERAL_ENCHANTED_BOOK_LOW,
                    Items.ENCHANTED_BOOK, 1,
                    PooItems.TWENTY_FIVE_DOLLAR_BILL, 2,
                    this.enchantedBookModifier(PooEnchantments.Tags.BANKER_LOW)
                );
                this.createBasicTrade(
                    BANKER_GENERAL_ENCHANTED_BOOK_MID,
                    Items.ENCHANTED_BOOK, 1,
                    PooItems.HUNDRED_DOLLAR_BILL, 1,
                    this.enchantedBookModifier(PooEnchantments.Tags.BANKER_MID)
                );
                this.createBasicTrade(
                    BANKER_GENERAL_ENCHANTED_BOOK_HIGH,
                    Items.ENCHANTED_BOOK, 1,
                    PooItems.HUNDRED_DOLLAR_BILL, 4,
                    this.enchantedBookModifier(PooEnchantments.Tags.BANKER_HIGH)
                );

                this.createBasicTrade(FARMER_5_SHULKER_SHELL, Items.SHULKER_SHELL, 2, PooItems.HUNDRED_DOLLAR_BILL, 1);
                this.createBasicTrade(FARMER_5_BANANA, PooItems.BANANA, 4, Items.EMERALD, 2);

                this.createBasicTrade(BANKER_1_ENDER_PEARL, Items.ENDER_PEARL, 1, PooItems.ONE_DOLLAR_BILL, 8);
                this.createBasicTrade(BANKER_1_WARP_STICK, PooItems.WARP_STICK, 1, PooItems.FIVE_DOLLAR_BILL, 3);
                this.createBasicTrade(BANKER_1_OMINOUS_BOTTLE, new ItemStackTemplate(
                    Items.OMINOUS_BOTTLE, DataComponentPatch.builder().set(DataComponents.OMINOUS_BOTTLE_AMPLIFIER, new OminousBottleAmplifier(2)).build()
                ), PooItems.ONE_DOLLAR_BILL, 4);

                this.createBasicTrade(BANKER_2_EXPERIENCE_BOTTLE, Items.EXPERIENCE_BOTTLE, 1, PooItems.ONE_DOLLAR_BILL, 3);
                this.createBasicTrade(BANKER_2_PHANTOM_MEMBRANE, Items.PHANTOM_MEMBRANE, 1, PooItems.ONE_DOLLAR_BILL, 4);
                this.createBasicTrade(BANKER_2_DRAGON_ANNOYANCE, PooItems.DRAGON_ANNOYANCE, 8, PooItems.FIVE_DOLLAR_BILL, 3);
                this.createBasicTrade(BANKER_2_OMINOUS_BOTTLE, new ItemStackTemplate(
                    Items.OMINOUS_BOTTLE, DataComponentPatch.builder().set(DataComponents.OMINOUS_BOTTLE_AMPLIFIER, new OminousBottleAmplifier(4)).build()
                ), PooItems.ONE_DOLLAR_BILL, 8);

                this.createBasicTrade(BANKER_3_BLUE_ICE, Items.BLUE_ICE, 1, PooItems.ONE_DOLLAR_BILL, 18);
                this.createBasicTrade(BANKER_3_ECHO_SHARD, Items.ECHO_SHARD, 1, PooItems.ONE_DOLLAR_BILL, 50);
                this.createBasicTrade(BANKER_3_FLOW_ARMOR_TRIM, Items.FLOW_ARMOR_TRIM_SMITHING_TEMPLATE, 1, PooItems.TEN_DOLLAR_BILL, 6);
                this.createBasicTrade(BANKER_3_DIMWORLD_STICK, PooItems.DIMWORLD_STICK, 1, PooItems.FIVE_DOLLAR_BILL, 4);

                this.createBasicTrade(BANKER_4_EYE_ARMOR_TRIM, Items.EYE_ARMOR_TRIM_SMITHING_TEMPLATE, 1, PooItems.HUNDRED_DOLLAR_BILL, 2);
                this.createBasicTrade(BANKER_4_HURT_DISC, PooItems.DISC_HURT_SM64_SOUNDFONT, 1, PooItems.HUNDRED_DOLLAR_BILL, 5);
                this.quickEnchantedBook(BANKER_4_MELEE_PROTECTION, PooEnchantments.MELEE_PROTECTION, 4, PooItems.HUNDRED_DOLLAR_BILL, 3);
                this.createBasicTrade(BANKER_4_HEART_OF_THE_SEA, Items.HEART_OF_THE_SEA, 1, PooItems.HUNDRED_DOLLAR_BILL, 2);
                this.createBasicTrade(BANKER_4_NAUTILUS_SHELL, Items.NAUTILUS_SHELL, 2, PooItems.FIFTY_DOLLAR_BILL, 1);

                this.createBasicTrade(BANKER_5_ELYTRA, Items.ELYTRA, 1, PooItems.HUNDRED_DOLLAR_BILL, 48);
                this.createBasicTrade(BANKER_5_RAW_RED_POO, PooItems.RAW_RED_POO, 1, PooItems.HUNDRED_DOLLAR_BILL, 40);
                this.createBasicTrade(BANKER_5_RED_POO_UPGRADE_TEMPLATE, PooItems.RED_POO_UPGRADE_TEMPLATE, 1, PooItems.HUNDRED_DOLLAR_BILL, 12);
                this.createBasicTrade(BANKER_5_POOP_STAR_UPGRADE_TEMPLATE, PooItems.POOP_STAR_UPGRADE_TEMPLATE, 1, PooItems.HUNDRED_DOLLAR_BILL, 18);
                this.createBasicTrade(BANKER_5_SILENCE_ARMOR_TRIM, Items.SILENCE_ARMOR_TRIM_SMITHING_TEMPLATE, 1, PooItems.HUNDRED_DOLLAR_BILL, 3);

                this.quickEnchantedBook(BOOK_MASTER_PROTECTION, Enchantments.PROTECTION, 4, PooItems.HUNDRED_DOLLAR_BILL, 2);
                this.quickEnchantedBook(BOOK_MASTER_FIRE_PROTECTION, Enchantments.FIRE_PROTECTION, 4, PooItems.HUNDRED_DOLLAR_BILL, 2);
                this.quickEnchantedBook(BOOK_MASTER_BLAST_PROTECTION, Enchantments.BLAST_PROTECTION, 4, PooItems.HUNDRED_DOLLAR_BILL, 2);
                this.quickEnchantedBook(BOOK_MASTER_PROJECTILE_PROTECTION, Enchantments.PROJECTILE_PROTECTION, 4, PooItems.HUNDRED_DOLLAR_BILL, 1);
                this.quickEnchantedBook(BOOK_MASTER_EFFICIENCY, Enchantments.EFFICIENCY, 5, PooItems.HUNDRED_DOLLAR_BILL, 2);

                this.quickEnchantedBook(BOOK_MASTER_EFFICIENCY_4, Enchantments.EFFICIENCY, 4, PooItems.HUNDRED_DOLLAR_BILL, 1);
                this.quickEnchantedBook(BOOK_MASTER_UNBREAKING, Enchantments.UNBREAKING, 3, PooItems.HUNDRED_DOLLAR_BILL, 2);
                this.quickEnchantedBook(BOOK_MASTER_MENDING, Enchantments.MENDING, 1, PooItems.HUNDRED_DOLLAR_BILL, 2);
                this.quickEnchantedBook(BOOK_MASTER_SILK_TOUCH, Enchantments.SILK_TOUCH, 1, PooItems.HUNDRED_DOLLAR_BILL, 1);
                this.quickEnchantedBook(BOOK_MASTER_FORTUNE, Enchantments.FORTUNE, 3, PooItems.HUNDRED_DOLLAR_BILL, 1);

                this.quickEnchantedBook(BOOK_MASTER_SHARPNESS, Enchantments.SHARPNESS, 5, PooItems.HUNDRED_DOLLAR_BILL, 2);
                this.quickEnchantedBook(BOOK_MASTER_SMITE, Enchantments.SMITE, 5, PooItems.HUNDRED_DOLLAR_BILL, 1);
                this.quickEnchantedBook(BOOK_MASTER_LOOTING, Enchantments.LOOTING, 3, PooItems.HUNDRED_DOLLAR_BILL, 2);
                this.quickEnchantedBook(BOOK_MASTER_SWEEPING_EDGE, Enchantments.SWEEPING_EDGE, 3, PooItems.HUNDRED_DOLLAR_BILL, 1);
                this.quickEnchantedBook(BOOK_MASTER_KNOCKBACK, Enchantments.KNOCKBACK, 2, PooItems.HUNDRED_DOLLAR_BILL, 1);

                this.quickEnchantedBook(BOOK_MASTER_FIRE_ASPECT, Enchantments.FIRE_ASPECT, 2, PooItems.HUNDRED_DOLLAR_BILL, 2);
                this.quickEnchantedBook(BOOK_MASTER_WIND_BURST, Enchantments.WIND_BURST, 3, PooItems.HUNDRED_DOLLAR_BILL, 2);
                this.quickEnchantedBook(BOOK_MASTER_RESPIRATION, Enchantments.RESPIRATION, 3, PooItems.HUNDRED_DOLLAR_BILL, 2);
                this.quickEnchantedBook(BOOK_MASTER_AQUA_AFFINITY, Enchantments.AQUA_AFFINITY, 1, PooItems.HUNDRED_DOLLAR_BILL, 1);
                this.quickEnchantedBook(BOOK_MASTER_THORNS, Enchantments.THORNS, 3, PooItems.HUNDRED_DOLLAR_BILL, 2);

                this.quickEnchantedBook(BOOK_MASTER_SWIFT_SNEAK, Enchantments.SWIFT_SNEAK, 3, PooItems.HUNDRED_DOLLAR_BILL, 2);
                this.quickEnchantedBook(BOOK_MASTER_FEATHER_FALLING, Enchantments.FEATHER_FALLING, 4, PooItems.HUNDRED_DOLLAR_BILL, 2);
                this.quickEnchantedBook(BOOK_MASTER_DEPTH_STRIDER, Enchantments.DEPTH_STRIDER, 3, PooItems.HUNDRED_DOLLAR_BILL, 2);
                this.quickEnchantedBook(BOOK_MASTER_SOUL_SPEED, Enchantments.SOUL_SPEED, 3, PooItems.HUNDRED_DOLLAR_BILL, 2);
                this.quickEnchantedBook(BOOK_MASTER_FROST_WALKER, Enchantments.FROST_WALKER, 2, PooItems.HUNDRED_DOLLAR_BILL, 2);
            }

            void createBasicTrade(ResourceKey<VillagerTrade> key, ItemStackTemplate gives, Item wants, int wantsAmount, List<Holder<LootItemFunction>> modifiers) {
                this.context.register(key, VillagerTrade.builder(
                    new TradeCost(wants, wantsAmount),
                    gives,
                    999_999, 25, 0.05f
                ).addModifiers(modifiers).build());
            }

            void createBasicTrade(ResourceKey<VillagerTrade> key, Item gives, int giveAmount, Item wants, int wantsAmount, List<Holder<LootItemFunction>> modifiers) {
                this.createBasicTrade(key, new ItemStackTemplate(gives, giveAmount), wants, wantsAmount, modifiers);
            }

            void createBasicTrade(ResourceKey<VillagerTrade> key, Item gives, int giveAmount, Item wants, int wantsAmount) {
                this.createBasicTrade(key, gives, giveAmount, wants, wantsAmount, List.of());
            }

            void createBasicTrade(ResourceKey<VillagerTrade> key, ItemStackTemplate gives, Item wants, int wantsAmount) {
                this.createBasicTrade(key, gives, wants, wantsAmount, List.of());
            }

            List<Holder<LootItemFunction>> enchantedBookModifier(TagKey<Enchantment> enchantments) {
                return VillagerTrades.enchantedBook(this.items, this.enchantments.getOrThrow(enchantments));
            }

            List<Holder<LootItemFunction>> enchantedBookModifier(ResourceKey<Enchantment> enchantment, int level) {
                return VillagerTrades.enchantedBook(this.items, this.enchantments.getOrThrow(enchantment), level);
            }

            void quickEnchantedBook(ResourceKey<VillagerTrade> key, ResourceKey<Enchantment> enchantment, int level, Item cost, int costAmount) {
                this.createBasicTrade(
                    key, Items.ENCHANTED_BOOK, 1,
                    cost, costAmount,
                    this.enchantedBookModifier(enchantment, level)
                );
            }
        }.bootstrap();
    }
}
