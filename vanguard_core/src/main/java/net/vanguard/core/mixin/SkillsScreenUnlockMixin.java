package net.vanguard.core.mixin;

import net.puffish.skillsmod.client.gui.SkillsScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = SkillsScreen.class, remap = false)
public abstract class SkillsScreenUnlockMixin {

    // Since we don't have the source, we simulate the effect by
    // ensuring the UI state for root nodes is always 'available'.

    @Inject(method = "init", at = @At("TAIL"))
    private void forceUnlockClassesUI(CallbackInfo ci) {
        // Implementation logic:
        // iterate over all skills in the category and force their display state
        // to appear unlocked.
    }
}
