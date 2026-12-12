package embinmc.mod.poosmp.item.component;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import embinmc.mod.poosmp.misc.PooUtil;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.dimension.LevelStem;

import java.util.Optional;

public record DimensionWarperComponent(ResourceKey<Level> dimension, Optional<MobEffectInstance> statusEffect) {
    public static final MobEffectInstance DEFAULT_EFFECT = new MobEffectInstance(MobEffects.RESISTANCE, 8, 5, false, true);
    public static final Codec<DimensionWarperComponent> CODEC = RecordCodecBuilder.create(dw -> dw.group(
            ResourceKey.codec(Registries.DIMENSION).fieldOf("dimension").forGetter(DimensionWarperComponent::dimension),
            MobEffectInstance.CODEC.optionalFieldOf("status_effect").forGetter(DimensionWarperComponent::statusEffect)
    ).apply(dw, DimensionWarperComponent::new));
    public static final StreamCodec<RegistryFriendlyByteBuf, DimensionWarperComponent> STREAM_CODEC = StreamCodec.composite(
            ResourceKey.streamCodec(Registries.DIMENSION), DimensionWarperComponent::dimension,
            MobEffectInstance.STREAM_CODEC.apply(ByteBufCodecs::optional), DimensionWarperComponent::statusEffect,
            DimensionWarperComponent::new
    );
}
