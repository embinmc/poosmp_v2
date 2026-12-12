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
                this.createBasicTrade(
                    BANKER_4_MELEE_PROTECTION,
                    Items.ENCHANTED_BOOK, 1,
                    PooItems.HUNDRED_DOLLAR_BILL, 2,
                    this.enchantedBookModifier(PooEnchantments.MELEE_PROTECTION, 4)
                );
                this.createBasicTrade(BANKER_4_HEART_OF_THE_SEA, Items.HEART_OF_THE_SEA, 1, PooItems.HUNDRED_DOLLAR_BILL, 2);
                this.createBasicTrade(BANKER_4_NAUTILUS_SHELL, Items.NAUTILUS_SHELL, 2, PooItems.FIFTY_DOLLAR_BILL, 1);

                this.createBasicTrade(BANKER_5_ELYTRA, Items.ELYTRA, 1, PooItems.HUNDRED_DOLLAR_BILL, 48);
                this.createBasicTrade(BANKER_5_RAW_RED_POO, PooItems.RAW_RED_POO, 1, PooItems.HUNDRED_DOLLAR_BILL, 40);
                this.createBasicTrade(BANKER_5_RED_POO_UPGRADE_TEMPLATE, PooItems.RED_POO_UPGRADE_TEMPLATE, 1, PooItems.HUNDRED_DOLLAR_BILL, 12);
                this.createBasicTrade(BANKER_5_POOP_STAR_UPGRADE_TEMPLATE, PooItems.POOP_STAR_UPGRADE_TEMPLATE, 1, PooItems.HUNDRED_DOLLAR_BILL, 18);
                this.createBasicTrade(BANKER_5_SILENCE_ARMOR_TRIM, Items.SILENCE_ARMOR_TRIM_SMITHING_TEMPLATE, 1, PooItems.HUNDRED_DOLLAR_BILL, 3);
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
        }.bootstrap();
    }
}
