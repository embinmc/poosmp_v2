package embinmc.mod.poosmp.misc;

import com.google.common.collect.ImmutableSet;
import embinmc.mod.poosmp.PooSMPMod;
import embinmc.mod.poosmp.block.PooBlocks;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.entity.ai.village.poi.PoiTypes;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public class PooSMPPoi {
    public static final ResourceKey<PoiType> BANKER_KEY = poi_key("banker");
    public static final ResourceKey<PoiType> BOOK_MASTER_KEY = poi_key("book_master");
    public static final PoiType BANKER = register(BANKER_KEY, PooBlocks.BANKERS_TABLE);
    public static final PoiType BOOK_MASTER = register(BOOK_MASTER_KEY, PooBlocks.BOOK_MASTERS_TABLE);


    private static ResourceKey<PoiType> poi_key(String name) {
        return ResourceKey.create(Registries.POINT_OF_INTEREST_TYPE, PooSMPMod.id(name));
    }

    private static PoiType register(ResourceKey<PoiType> key, Block block) {

        return PoiTypes.register(BuiltInRegistries.POINT_OF_INTEREST_TYPE, key, ImmutableSet.<BlockState>builder().addAll(block.getStateDefinition().getPossibleStates()).build(), 1, 1);
    }

    public static void init() {
        PooSMPMod.LOGGER.info("Registering PooSMP POIs");
    }
}
