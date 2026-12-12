package embinmc.mod.poosmp.trading;

import embinmc.mod.poosmp.PooSMPMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.trading.VillagerTrade;

public interface PooTradeTags {
    TagKey<VillagerTrade> BANKER_LEVEL_1 = create("banker/level_1");
    TagKey<VillagerTrade> BANKER_LEVEL_2 = create("banker/level_2");
    TagKey<VillagerTrade> BANKER_LEVEL_3 = create("banker/level_3");
    TagKey<VillagerTrade> BANKER_LEVEL_4 = create("banker/level_4");
    TagKey<VillagerTrade> BANKER_LEVEL_5 = create("banker/level_5");
    TagKey<VillagerTrade> BOOK_MASTER_LEVEL_1 = create("book_master/level_1");
    TagKey<VillagerTrade> BOOK_MASTER_LEVEL_2 = create("book_master/level_2");
    TagKey<VillagerTrade> BOOK_MASTER_LEVEL_3 = create("book_master/level_3");
    TagKey<VillagerTrade> BOOK_MASTER_LEVEL_4 = create("book_master/level_4");
    TagKey<VillagerTrade> BOOK_MASTER_LEVEL_5 = create("book_master/level_5");

    private static TagKey<VillagerTrade> create(final String name) {
        return TagKey.create(Registries.VILLAGER_TRADE, PooSMPMod.id(name));
    }
}
