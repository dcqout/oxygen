package dcq.oxy_mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Environment(EnvType.CLIENT)
@Mixin(Gui.class)
public abstract class BubblesMix {
    private static final Identifier AIR = Identifier.withDefaultNamespace("hud/air_plus");
    private static final Identifier AIR_BACK = Identifier.withDefaultNamespace("hud/air_plus_back");
    private static final Identifier AIR_MID = Identifier.withDefaultNamespace("hud/air_plus_mid");
    private static final Identifier AIR_FINAL = Identifier.withDefaultNamespace("hud/air_plus_final");
    private static final Identifier AIRY = Identifier.withDefaultNamespace("hud/airy_plus");
    private static final Identifier AIRY_BACK = Identifier.withDefaultNamespace("hud/airy_plus_back");
    private static final Identifier AIRY_MID = Identifier.withDefaultNamespace("hud/airy_plus_mid");
    private static final Identifier AIRY_FINAL = Identifier.withDefaultNamespace("hud/airy_plus_final");

    @Shadow private static int getCurrentAirSupplyBubble(int i, int j, int k) {return 0;}

    @Inject(method = "renderAirBubbles", at = @At("TAIL"))
    private void PlusAirBubbles(GuiGraphics guiGraphics, Player player, int i, int j, int k, CallbackInfo info) {
        int l = player.getAirSupply() > player.getMaxAirSupply() ? player.getMaxAirSupply() : 0;
        boolean bl = player.isEyeInFluid(FluidTags.WATER);
        if (bl) {
            int m = Math.clamp(player.getAirSupply()-player.getMaxAirSupply(),0,l);
            int n = getCurrentAirSupplyBubble(m, l, -3);
            int z = getCurrentAirSupplyBubble(m, l, -2);
            int w = getCurrentAirSupplyBubble(m, l, -1);
            int o = getCurrentAirSupplyBubble(m, l, 0);
            boolean bl2 = n != o;
            for (int q = 1; q <= 10; q++) {
                int r = k - (q - 1) * 8 - 9;
                if (q <= n) {
                    guiGraphics.blitSprite(RenderPipelines.GUI_TEXTURED, AIR, r, j, 9, 9);
                } else if (bl2 && q == z) {
                    guiGraphics.blitSprite(RenderPipelines.GUI_TEXTURED, AIR_BACK, r, j, 9, 9);
                } else if (bl2 && q == w) {
                    guiGraphics.blitSprite(RenderPipelines.GUI_TEXTURED, AIR_MID, r, j, 9, 9);
                } else if (bl2 && q == o) {
                    guiGraphics.blitSprite(RenderPipelines.GUI_TEXTURED, AIR_FINAL, r, j, 9, 9);
                }
            }
        }
        if (bl) {
            int m = Math.clamp(player.getAirSupply()-(player.getMaxAirSupply()+player.getMaxAirSupply()), 0, l);
            int n = getCurrentAirSupplyBubble(m, l, -3);
            int z = getCurrentAirSupplyBubble(m, l, -2);
            int w = getCurrentAirSupplyBubble(m, l, -1);
            int o = getCurrentAirSupplyBubble(m, l, 0);
            boolean bl2 = n != o;
            for (int q = 1; q <= 10; q++) {
                int r = k - (q - 1) * 8 - 9;
                if (q <= n) {
                    guiGraphics.blitSprite(RenderPipelines.GUI_TEXTURED, AIRY, r, j, 9, 9);
                } else if (bl2 && q == z) {
                    guiGraphics.blitSprite(RenderPipelines.GUI_TEXTURED, AIRY_BACK, r, j, 9, 9);
                } else if (bl2 && q == w) {
                    guiGraphics.blitSprite(RenderPipelines.GUI_TEXTURED, AIRY_MID, r, j, 9, 9);
                } else if (bl2 && q == o) {
                    guiGraphics.blitSprite(RenderPipelines.GUI_TEXTURED, AIRY_FINAL, r, j, 9, 9);
                }
            }
        }
    }

}
