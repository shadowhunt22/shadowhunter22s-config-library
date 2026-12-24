package dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.gui.screen;

import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.ConfigManager;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.schema.ConfigSchema;

import net.minecraft.client.gui.screens.Screen;

public class ConfigScreen extends AbstractConfigScreen {
	public ConfigScreen(ConfigManager<?> manager, Screen parent) {
		super(manager, parent);
	}

	@Override
	protected void init() {
		ConfigSchema schema = this.manager.getSchema();

		if (schema.categories().size() > 1) {
			this.addTabWidget();
		} else {
			this.addRenderableWidget(this.createCategory(schema.categories().getFirst()));
		}
	}
}
