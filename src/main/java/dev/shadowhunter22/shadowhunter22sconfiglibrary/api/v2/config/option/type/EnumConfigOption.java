//
// Copyright (c) 2026 by ShadowHunter22. All rights reserved.
// See LICENSE file in the project root for details.
//

package dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.option.type;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;

import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.option.AbstractConfigOption;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.impl.TranslationUtil;

import net.minecraft.network.chat.Component;

public class EnumConfigOption<T extends Enum<T>> extends AbstractConfigOption<T> {
	private final T[] values;

	public EnumConfigOption(String definition, Object config, Field field, T[] values, T defaultValue) {
		super(definition, config, field, defaultValue);

		this.values = values;
	}

	@Override
	public Component getText() {
		return Component.translatable(TranslationUtil.translationKey("option", this.getDefinition(), this.getKey(), String.valueOf(this.getValue())));
	}

	public T[] getValues() {
		return this.values;
	}

	public void cycle() {
		List<T> values = Arrays.stream(this.values).toList();

		int index = values.indexOf(this.getValue());
		T newValue = values.get((index + 1) % values.size());

		this.setValue(newValue);
	}
}
