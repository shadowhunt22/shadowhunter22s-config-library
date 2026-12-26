//
// Copyright (c) 2026 by ShadowHunter22. All rights reserved.
// See LICENSE file in the project root for details.
//

package dev.shadowhunter22.shadowhunter22sconfiglibrary.impl.gui.widget.entry;

import java.util.List;

import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.ConfigManager;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.option.AbstractConfigOption;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.option.type.EnumConfigOption;

import net.minecraft.client.gui.components.AbstractButton;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.Button;

import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Internal
public class EnumEntry<E extends Enum<E>> extends ConfigOptionEntry<E> {
	public EnumEntry(ConfigManager<?> manager, AbstractConfigOption<E> option) {
		super(manager, option);
	}

	@Override
	protected List<AbstractWidget> buildButtonWidgets() {
		AbstractButton button = Button.builder(this.option.getText(), _ -> {
			((EnumConfigOption<E>) this.option).cycle();

			this.update();
		}).bounds(this.getWidth() - 151, 0, 105, 20).build();

		return List.of(
				button
		);
	}
}
