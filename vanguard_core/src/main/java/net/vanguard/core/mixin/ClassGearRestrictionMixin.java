package net.vanguard.core.mixin;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.nbt.NbtCompound;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntity.class)
public abstract class ClassGearRestrictionMixin {

    @Inject(method = "tick", at = @At("HEAD"))
    private void restrictThiefGear(CallbackInfo ci) {
        PlayerEntity player = (PlayerEntity) (Object) this;
        if (player.getWorld().isClient) return;

        ItemStack mainHand = player.getMainHandStack();
        // Check for specific Vanguard/Thief NBT tag instead of display name
        if (mainHand.getOrCreateNbt().getBoolean("ThiefGear")) {
            boolean isThief = false;
            // Check skill state in persistent data
            if (player.getCustomData().contains("puffish_skills")) {
                NbtCompound skills = player.getCustomData().getCompound("puffish_skills");
                if (skills.getCompound("unlocked").contains("thief_root_id")) {
                    isThief = true;
                }
            }

            if (!isThief) {
                player.dropItem(mainHand, false);
                player.setStackInHand(player.getActiveHand(), ItemStack.EMPTY);
                player.sendMessage(Text.literal("Requires Thief class!"), true);
            }
        }
    }
}
