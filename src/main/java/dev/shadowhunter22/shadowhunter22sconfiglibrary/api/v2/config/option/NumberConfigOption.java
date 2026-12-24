//
// Copyright (c) 2026 by ShadowHunter22. All rights reserved.
// See LICENSE file in the project root for details.
//

package dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.option;

import java.lang.reflect.Field;
import java.util.function.Function;

import dev.shadowhunter22.shadowhunter22sconfiglibrary.impl.TranslationUtil;

import net.minecraft.network.chat.Component;

public abstract class NumberConfigOption<T extends Number> extends ConfigOption<T> {
	private T min, max;

	public NumberConfigOption(String definition, Object config, Field field, T min, T max, T defaultValue) {
		super(definition, config, field, defaultValue);

		this.min = min;
		this.max = max;
	}

	public abstract T converter(double value);

	public T getMin() {
		return this.min;
	}

	public void setMin(T value) {
		this.min = value;
	}

	public T getMax() {
		return this.max;
	}

	public void setMax(T value) {
		this.max = value;
	}

	@Override
	public Component getText() {
		return Component.literal(this.getValue().toString());
	}
}
