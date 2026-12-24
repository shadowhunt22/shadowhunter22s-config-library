//
// Copyright (c) 2026 by ShadowHunter22. All rights reserved.
// See LICENSE file in the project root for details.
//

package dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.option.type;

import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.option.NumberConfigOption;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.impl.TranslationUtil;

import net.minecraft.network.chat.Component;

public class IntegerConfigOption<T extends Integer> implements NumberConfigOption<T> {
	private final String key, translationKey, definition;

	private T value, min, max;
	private final T defaultValue;

	public IntegerConfigOption(String definition, String key, T min, T max, T value, T defaultValue) {
		this.definition = definition;

		this.key = key;
		this.translationKey = TranslationUtil.translationKey("option", definition, this.key);

		this.value = value;
		this.min = min;
		this.max = max;
		this.defaultValue = defaultValue;
	}

	@Override
	public String getKey() {
		return this.key;
	}

	@Override
	public String getTranslationKey() {
		return this.translationKey;
	}

	@Override
	public Component getText() {
		return Component.translatable(TranslationUtil.translationKey("option", this.definition, this.key));
	}

	@Override
	public T getValue() {
		return this.value;
	}

	@Override
	public void setValue(Object value) {
		this.value = (T) value;
	}

	@Override
	public T getMin() {
		return this.min;
	}

	@Override
	public void setMin(Object value) {
		this.min = (T) value;
	}

	@Override
	public T getMax() {
		return this.max;
	}

	@Override
	public void setMax(Object value) {
		this.max = (T) value;
	}

	@Override
	public T getDefaultValue() {
		return this.defaultValue;
	}
}
