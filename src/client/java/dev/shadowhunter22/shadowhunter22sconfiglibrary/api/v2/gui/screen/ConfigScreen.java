package dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.gui.screen;

import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.ConfigManager;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.option.ConfigOption;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.option.type.BooleanConfigOption;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.schema.ConfigSchema;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.impl.gui.ConfigOptionsList;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.impl.gui.widget.entry.BooleanEntry;

import net.minecraft.client.gui.screens.Screen;

public class ConfigScreen extends AbstractConfigScreen {
	public ConfigScreen(ConfigManager<?> manager, Screen parent) {
		super(manager, parent);
	}

	@Override
	protected void init() {
		ConfigSchema schema = this.manager.getSchema();

		// for (ConfigSchema.Category category : schema.categories()) {
		// 	this.createCategory(category);
		// }

		this.addRenderableWidget(this.createCategory(schema.categories().getFirst()));
	}

	private ConfigOptionsList createCategory(ConfigSchema.Category category) {
		ConfigOptionsList list = new ConfigOptionsList(this.minecraft, this.width, this.height, 54);

		for (ConfigOption<?> option : category.options()) {
			this.addOption(list, option);
		}

		for (ConfigSchema.Section section : category.sections()) {
			for (ConfigOption<?> option : section.options()) {
				this.addOption(list, option);
			}
		}

		return list;
	}

	private void addOption(ConfigOptionsList list, ConfigOption<?> option) {
		ConfigOptionsList.Entry entry = switch(option) {
			case BooleanConfigOption<?> booleanConfigOption -> new BooleanEntry(this.manager, (BooleanConfigOption<Boolean>) booleanConfigOption);
			default -> null;
		};

		if (entry != null) {
			list.add(entry);
		}
	}
}
