package embinmc.mod.poosmp.datagen.tag;

import embinmc.mod.poosmp.trading.PooTradeTags;
import embinmc.mod.poosmp.trading.PooTrades;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.trading.VillagerTrade;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;

public class PooSMPTradeTagProvider extends FabricTagsProvider<VillagerTrade> {
    public PooSMPTradeTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, Registries.VILLAGER_TRADE, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.@NonNull Provider registries) {
        this.builder(PooTradeTags.BANKER_LEVEL_1)
            .add(PooTrades.BANKER_1_ENDER_PEARL)
            .add(PooTrades.BANKER_1_WARP_STICK)
            .add(PooTrades.BANKER_1_OMINOUS_BOTTLE)
        ;
        this.builder(PooTradeTags.BANKER_LEVEL_2)
            .add(PooTrades.BANKER_2_EXPERIENCE_BOTTLE)
            .add(PooTrades.BANKER_2_PHANTOM_MEMBRANE)
            .add(PooTrades.BANKER_2_DRAGON_ANNOYANCE)
            .add(PooTrades.BANKER_2_OMINOUS_BOTTLE)
        ;
        this.builder(PooTradeTags.BANKER_LEVEL_3)
            .add(PooTrades.BANKER_3_BLUE_ICE)
            .add(PooTrades.BANKER_3_ECHO_SHARD)
            .add(PooTrades.BANKER_3_FLOW_ARMOR_TRIM)
            .add(PooTrades.BANKER_3_DIMWORLD_STICK)
        ;
        this.builder(PooTradeTags.BANKER_LEVEL_4)
            .add(PooTrades.BANKER_4_EYE_ARMOR_TRIM)
            .add(PooTrades.BANKER_4_HURT_DISC)
            .add(PooTrades.BANKER_4_MELEE_PROTECTION)
            .add(PooTrades.BANKER_4_HEART_OF_THE_SEA)
            .add(PooTrades.BANKER_4_NAUTILUS_SHELL)
        ;
        this.builder(PooTradeTags.BANKER_LEVEL_5)
            .add(PooTrades.BANKER_5_ELYTRA)
            .add(PooTrades.BANKER_5_RAW_RED_POO)
            .add(PooTrades.BANKER_5_RED_POO_UPGRADE_TEMPLATE)
            .add(PooTrades.BANKER_5_POOP_STAR_UPGRADE_TEMPLATE)
            .add(PooTrades.BANKER_5_SILENCE_ARMOR_TRIM)
        ;
        this.builder(PooTradeTags.BOOK_MASTER_LEVEL_1)
            .add(PooTrades.BOOK_MASTER_KNOCKBACK)
            .add(PooTrades.BOOK_MASTER_DEPTH_STRIDER)
            .add(PooTrades.BOOK_MASTER_PROTECTION)
            .add(PooTrades.BOOK_MASTER_PROJECTILE_PROTECTION)
            .add(PooTrades.BOOK_MASTER_AQUA_AFFINITY)
        ;
        this.builder(PooTradeTags.BOOK_MASTER_LEVEL_2)
            .add(PooTrades.BOOK_MASTER_FIRE_PROTECTION)
            .add(PooTrades.BOOK_MASTER_FIRE_ASPECT)
            .add(PooTrades.BOOK_MASTER_SMITE)
            .add(PooTrades.BOOK_MASTER_THORNS)
            .add(PooTrades.BOOK_MASTER_FROST_WALKER)
        ;
        this.builder(PooTradeTags.BOOK_MASTER_LEVEL_3)
            .add(PooTrades.BOOK_MASTER_BLAST_PROTECTION)
            .add(PooTrades.BOOK_MASTER_SHARPNESS)
            .add(PooTrades.BOOK_MASTER_WIND_BURST)
            .add(PooTrades.BOOK_MASTER_FEATHER_FALLING)
            .add(PooTrades.BOOK_MASTER_RESPIRATION)
        ;
        this.builder(PooTradeTags.BOOK_MASTER_LEVEL_4)
            .add(PooTrades.BOOK_MASTER_FORTUNE)
            .add(PooTrades.BOOK_MASTER_SILK_TOUCH)
            .add(PooTrades.BOOK_MASTER_SWEEPING_EDGE)
            .add(PooTrades.BOOK_MASTER_LOOTING)
            .add(PooTrades.BOOK_MASTER_EFFICIENCY_4)
        ;
        this.builder(PooTradeTags.BOOK_MASTER_LEVEL_5)
            .add(PooTrades.BOOK_MASTER_UNBREAKING)
            .add(PooTrades.BOOK_MASTER_MENDING)
            .add(PooTrades.BOOK_MASTER_EFFICIENCY)
            .add(PooTrades.BOOK_MASTER_SOUL_SPEED)
            .add(PooTrades.BOOK_MASTER_SWIFT_SNEAK)
        ;
    }
}
