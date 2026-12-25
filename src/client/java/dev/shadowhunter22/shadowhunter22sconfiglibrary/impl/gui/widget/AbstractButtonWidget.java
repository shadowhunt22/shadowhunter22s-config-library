//
// Copyright (c) 2026 by ShadowHunter22. All rights reserved.
// See LICENSE file in the project root for details.
//

package dev.shadowhunter22.shadowhunter22sconfiglibrary.impl.gui.widget;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

import net.minecraft.client.gui.components.AbstractButton;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.input.InputWithModifiers;
import net.minecraft.network.chat.Component;

import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Internal
public abstract class AbstractButtonWidget extends AbstractButton {
	private final PressAction action;

	public AbstractButtonWidget(int width, int height, Component text, PressAction action) {
		super(0, 0, width, height, text);

		this.action = action;
	}

	@Override
	public void onPress(InputWithModifiers input) {
		this.action.onPress(this);
	}

	@Override
	protected void updateWidgetNarration(NarrationElementOutput narrationElementOutput) {
	}

	@Environment(EnvType.CLIENT)
	public interface PressAction {
		void onPress(AbstractButtonWidget button);
	}
}
