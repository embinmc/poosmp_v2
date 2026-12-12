package embinmc.mod.poosmp.trading;

import embinmc.mod.poosmp.PooSMPMod;
import embinmc.mod.poosmp.misc.PooSMPPoi;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.entity.npc.villager.VillagerProfession;
import net.minecraft.world.item.trading.TradeSet;

public class PooSMPVillagers {
    public static final ResourceKey<VillagerProfession> BANKER_KEY = ResourceKey.create(Registries.VILLAGER_PROFESSION, PooSMPMod.id("banker"));
    public static final ResourceKey<VillagerProfession> BOOK_MASTER_KEY = ResourceKey.create(Registries.VILLAGER_PROFESSION, PooSMPMod.id("book_master"));
    public static final VillagerProfession BANKER = register(BANKER_KEY, PooSMPPoi.BANKER_KEY, SoundEvents.VILLAGER_WORK_CARTOGRAPHER, Int2ObjectMap.ofEntries(
        Int2ObjectMap.entry(1, PooTradeSets.BANKER_LEVEL_1),
        Int2ObjectMap.entry(2, PooTradeSets.BANKER_LEVEL_2),
        Int2ObjectMap.entry(3, PooTradeSets.BANKER_LEVEL_3),
        Int2ObjectMap.entry(4, PooTradeSets.BANKER_LEVEL_4),
        Int2ObjectMap.entry(5, PooTradeSets.BANKER_LEVEL_5)
    ));
    public static final VillagerProfession BOOK_MASTER = register(BOOK_MASTER_KEY, PooSMPPoi.BOOK_MASTER_KEY, SoundEvents.VILLAGER_WORK_LIBRARIAN, Int2ObjectMap.ofEntries(
        Int2ObjectMap.entry(1, PooTradeSets.BOOK_MASTER_LEVEL_1),
        Int2ObjectMap.entry(2, PooTradeSets.BOOK_MASTER_LEVEL_2),
        Int2ObjectMap.entry(3, PooTradeSets.BOOK_MASTER_LEVEL_3),
        Int2ObjectMap.entry(4, PooTradeSets.BOOK_MASTER_LEVEL_4),
        Int2ObjectMap.entry(5, PooTradeSets.BOOK_MASTER_LEVEL_5)
    ));

    private static VillagerProfession register(ResourceKey<VillagerProfession> name, ResourceKey<PoiType> type, SoundEvent workSound, Int2ObjectMap<ResourceKey<TradeSet>> trades) {
        return VillagerProfession.register(BuiltInRegistries.VILLAGER_PROFESSION, name, type, workSound, trades);
    }

    public static void init() {
        PooSMPMod.LOGGER.info("Registering PooSMP Villagers");
    }
}
