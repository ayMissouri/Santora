package dev.santora.ui;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;

public abstract class SantoraInputScreen extends SantoraScreenBase {

	protected SantoraInputScreen(Screen parent) {
		super(parent);
	}

	@Override
	public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
		if (ui.mouseClicked((int) event.x(), (int) event.y(), uiButton(event.button()))) {
			return true;
		}
		return super.mouseClicked(event, doubleClick);
	}

	@Override
	public boolean mouseDragged(MouseButtonEvent event, double dragX, double dragY) {
		if (ui.mouseDragged((int) event.x(), (int) event.y(), uiButton(event.button()))) {
			return true;
		}
		return super.mouseDragged(event, dragX, dragY);
	}

	@Override
	public boolean mouseReleased(MouseButtonEvent event) {
		if (ui.mouseReleased((int) event.x(), (int) event.y(), uiButton(event.button()))) {
			return true;
		}
		return super.mouseReleased(event);
	}

	@Override
	public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
		if (ui.mouseScrolled((int) mouseX, (int) mouseY, scrollY)) {
			return true;
		}
		return super.mouseScrolled(mouseX, mouseY, scrollX, scrollY);
	}

	@Override
	public boolean keyPressed(KeyEvent event) {
		if (ui.keyPressed(uiKey(event.key()), uiModifiers(event.modifiers()))) {
			return true;
		}
		return super.keyPressed(event);
	}

	@Override
	public boolean charTyped(CharacterEvent event) {
		if (ui.charTyped(event.codepointAsString(), event.isAllowedChatCharacter())) {
			return true;
		}
		return super.charTyped(event);
	}

	// SantoraUi speaks the old GLFW numbers. Minecraft 26.3 switched every key and mouse
	// button to new numbers, so I translate here, where each version compiles its own copy.
	private static int uiButton(int button) {
		if (button == InputConstants.MOUSE_BUTTON_LEFT) return 0;
		if (button == InputConstants.MOUSE_BUTTON_RIGHT) return 1;
		return 2;
	}

	private static int uiKey(int key) {
		if (key == InputConstants.KEY_ESCAPE) return 256;
		if (key == InputConstants.KEY_RETURN) return 257;
		if (key == InputConstants.KEY_NUMPADENTER) return 335;
		if (key == InputConstants.KEY_BACKSPACE) return 259;
		if (key == InputConstants.KEY_SPACE) return 32;
		if (key == InputConstants.KEY_Q) return 81;
		if (key == InputConstants.KEY_V) return 86;
		return -1;
	}

	private static int uiModifiers(int modifiers) {
		int ui = 0;
		if ((modifiers & InputConstants.MOD_CONTROL) != 0) ui |= 0x0002;
		if ((modifiers & InputConstants.MOD_SUPER) != 0) ui |= 0x0008;
		return ui;
	}
}
