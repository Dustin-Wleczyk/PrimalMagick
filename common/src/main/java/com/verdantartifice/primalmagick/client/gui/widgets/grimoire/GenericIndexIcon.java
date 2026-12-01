package com.verdantartifice.primalmagick.client.gui.widgets.grimoire;

import com.verdantartifice.primalmagick.Constants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;

/**
 * Icon to show a generic texture on a grimoire topic button.
 * 
 * @author Daedalus4096
 */
public class GenericIndexIcon extends AbstractIndexIcon {
    protected final Identifier iconLocation;
    
    protected GenericIndexIcon(Identifier loc, boolean large) {
        super(large);
        this.iconLocation = loc;
    }
    
    public static GenericIndexIcon of(Identifier loc, boolean large) {
        return new GenericIndexIcon(loc, large);
    }

    @Override
    public void render(GuiGraphicsExtractor guiGraphics, double x, double y, float scale) {
        if (this.iconLocation != null) {
            float s = this.large ? 0.06F : 0.04F;
            int d = this.large ? 8 : 5;
            guiGraphics.pose().pushMatrix();
            guiGraphics.pose().translate((float)x + d, (float)y + d);
            guiGraphics.pose().scale(s, s);
            guiGraphics.pose().scale(scale, scale);
            int offset = (int)(-d / s);
            blit(guiGraphics, this.iconLocation, offset, offset, 255);
            guiGraphics.pose().popMatrix();
        }
    }

    public static void blit(GuiGraphicsExtractor guiGraphics, Identifier icon, int x, int y, int textureSize) {
        String path = icon.getPath();
        if (path.startsWith("gui/sprites/")) {
            guiGraphics.blitSprite(RenderPipelines.GUI_TEXTURED, icon, x, y, 255, 255);
        } else if (icon.getNamespace().equals(Constants.MOD_ID) && path.startsWith("textures/research/discipline_")
                && path.endsWith(".png") && Minecraft.getInstance().getResourceManager().getResource(icon).isEmpty()) {
            // Built-in discipline definitions use texture paths even though the shipped images are atlas sprites.
            Identifier sprite = icon.withPath(path.substring("textures/".length(), path.length() - ".png".length()));
            guiGraphics.blitSprite(RenderPipelines.GUI_TEXTURED, sprite, x, y, 255, 255);
        } else {
            guiGraphics.blit(RenderPipelines.GUI_TEXTURED, icon, x, y, 0, 0, 255, 255, textureSize, textureSize);
        }
    }
}
