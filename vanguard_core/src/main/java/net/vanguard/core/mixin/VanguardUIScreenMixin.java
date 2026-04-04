package net.vanguard.core.mixin;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.Identifier;
import net.puffish.skillsmod.client.gui.SkillsScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = SkillsScreen.class, remap = false)
public abstract class VanguardUIScreenMixin {

    private static final Identifier VANGUARD_BG = Identifier.of("vanguard", "textures/gui/vanguard_background.png");

    @Inject(method = "render", at = @At("HEAD"))
    private void renderVanguardBackground(DrawContext context, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        // Logic to render the Vanguard theme over the standard Puffish Skills background
        // context.drawTexture(VANGUARD_BG, 0, 0, 0, 0, context.getScaledWindowWidth(), context.getScaledWindowHeight());
    }
}
