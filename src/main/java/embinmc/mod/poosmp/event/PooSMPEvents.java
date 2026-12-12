package embinmc.mod.poosmp.event;

import embinmc.mod.poosmp.PooSMPMod;
import embinmc.mod.poosmp.item.component.ItemUseComponents;
import embinmc.mod.poosmp.item.component.PooComponents;
import embinmc.mod.poosmp.item.component.WeddingRing;
import embinmc.mod.poosmp.misc.PooSavedData;
import embinmc.mod.poosmp.misc.PooServer;
import embinmc.mod.poosmp.upgrade.Upgrade;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.item.v1.ItemComponentTooltipProviderRegistry;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.cow.CowSoundVariants;
import net.minecraft.world.item.component.ItemAttributeModifiers;

import java.util.Objects;

public class PooSMPEvents {
    public static void register() {
        PooItemEvents.INVENTORY_TICK_PRE_ITEM.register(PooSMPMod.id("creative_snitch"),
            (itemStack, serverLevel, entity, slot) -> {
                if (itemStack.has(PooComponents.FROM_CREATIVE)) {
                    if (itemStack.getOrDefault(PooComponents.FROM_CREATIVE, false)) {
                        MinecraftServer server = serverLevel.getServer();
                        Component playerName = entity.getName();
                        Component text = Component.translatable("poosmp.creative_snitch", playerName, itemStack.getStyledHoverName());
                        server.getPlayerList().broadcastSystemMessage(text, false);
                    }
                    itemStack.remove(PooComponents.FROM_CREATIVE);
                }
                return true;
            }
        );

        PooItemEvents.INVENTORY_TICK_PRE_ITEM.register(PooSMPMod.id("wedding_ring"),
                (itemStack, serverLevel, entity, slot) -> {
                    if (!itemStack.has(PooComponents.WEDDING_RING))
                        return true;
                    WeddingRing weddingRing = Objects.requireNonNull(itemStack.get(PooComponents.WEDDING_RING));
                    boolean isMarried = entity instanceof ServerPlayer player && weddingRing.isUserMarried(itemStack, player);
                    ItemAttributeModifiers attributes = isMarried ? weddingRing.marriedAttributes() : weddingRing.notMarriedAttributes();
                    if (!itemStack.getOrDefault(DataComponents.ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.EMPTY).equals(attributes))
                        itemStack.set(DataComponents.ATTRIBUTE_MODIFIERS, attributes);
                    return true;
                }
        );


        ItemComponentTooltipProviderRegistry.addAfter(DataComponents.JUKEBOX_PLAYABLE, PooComponents.DECODE_EXCEPTION);
        ItemComponentTooltipProviderRegistry.addAfter(DataComponents.JUKEBOX_PLAYABLE, PooComponents.REQUESTED_DISC);
        ItemComponentTooltipProviderRegistry.addAfter(DataComponents.JUKEBOX_PLAYABLE, PooComponents.BIOME_TRANSFORMER);
        ItemComponentTooltipProviderRegistry.addAfter(DataComponents.JUKEBOX_PLAYABLE, PooComponents.MOB_SUMMONER);
        ItemUseComponents.register();

        /// [Upgrade#onRespawn(int, ServerPlayer)]
        ServerPlayerEvents.AFTER_RESPAWN.register((oldPlayer, newPlayer, alive) -> {
            Upgrade.withPurchasedUpgrades(newPlayer, (upgradeHolder, bought) -> {
                Upgrade upgrade = upgradeHolder.value();
                upgrade.onRespawn(bought, newPlayer);
            });
        });

        /// [Upgrade#onTick(int, ServerPlayer)]
        embinmc.mod.strangeitems.event.ServerPlayerEvents.ON_TICK.register(serverPlayer -> {
            if (serverPlayer.tickCount % 5 == 0)
                PooSavedData.syncToClient(serverPlayer);
            Upgrade.withPurchasedUpgrades(serverPlayer, (upgradeHolder, bought) -> {
                Upgrade upgrade = upgradeHolder.value();
                upgrade.onTick(bought, serverPlayer);
            });
            return InteractionResult.PASS;
        });

        /// [Upgrade#onHitEntity(int, ServerPlayer, LivingEntity)]
        ServerLivingEntityEvents.ALLOW_DAMAGE.register((entity, source, amount) -> {
            if (source.getDirectEntity() instanceof ServerPlayer player && source.is(DamageTypeTags.IS_PLAYER_ATTACK)) {
                Upgrade.withPurchasedUpgrades(player, (upgradeHolder, bought) -> {
                    Upgrade upgrade = upgradeHolder.value();
                    upgrade.onHitEntity(bought, player, entity);
                });
            }
            return true;
        });

        /// [Upgrade#onDeath(int, ServerPlayer)]
        ServerLivingEntityEvents.ALLOW_DEATH.register((entity, source, amount) -> {
            if (entity instanceof ServerPlayer player) {
                Upgrade.withPurchasedUpgrades(player, (upgradeHolder, bought) -> {
                    Upgrade upgrade = upgradeHolder.value();
                    upgrade.onDeath(bought, player);
                });
            }
            return true;
        });

        /// [Upgrade#onJoin(int, ServerPlayer)]
        ServerPlayerEvents.JOIN.register(player -> {
            Upgrade.withPurchasedUpgrades(player, (upgradeHolder, bought) -> {
                Upgrade upgrade = upgradeHolder.value();
                upgrade.onJoin(bought, player);
            });
        });

        ServerTickEvents.START_SERVER_TICK.register(server -> {
            if (server.getTickCount() % 12000 == 2000) {
                MutableComponent[] pooTips = {
                    Component.literal("Use ").append(Component.literal("/sell").withStyle(ChatFormatting.ITALIC, ChatFormatting.YELLOW)).append(" to sell items!"), // intentionally doubled
                    Component.literal("Use ").append(Component.literal("/sell").withStyle(ChatFormatting.ITALIC, ChatFormatting.YELLOW)).append(" to sell items!"),
                    Component.literal("Hit ").append(Component.keybind("key.poosmp.open_upgrades_screen").withStyle(ChatFormatting.ITALIC, ChatFormatting.YELLOW)).append(" to open the Upgrade screen!"),
                    Component.literal("Hit ").append(Component.keybind("key.poosmp.open_upgrades_screen").withStyle(ChatFormatting.ITALIC, ChatFormatting.YELLOW)).append(" to open the Upgrade screen!"),
                    Component.literal("Hit ").append(Component.keybind("key.poosmp.open_shop_screen").withStyle(ChatFormatting.ITALIC, ChatFormatting.YELLOW)).append(" to open the Shop!"),
                    Component.literal("Hit ").append(Component.keybind("key.poosmp.open_shop_screen").withStyle(ChatFormatting.ITALIC, ChatFormatting.YELLOW)).append(" to open the Shop!"),
                    Component.literal("Dirt can be crafted into a Block of Poop!"),
                    Component.literal("Pooplets are a very good food source!"),
                    Component.literal("Pooplets are a very good food source!"),
                    Component.literal("The \"Banker\" villager exists! They do anything but banking, because they're a fraud."),
                    Component.literal("Using ").append(Component.literal("/sell inv").withStyle(ChatFormatting.ITALIC, ChatFormatting.YELLOW))
                        .append(" will sell everything in your inventory that can be sold!"),
                    Component.literal("The Red Poo tool and armor set is stronger than Netherite!"),
                    Component.literal("The Warp Stick will take you to a very empty dimension."),
                    Component.literal("The Gloomy Stick will take you to a very dark dimension."),
                    Component.literal("Cubey is a cheater"),
                    Component.literal("You have gout."),
                    Component.literal("JeremyGamer13 is evil."),
                    Component.literal("PooSMP is %,d Minecraft updates behind!".formatted(server.overworld().getRandom().nextIntBetweenInclusive(200, 67000))),
                    Component.literal("Cubey hates you"),
                    Component.literal("The \"Book Master\" villager exists! The librarian is useless now. Get a new job, bitch."),
                };
                int tip = server.overworld().getRandom().nextIntBetweenInclusive(0, pooTips.length);
                if (tip == pooTips.length) {
                    server.getPlayerList().broadcastSystemMessage(Component.literal("SUPER POOP EVENT: STARTING IN 67 YEARS!!!!!").withColor(0xFF0000), false);
                    server.getPlayerList().getPlayers().forEach(player -> {
                        player.giveExperiencePoints(4000);
                        player.level().playSound(null, player.blockPosition(), SoundEvents.COW_SOUNDS.get(CowSoundVariants.SoundSet.CLASSIC).deathSound().value(), SoundSource.HOSTILE);
                        player.level().playSound(null, player.blockPosition(), SoundEvents.HORSE_DEATH, SoundSource.HOSTILE);
                        player.level().playSound(null, player.blockPosition(), SoundEvents.SHEEP_DEATH, SoundSource.HOSTILE);
                        player.level().playSound(null, player.blockPosition(), SoundEvents.VILLAGER_DEATH, SoundSource.HOSTILE);
                    });
                } else {
                    server.getPlayerList().broadcastSystemMessage(Component.translatable("poosmp.poo_tip", pooTips[tip]).withStyle(ChatFormatting.GOLD), false);
                    server.getPlayerList().getPlayers().forEach(player -> {
                        player.giveExperiencePoints(120);
                        player.level().playSound(null, player.blockPosition(), SoundEvents.EXPERIENCE_ORB_PICKUP, SoundSource.PLAYERS);
                    });
                }
            }
        });
        ServerTickEvents.START_SERVER_TICK.register(server -> {
            if (server instanceof PooServer pooServer) {
                pooServer.poosmp$voteKickManager().tick(server);
            }
        });
    }
}
