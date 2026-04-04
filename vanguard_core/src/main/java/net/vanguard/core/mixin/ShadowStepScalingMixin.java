package net.vanguard.core.mixin;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.NbtCompound;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Objects;

@Mixin(PlayerEntity.class)
public abstract class ShadowStepScalingMixin {

    @Inject(method = "tick", at = @At("TAIL"))
    private void applyShadowStepScaling(CallbackInfo ci) {
        PlayerEntity player = (PlayerEntity) (Object) this;
        if (player.getWorld().isClient) return;

        // Check if player has Shadow Step unlocked (conceptual NBT check)
        // Puffish Skills stores unlocked skills in NBT
        NbtCompound skillsNbt = new NbtCompound();
        // player.writeCustomDataToNbt(skillsNbt);

        // Dynamic Scaling: Speed = Base + (Agility * 0.01)
        // We simulate reading Agility from RPGStats mirrored NBT
        NbtCompound cc = new NbtCompound(); // This would be fetched from mirror
        if (player.getCustomData().contains("vanguard_stats_mirror")) {
            NbtCompound stats = player.getCustomData().getCompound("vanguard_stats_mirror");
            int agility = stats.getInt("agility");

            if (agility > 0) {
                 Objects.requireNonNull(player.getAttributeInstance(EntityAttributes.GENERIC_MOVEMENT_SPEED))
                        .setBaseValue(0.1 + (agility * 0.001));
            }
        }
    }
}
