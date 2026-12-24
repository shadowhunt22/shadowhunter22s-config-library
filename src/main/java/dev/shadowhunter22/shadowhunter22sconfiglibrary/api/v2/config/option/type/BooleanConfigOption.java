//
// Copyright (c) 2026 by ShadowHunter22. All rights reserved.
// See LICENSE file in the project root for details.
//

package dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.option.type;

import java.lang.reflect.Field;

import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.option.ConfigOption;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.impl.TranslationUtil;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;

public class BooleanConfigOption<T extends Boolean> extends ConfigOption<T> {
	private final Component enabled, disabled;

	public BooleanConfigOption(String definition, Object config, Field field, T defaultValue) {
		super(definition, config, field, defaultValue);

		this.enabled = Component.translatable("option.shadowhunter22s-config-library.enabled");
		this.disabled = Component.translatable("option.shadowhunter22s-config-library.disabled");
	}

	@Override
	public Component getText() {
		return this.getValue().booleanValue() ? Component.literal(this.enabled.getString()).withStyle(ChatFormatting.GREEN) : Component.literal(this.disabled.getString()).withStyle(ChatFormatting.RED);
	}
}
