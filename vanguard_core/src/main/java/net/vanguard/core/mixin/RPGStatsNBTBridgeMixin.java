package net.vanguard.core.mixin;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.NbtCompound;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntity.class)
public abstract class RPGStatsNBTBridgeMixin {

    @Inject(method = "tick", at = @At("HEAD"))
    private void bridgeRPGStatsNBTInstant(CallbackInfo ci) {
        PlayerEntity player = (PlayerEntity) (Object) this;
        if (player.getWorld().isClient) return;

        NbtCompound cc = new NbtCompound();
        // Conceptually syncing Cardinal Components to persistent NBT
        // to be readable by Puffish Skills NBT providers instantly.
        NbtCompound mirror = new NbtCompound();
        // Since we unified RPGStats, we can access its persistent state tags
        if (player.getCustomData().contains("cardinal_components")) {
            NbtCompound data = player.getCustomData().getCompound("cardinal_components");
            if (data.contains("rpgstats:stats")) {
                player.getCustomData().put("vanguard_stats_mirror", data.get("rpgstats:stats").copy());
            }
        }
    }

    @Inject(method = "writeCustomDataToNbt", at = @At("TAIL"))
    private void bridgeRPGStatsNBTSave(NbtCompound nbt, CallbackInfo ci) {
        if (nbt.contains("cardinal_components")) {
            NbtCompound cc = nbt.getCompound("cardinal_components");
            if (cc.contains("rpgstats:stats")) {
                nbt.put("vanguard_stats_mirror", cc.get("rpgstats:stats").copy());
            }
        }
    }
}
