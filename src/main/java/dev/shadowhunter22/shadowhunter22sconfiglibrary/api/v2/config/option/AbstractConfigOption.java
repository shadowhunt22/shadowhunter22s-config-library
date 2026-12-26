//
// Copyright (c) 2026 by ShadowHunter22. All rights reserved.
// See LICENSE file in the project root for details.
//

package dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.option;

import java.lang.reflect.Field;
import java.util.Objects;

import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.ConfigRegistry;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.impl.TranslationUtil;

import net.minecraft.network.chat.Component;

public abstract class AbstractConfigOption<T> {
	private final String definition;
	private final String translationKey;

	private final Object config;
	private final Field field;

	private final T defaultValue;

	public AbstractConfigOption(String definition, Object config, Field field, T defaultValue) {
		this.config = config;
		this.field = field;
		this.defaultValue = defaultValue;

		this.definition = definition;
		this.translationKey = TranslationUtil.translationKey("option", definition, this.getKey());
	}

	public String getDefinition() {
		return this.definition;
	}

	public String getKey() {
		return this.field.getName();
	}

	public String getTranslationKey() {
		return this.translationKey;
	}

	public abstract Component getText();

	@SuppressWarnings("unchecked")
	public T getValue() {
		try {
			return (T) this.field.get(this.config);
		} catch (IllegalAccessException e) {
			throw new RuntimeException(e);
		}
	}

	public void setValue(T value) {
		if (Objects.equals(value, this.getValue())) {
			return;
		}

		try {
			this.field.set(this.config, value);
		} catch (IllegalAccessException e) {
			throw new RuntimeException(e);
		}

		ConfigRegistry.getConfigManager(
				this.config.getClass()
		).hooks.afterChange.invoker().afterChange(this);
	}

	public T getDefaultValue() {
		return this.defaultValue;
	}
}
