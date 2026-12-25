package dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config;

import java.nio.file.Path;
import java.util.function.Function;

import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.annotation.Config;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.schema.ConfigSchema;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.schema.ConfigClassParser;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.serializer.AbstractSerializer;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.serializer.DefaultSerializer;

import net.fabricmc.loader.api.FabricLoader;

public class ConfigManager<T> {
	private final T config;
	private final ConfigSchema schema;
	private final Config definition;

	private final AbstractSerializer<T> serializer;

	public final ConfigHooks hooks =  new ConfigHooks();

	public ConfigManager(Class<T> configClass, Function<Path, AbstractSerializer<T>> serializer) {
		if (!configClass.isAnnotationPresent(Config.class)) {
			throw new IllegalArgumentException(String.format("%s is missing @Config!", configClass.getName()));
		}

		this.definition = configClass.getAnnotation(Config.class);
		this.serializer = serializer.apply(resolvePath(this.definition));
		this.config = this.load(configClass);
		this.schema = ConfigClassParser.parse(configClass, this);
	}

	public ConfigManager(Class<T> configClass) {
		this(configClass, DefaultSerializer::new);
	}

	public void save() {
		this.serializer.serialize(this.config);

		this.hooks.afterSave.invoker().afterSave();
	}

	private T load(Class<T> configClass) {
		return this.serializer.deserialize(configClass);
	}

	public T getConfig() {
		return this.config;
	}

	public ConfigSchema getSchema() {
		return this.schema;
	}

	public Config getDefinition() {
		return this.definition;
	}

	public AbstractSerializer<T> getSerializer() {
		return this.serializer;
	}

	private static Path resolvePath(Config definition) {
		String file = definition.file().isEmpty() ? "options" : definition.file();

		return FabricLoader.getInstance().getConfigDir()
				.resolve(definition.name())
				.resolve(file + "." + "json");
	}
}
