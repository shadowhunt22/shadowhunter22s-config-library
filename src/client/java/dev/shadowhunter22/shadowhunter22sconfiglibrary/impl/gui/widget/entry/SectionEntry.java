//
// Copyright (c) 2026 by ShadowHunter22. All rights reserved.
// See LICENSE file in the project root for details.
//

package dev.shadowhunter22.shadowhunter22sconfiglibrary.impl.gui.widget.entry;

import java.util.HashSet;
import java.util.Set;

import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.ConfigManager;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.schema.ConfigSchema;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.impl.TranslationUtil;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.impl.gui.ConfigOptionsList;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.impl.gui.widget.AbstractButtonWidget;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;

import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Internal
public class SectionEntry extends ConfigOptionsList.Entry {
	private static final Set<ConfigSchema.Section> COLLAPSED_SECTIONS = new HashSet<>();

	private final ConfigSchema.Section section;

	private final SectionButton button;

	public SectionEntry(ConfigOptionsList list, ConfigManager<?> manager, ConfigSchema.Section section) {
		this.section = section;

		this.button = new SectionButton(
			this.getWidth() - 45,
			20,
			this.getText(manager.getDefinition().name()),
				(_) -> {
					if (!COLLAPSED_SECTIONS.remove(section)) {
						COLLAPSED_SECTIONS.add(section);
					}

					list.refresh();
				}
		);

		this.addWidget(this.button);
	}

	public boolean isCollapsed() {
		return COLLAPSED_SECTIONS.contains(this.section);
	}

	protected Component getText(String configDefinition) {
		String text = TranslationUtil.translationKey("text", configDefinition, this.section.id(), "@Section");

		return Component.translatable(text);
	}

	@Override
	public void extractContent(GuiGraphicsExtractor graphics, boolean hovered) {
		this.button.setX(this.getContentX() + 15);
		this.button.setWidth(this.getContentRight() - 38);

		super.extractContent(graphics, hovered);
	}

	static class SectionButton extends AbstractButtonWidget {
		SectionButton(int width, int height, Component text, PressAction action) {
			super(width, height, text, action);

			this.setMessage(text);
		}

		@Override
		protected void extractContents(GuiGraphicsExtractor graphics) {
			graphics.text(
					Minecraft.getInstance().font,
					this.getMessage(),
					this.getX(),
					this.getY() + (this.getHeight() - 8) / 2,
					0xFFFFFFFF
			);
		}
	}
}
