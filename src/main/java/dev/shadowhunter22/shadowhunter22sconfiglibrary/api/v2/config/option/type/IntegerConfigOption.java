//
// Copyright (c) 2026 by ShadowHunter22. All rights reserved.
// See LICENSE file in the project root for details.
//

package dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.option.type;

import java.lang.reflect.Field;

import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.option.NumberConfigOption;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.impl.TranslationUtil;

import net.minecraft.network.chat.Component;

public class IntegerConfigOption extends NumberConfigOption<Integer> {
	public IntegerConfigOption(String definition, Object config, Field field, Integer min, Integer max, Integer defaultValue) {
		super(definition, config, field, min, max, defaultValue);
	}

	@Override
	public Integer converter(double value) {
		return (int) Math.round(value);
	}
}
