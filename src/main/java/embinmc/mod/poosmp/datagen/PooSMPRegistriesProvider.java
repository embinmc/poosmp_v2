package embinmc.mod.poosmp.datagen;

import embinmc.mod.poosmp.item.PooEnchantments;
import embinmc.mod.poosmp.misc.Marriage;
import embinmc.mod.poosmp.misc.PooDamageTypes;
import embinmc.mod.poosmp.misc.PooRegistries;
import embinmc.mod.strangeitems.StrangeRegistryKeys;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider;
import net.minecraft.advancements.predicates.DamageSourcePredicate;
import net.minecraft.advancements.predicates.TagPredicate;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.tags.EnchantmentTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.damagesource.DamageScaling;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentEffectComponents;
import net.minecraft.world.item.enchantment.LevelBasedValue;
import net.minecraft.world.item.enchantment.effects.AddValue;
import net.minecraft.world.level.storage.loot.predicates.DamageSourceCondition;
import org.jspecify.annotations.NonNull;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class PooSMPRegistriesProvider extends FabricDynamicRegistryProvider {
    protected PooSMPRegistriesProvider(FabricPackOutput dataOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(dataOutput, registriesFuture);
    }

    @Override
    protected void configure(HolderLookup.@NonNull Provider registries, @NonNull Entries entries) {
        entries.addAll(registries.lookupOrThrow(Registries.DAMAGE_TYPE));
        entries.addAll(registries.lookupOrThrow(Registries.ENCHANTMENT));
        entries.addAll(registries.lookupOrThrow(PooRegistries.Keys.SHOP_CATEGORY));
        entries.addAll(registries.lookupOrThrow(PooRegistries.Keys.MARRIAGE));
        entries.addAll(registries.lookupOrThrow(PooRegistries.Keys.UPGRADE));
        entries.addAll(registries.lookupOrThrow(Registries.MATERIAL_RULE));
        entries.addAll(registries.lookupOrThrow(Registries.CARVER));
        entries.addAll(registries.lookupOrThrow(Registries.DENSITY_FUNCTION));
        entries.addAll(registries.lookupOrThrow(Registries.MATERIAL_CONDITION));
        entries.addAll(registries.lookupOrThrow(Registries.NOISE_SETTINGS));
        entries.addAll(registries.lookupOrThrow(Registries.BIOME));
        entries.addAll(registries.lookupOrThrow(StrangeRegistryKeys.TRACKER_NEW));
        entries.addAll(registries.lookupOrThrow(Registries.VILLAGER_TRADE));
        entries.addAll(registries.lookupOrThrow(Registries.TRADE_SET));
    }

    public static void enchantmentBootstrap(BootstrapContext<Enchantment> context) {
        HolderGetter<Enchantment> enchantments = context.lookup(Registries.ENCHANTMENT);
        HolderGetter<Item> items = context.lookup(Registries.ITEM);
        HolderGetter<DamageType> damageTypes = context.lookup(Registries.DAMAGE_TYPE);
        registerCustomNameEnchantment(context, PooEnchantments.MELEE_PROTECTION,
                Component.literal("Melee Protection").withColor(0xFF6600),
                Enchantment.enchantment(
                                Enchantment.definition(
                                        items.getOrThrow(ItemTags.ARMOR_ENCHANTABLE),
                                        2, // weight
                                        4, // max level
                                        Enchantment.dynamicCost(5, 8), // min cost
                                        Enchantment.dynamicCost(13, 8), // max cost
                                        4, // anvil cost
                                        EquipmentSlotGroup.ARMOR
                                )
                        )
                        .exclusiveWith(enchantments.getOrThrow(EnchantmentTags.ARMOR_EXCLUSIVE))
                        .withEffect(
                                EnchantmentEffectComponents.DAMAGE_PROTECTION,
                                new AddValue(LevelBasedValue.perLevel(2.0F)),
                                DamageSourceCondition.hasDamageSource(
                                        DamageSourcePredicate.Builder.damageType()
                                                .tag(TagPredicate.is(damageTypes.getOrThrow(PooDamageTypes.Tags.IS_MELEE)))
                                                .tag(TagPredicate.isNot(damageTypes.getOrThrow(DamageTypeTags.BYPASSES_INVULNERABILITY)))
                                )
                        )
        );
    }

    public static void registerCustomNameEnchantment(
            @NonNull BootstrapContext<Enchantment> entries, ResourceKey<Enchantment> key,
            Component name, Enchantment.Builder builder
    ) {
        entries.register(key, new Enchantment(name, builder.definition, builder.exclusiveSet, builder.effectMapBuilder.build()));
    }

    public static void damageTypeBootstrap(BootstrapContext<DamageType> context) {
        context.register(PooDamageTypes.SUICIDE_COMMAND, new DamageType("poosmp.suicide", DamageScaling.WHEN_CAUSED_BY_LIVING_NON_PLAYER, 0f));
    }

    public static void marriageBootstrap(BootstrapContext<Marriage> context) {
        context.register(Marriage.EMBIN_AND_DDE, new Marriage(List.of("Embin", "ddededodediamant")));
        context.register(Marriage.CUBEY, new Marriage(List.of("_thecubic_", "JeremyGamer13", "meeoooowwwwwww")));
    }

    @Override
    public @NonNull String getName() {
        return "PooSMP Registry Entry Provider";
    }
}
