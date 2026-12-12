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
            .add(PooTrades.BANKER_GENERAL_ENCHANTED_BOOK_LOW)
            .add(PooTrades.BANKER_1_ENDER_PEARL)
            .add(PooTrades.BANKER_1_WARP_STICK)
            .add(PooTrades.BANKER_1_OMINOUS_BOTTLE)
        ;
        this.builder(PooTradeTags.BANKER_LEVEL_2)
            .add(PooTrades.BANKER_GENERAL_ENCHANTED_BOOK_MID)
            .add(PooTrades.BANKER_2_EXPERIENCE_BOTTLE)
            .add(PooTrades.BANKER_2_PHANTOM_MEMBRANE)
            .add(PooTrades.BANKER_2_DRAGON_ANNOYANCE)
            .add(PooTrades.BANKER_2_OMINOUS_BOTTLE)
        ;
        this.builder(PooTradeTags.BANKER_LEVEL_3)
            .add(PooTrades.BANKER_GENERAL_ENCHANTED_BOOK_MID)
            .add(PooTrades.BANKER_3_BLUE_ICE)
            .add(PooTrades.BANKER_3_ECHO_SHARD)
            .add(PooTrades.BANKER_3_FLOW_ARMOR_TRIM)
            .add(PooTrades.BANKER_3_DIMWORLD_STICK)
        ;
        this.builder(PooTradeTags.BANKER_LEVEL_4)
            .add(PooTrades.BANKER_GENERAL_ENCHANTED_BOOK_HIGH)
            .add(PooTrades.BANKER_4_EYE_ARMOR_TRIM)
            .add(PooTrades.BANKER_4_HURT_DISC)
            .add(PooTrades.BANKER_4_EFFICIENCY_4)
        ;
        this.builder(PooTradeTags.BANKER_LEVEL_5)
            .add(PooTrades.BANKER_GENERAL_ENCHANTED_BOOK_HIGH)
            .add(PooTrades.BANKER_5_ELYTRA)
            .add(PooTrades.BANKER_5_RAW_RED_POO)
            .add(PooTrades.BANKER_5_RED_POO_UPGRADE_TEMPLATE)
            .add(PooTrades.BANKER_5_POOP_STAR_UPGRADE_TEMPLATE)
            .add(PooTrades.BANKER_5_SILENCE_ARMOR_TRIM)
        ;
    }
}
