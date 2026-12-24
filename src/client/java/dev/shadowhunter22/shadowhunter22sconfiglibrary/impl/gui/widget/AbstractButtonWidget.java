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

	public AbstractButtonWidget(int x, int y, int width, int height, Component text, PressAction action) {
		super(x, y, width, height, text);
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

	public abstract static class Builder {
		protected final PressAction action;
		protected int x, y, width, height;

		public Builder(PressAction action) {
			this.action = action;
		}

		public Builder dimensions(int x, int y, int width, int height) {
			this.x = x;
			this.y = y;
			this.width = width;
			this.height = height;

			return this;
		}

		public abstract AbstractButtonWidget build();
	}
}
