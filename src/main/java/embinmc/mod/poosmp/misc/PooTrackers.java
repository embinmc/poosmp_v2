package embinmc.mod.poosmp.misc;

import embinmc.mod.poosmp.PooSMPMod;
import embinmc.mod.poosmp.item.PooItemTags;
import embinmc.mod.strangeitems.StrangeRegistryKeys;
import embinmc.mod.strangeitems.datagen.TrackerDataProvider;
import embinmc.mod.strangeitems.tracker.BasicTracker;
import embinmc.mod.strangeitems.tracker.IdMapTracker;
import embinmc.mod.strangeitems.tracker.Tracker;
import embinmc.mod.strangeitems.tracker.Trigger;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.stats.StatFormatter;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

import java.util.Optional;

public interface PooTrackers {
    ResourceKey<Tracker> USE_BIOME_STICK = create("use_biome_stick");
    ResourceKey<Tracker> FILL_BIOME_WITH_STICK = create("fill_biome_with_stick");

    private static ResourceKey<Tracker> create(String id) {
        return ResourceKey.create(StrangeRegistryKeys.TRACKER_NEW, PooSMPMod.id(id));
    }

    static void bootstrap(BootstrapContext<Tracker> context) {
        idMap(context, USE_BIOME_STICK, PooTriggers.USE_BIOME_STICK, StatFormatter.DEFAULT, PooItemTags.TRACKERS_BIOME_STICK, "biome");
        idMap(context, FILL_BIOME_WITH_STICK, PooTriggers.BIOME_FILLED, StatFormatter.DEFAULT, PooItemTags.TRACKERS_BIOME_STICK, "biome");
    }

    // i didn't make it public in TrackerDataProvider what is wrong with me
    private static void basic(BootstrapContext<Tracker> context, ResourceKey<Tracker> key, Trigger trigger, StatFormatter statFormatter, TagKey<Item> itemTag) {
        HolderGetter<Item> items = context.lookup(Registries.ITEM);
        Identifier trackerId = key.identifier();
        context.register(key, new BasicTracker(
            trigger,
            Component.translatable("tracker." + trackerId.getNamespace() + "." + trackerId.getPath()
                .replace('/', '.')),
            Optional.empty(), statFormatter, trackerId, items.getOrThrow(itemTag)
        ));
    }

    private static void idMap(BootstrapContext<Tracker> context, ResourceKey<Tracker> key, Trigger trigger, StatFormatter statFormatter, TagKey<Item> itemTag, String translationPrefix) {
        HolderGetter<Item> items = context.lookup(Registries.ITEM);
        Identifier trackerId = key.identifier();
        context.register(key, new IdMapTracker(
            trigger,
            Component.translatable("tracker." + trackerId.getNamespace() + "." + trackerId.getPath()
                .replace('/', '.')),
            Optional.empty(), statFormatter, trackerId, items.getOrThrow(itemTag),
            Identifier.fromNamespaceAndPath(trackerId.getNamespace(), trackerId.getPath() + "_map"),
            Optional.of(translationPrefix)
        ));
    }
}
