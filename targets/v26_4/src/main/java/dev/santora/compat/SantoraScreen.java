package dev.santora.compat;

import dev.santora.ui.SantoraInputScreen;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;

public final class SantoraScreen extends SantoraInputScreen {

	public SantoraScreen(Screen parent) {
		super(parent);
	}

	@Override
	public void extractRenderState(GuiGraphicsExtractor gfx) {
		super.extractRenderState(gfx);
		draw(new ExtractorCanvas(gfx), gfx.mouseX(), gfx.mouseY());
	}

	@Override
	public void extractBackground(GuiGraphicsExtractor gfx) {
		if (wantsVanillaBackground()) {
			super.extractBackground(gfx);
		}
	}
}
