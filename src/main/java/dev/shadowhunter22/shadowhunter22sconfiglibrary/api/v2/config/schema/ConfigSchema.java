package dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.schema;

import java.util.List;

import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.option.AbstractConfigOption;

public record ConfigSchema(List<Category> categories) {
	public record Category(String id, List<AbstractConfigOption<?>> options, List<Section> sections) { }
	public record Section(String id, List<AbstractConfigOption<?>> options) { }
}
