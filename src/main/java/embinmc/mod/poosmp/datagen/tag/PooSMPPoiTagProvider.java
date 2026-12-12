package embinmc.mod.poosmp.datagen.tag;

import embinmc.mod.poosmp.misc.PooSMPPoi;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.PoiTypeTags;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;

public class PooSMPPoiTagProvider extends FabricTagsProvider<PoiType> {
    public PooSMPPoiTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, Registries.POINT_OF_INTEREST_TYPE, registriesFuture);
    }

    @Override
    protected void addTags(HolderLookup.@NonNull Provider wrapperLookup) {
        this.builder(PoiTypeTags.ACQUIRABLE_JOB_SITE)
            .add(PooSMPPoi.BANKER_KEY)
            .add(PooSMPPoi.BOOK_MASTER_KEY)
        ;
    }
}
