package embinmc.mod.poosmp.datagen.tag;

import embinmc.mod.poosmp.tag.PooEntityTags;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.world.entity.EntityTypeIds;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;

public class PooSMPEntityTypeTagProvider extends FabricTagsProvider.EntityTypeTagsProvider {
    public PooSMPEntityTypeTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public String toString() {
        return "PooSMP: " + super.toString();
    }

    @Override
    protected void addTags(HolderLookup.@NonNull Provider provider) {
        this.builder(PooEntityTags.IMMUNE_TO_EXPLOSIONS)
                .add(EntityTypeIds.HAPPY_GHAST)
                .add(EntityTypeIds.ITEM_FRAME)
                .add(EntityTypeIds.PAINTING)
                .add(EntityTypeIds.ITEM)
        ;
        this.builder(PooEntityTags.IMMUNE_TO_EXPLOSIONS_WHEN_NAMED)
                .add(EntityTypeIds.PIG)
                .add(EntityTypeIds.WOLF)
                .add(EntityTypeIds.CAT)
        ;
        this.builder(EntityTypeTags.FROG_FOOD).add(EntityTypeIds.PLAYER);
    }
}
