package embinmc.mod.poosmp.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import embinmc.mod.poosmp.tag.PooEntityTags;
import net.minecraft.core.Holder;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Entity.class)
public abstract class EntityMixin {
    @Shadow public abstract EntityType<?> getType();

    @Shadow
    public abstract Holder<EntityType<?>> typeHolder();

    @ModifyReturnValue(method = "isInvulnerableToBase", at = @At("RETURN"))
    private boolean poosmp$allowImmuneToExplosion(boolean original, @Local(argsOnly = true, name = "source") DamageSource source) {
        return original || (source.is(DamageTypeTags.IS_EXPLOSION) && this.typeHolder().is(PooEntityTags.IMMUNE_TO_EXPLOSIONS));
    }
}
