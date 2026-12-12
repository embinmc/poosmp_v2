package embinmc.mod.poosmp.trading;

import embinmc.mod.poosmp.PooSMPMod;
import embinmc.mod.poosmp.misc.QuickBootstrapLoader;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.trading.TradeSet;
import net.minecraft.world.item.trading.VillagerTrade;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

import java.util.Optional;

public interface PooTradeSets {
    ResourceKey<TradeSet> BANKER_LEVEL_1 = create("banker/level_1");
    ResourceKey<TradeSet> BANKER_LEVEL_2 = create("banker/level_2");
    ResourceKey<TradeSet> BANKER_LEVEL_3 = create("banker/level_3");
    ResourceKey<TradeSet> BANKER_LEVEL_4 = create("banker/level_4");
    ResourceKey<TradeSet> BANKER_LEVEL_5 = create("banker/level_5");
    ResourceKey<TradeSet> BOOK_MASTER_LEVEL_1 = create("book_master/level_1");
    ResourceKey<TradeSet> BOOK_MASTER_LEVEL_2 = create("book_master/level_2");
    ResourceKey<TradeSet> BOOK_MASTER_LEVEL_3 = create("book_master/level_3");
    ResourceKey<TradeSet> BOOK_MASTER_LEVEL_4 = create("book_master/level_4");
    ResourceKey<TradeSet> BOOK_MASTER_LEVEL_5 = create("book_master/level_5");

    private static ResourceKey<TradeSet> create(final String path) {
        return ResourceKey.create(Registries.TRADE_SET, PooSMPMod.id(path));
    }

    static void bootstrap(BootstrapContext<TradeSet> context) {
        new QuickBootstrapLoader<TradeSet>(context) {
            @Override
            public void bootstrap() {
                this.createSet(BANKER_LEVEL_1, PooTradeTags.BANKER_LEVEL_1, 2);
                this.createSet(BANKER_LEVEL_2, PooTradeTags.BANKER_LEVEL_2, 3);
                this.createSet(BANKER_LEVEL_3, PooTradeTags.BANKER_LEVEL_3, 3);
                this.createSet(BANKER_LEVEL_4, PooTradeTags.BANKER_LEVEL_4, 2);
                this.createSet(BANKER_LEVEL_5, PooTradeTags.BANKER_LEVEL_5, 2);

                this.createSet(BOOK_MASTER_LEVEL_1, PooTradeTags.BOOK_MASTER_LEVEL_1, 4);
                this.createSet(BOOK_MASTER_LEVEL_2, PooTradeTags.BOOK_MASTER_LEVEL_2, 4);
                this.createSet(BOOK_MASTER_LEVEL_3, PooTradeTags.BOOK_MASTER_LEVEL_3, 4);
                this.createSet(BOOK_MASTER_LEVEL_4, PooTradeTags.BOOK_MASTER_LEVEL_4, 4);
                this.createSet(BOOK_MASTER_LEVEL_5, PooTradeTags.BOOK_MASTER_LEVEL_5, 4);
            }

            public void createSet(ResourceKey<TradeSet> key, TagKey<VillagerTrade> tag, int tradesUnlocked) {
                this.context.register(key, new TradeSet(
                    this.context.lookup(Registries.VILLAGER_TRADE).getOrThrow(tag),
                    ContextIntProviders.exactly(tradesUnlocked),
                    false,
                    Optional.of(key.identifier().withPrefix("trade_set/"))
                ));
            }
        }.bootstrap();
    }
}
