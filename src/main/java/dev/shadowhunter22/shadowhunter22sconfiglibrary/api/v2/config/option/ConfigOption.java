//
// Copyright (c) 2026 by ShadowHunter22. All rights reserved.
// See LICENSE file in the project root for details.
//

package dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.option;

import net.minecraft.network.chat.Component;

public interface ConfigOption<T> {
	String getKey();

	String getTranslationKey();

	Component getText();

	T getValue();

	void setValue(Object value);

	T getDefaultValue();
}
