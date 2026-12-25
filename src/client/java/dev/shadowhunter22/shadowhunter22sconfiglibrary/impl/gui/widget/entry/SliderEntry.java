//
// Copyright (c) 2026 by ShadowHunter22. All rights reserved.
// See LICENSE file in the project root for details.
//

package dev.shadowhunter22.shadowhunter22sconfiglibrary.impl.gui.widget.entry;

import java.util.List;

import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.ConfigManager;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.option.AbstractConfigOption;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.option.NumberConfigOption;

import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;

import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Internal
public class SliderEntry<T extends Number> extends ConfigOptionEntry<T> {
	OptionSliderButton slider;

	public SliderEntry(ConfigManager<?> manager, AbstractConfigOption<T> option) {
		super(manager, option);
	}

	@Override
	protected List<AbstractWidget> buildButtonWidgets() {
		this.slider = new OptionSliderButton();

		return List.of(
				this.slider
		);
	}

	private class OptionSliderButton extends AbstractSliderButton {
		private final NumberConfigOption<T> option;

		public OptionSliderButton() {
			NumberConfigOption<T> option = (NumberConfigOption<T>) SliderEntry.this.option;
			double min = option.getMin().doubleValue();
			double max = option.getMax().doubleValue();
			double value = (option.getValue().doubleValue() - min) / (max - min);

			super(SliderEntry.this.getWidth() - 151, 0, 105, 20, CommonComponents.EMPTY, value);

			this.option = option;

			this.updateMessage();
		}

		@Override
		protected void updateMessage() {
			this.setMessage(Component.literal(SliderEntry.this.option.getValue().toString()));
		}

		@Override
		protected void applyValue() {
			double value = Mth.lerp(this.value, this.option.getMin().doubleValue(), this.option.getMax().doubleValue());

			SliderEntry.this.option.setValue(this.option.converter(value));
			SliderEntry.this.update();
		}

		protected double syncSlider() {
			double min = this.option.getMin().doubleValue();
			double max = this.option.getMax().doubleValue();

			return max <= min ? 0 : Math.clamp((this.option.getValue().doubleValue() - min) / (max - min), 0, 1);
		}
	}

	@Override
	public void update() {
		super.update();

		this.slider.setValue(this.slider.syncSlider());
	}
}
