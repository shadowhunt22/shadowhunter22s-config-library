//
// Copyright (c) 2026 by ShadowHunter22. All rights reserved.
// See LICENSE file in the project root for details.
//

package dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.option.type;

import java.lang.reflect.Field;

import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.option.NumberConfigOption;

public class DoubleConfigOption extends NumberConfigOption<Double> {
	public DoubleConfigOption(String definition, Object config, Field field, Double min, Double max, Double defaultValue) {
		super(definition, config, field, min, max, defaultValue);
	}

	@Override
	public Double converter(double value) {
		return Math.round(value * 100.0) / 100.0;
	}
}
