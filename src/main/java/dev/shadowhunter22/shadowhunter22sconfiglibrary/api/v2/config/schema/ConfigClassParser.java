package dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.schema;

import java.lang.reflect.Field;
import java.util.ArrayList;

import dev.shadowhunter22.shadowhunter22sconfiglibrary.ShadowHunter22sConfigLibrary;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.annotation.Config;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.ConfigManager;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.option.ConfigOption;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.option.type.BooleanConfigOption;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.option.type.DoubleConfigOption;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.option.type.EnumConfigOption;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.option.type.FloatConfigOption;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.option.type.IntegerConfigOption;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class ConfigClassParser {
	private static final Logger LOGGER = LoggerFactory.getLogger(ShadowHunter22sConfigLibrary.MOD_ID + "/ConfigSchemaReader");

	private ConfigClassParser() {}

	public static <T> ConfigSchema parse(Class<T> configClass, ConfigManager<T> configManager) {
		T config = configManager.getConfig();
		T defaultConfig = configManager.getSerializer().constructConfig(configClass);

		ConfigClassParser.Builder builder = new ConfigClassParser.Builder();

		try {
			for (Field field : configClass.getDeclaredFields()) {
				field.setAccessible(true);

				String key = field.getName();

				if (field.isAnnotationPresent(Config.Gui.Category.class)) {
					builder.addCategory(key);
				}

				if (field.isAnnotationPresent(Config.Gui.Section.class)) {
					builder.addSection(key);
				}

				if (field.getType() == Integer.TYPE) {
					builder.addOption(createIntegerOption(configClass, config, defaultConfig, field));
				}

				if (field.getType() == Float.TYPE) {
					builder.addOption(createFloatOption(configClass, config, defaultConfig, field));
				}

				if (field.getType() == Double.TYPE) {
					builder.addOption(createDoubleOption(configClass, config, defaultConfig, field));
				}

				if (field.getType() == Boolean.TYPE) {
					builder.addOption(createBooleanOption(configClass, config, defaultConfig, field));
				}

				if (field.getType().isEnum()) {
					builder.addOption(createEnumOption(configClass, config, defaultConfig, field));
				}
			}
		} catch (IllegalAccessException e) {
			LOGGER.error("Unable to create populate options for '{}' config.", configClass.getDeclaredAnnotation(Config.class).name());
			LOGGER.error("{}", e.getMessage());
		}

		return builder.build();
	}

	private static class Builder {
		private final ConfigSchema schema;

		public Builder() {
			this.schema = new ConfigSchema(new ArrayList<>());
		}

		protected void addCategory(String id) {
			this.schema.categories().add(new ConfigSchema.Category(id, new ArrayList<>(), new ArrayList<>()));
		}

		protected void addSection(String id) {
			if (this.schema.categories().isEmpty()) {
				this.addCategory(id);
			}

			this.schema.categories().getLast().sections().add(new ConfigSchema.Section(id, new ArrayList<>()));
		}

		protected <T> void addOption(ConfigOption<T> configOption) {
			if (this.schema.categories().isEmpty()) {
				this.addCategory(configOption.getKey());
			}

			if (this.schema.categories().getLast().sections().isEmpty()) {
				this.schema.categories().getLast().options().add(configOption);
			} else {
				this.schema.categories().getLast().sections().getLast().options().add(configOption);
			}
		}

		protected ConfigSchema build() {
			return this.schema;
		}
	}

	private static <T> BooleanConfigOption<Boolean> createBooleanOption(Class<T> configClass, T config, T defaultConfig, Field field) throws IllegalAccessException {
		String key = field.getName();
		boolean value = field.getBoolean(config);
		boolean defaultValue = field.getBoolean(defaultConfig);

		return new BooleanConfigOption<>(
				configClass.getDeclaredAnnotation(Config.class).name(),
				key,
				value,
				defaultValue
		);
	}

	private static <T> IntegerConfigOption<Integer> createIntegerOption(Class<T> configClass, T config, T defaultConfig, Field field) throws IllegalAccessException {
		String key = field.getName();

		int value = field.getInt(config);
		int defaultValue = field.getInt(defaultConfig);

		int min, max;

		try {
			min = field.getDeclaredAnnotation(Config.Entry.Integer.class).min();
			max = field.getDeclaredAnnotation(Config.Entry.Integer.class).max();
		} catch (Exception e) {
			LOGGER.error("Unable to get minimum and maximum values for '{}' field because the '{}' annotation was not present.", field.getName(), Config.Entry.Integer.class.getName());

			throw new NullPointerException(
					String.format(
							"Unable to get minimum and maximum values for '%s' field because the '%s' annotation was not present.",
							field.getName(),
							Config.Entry.Integer.class.getName()
					)
			);
		}

		return new IntegerConfigOption<>(
				configClass.getDeclaredAnnotation(Config.class).name(),
				key,
				min,
				max,
				value,
				defaultValue
		);
	}

	private static <T> FloatConfigOption<Float> createFloatOption(Class<T> configClass, T config, T defaultConfig, Field field) throws IllegalAccessException {
		String key = field.getName();

		float value = field.getFloat(config);
		float defaultValue = field.getFloat(defaultConfig);

		float min, max;

		try {
			min = field.getDeclaredAnnotation(Config.Entry.Float.class).min();
			max = field.getDeclaredAnnotation(Config.Entry.Float.class).max();
		} catch (Exception e) {
			LOGGER.error("Unable to get minimum and maximum values for '{}' field because the '{}' annotation was not present.", field.getName(), Config.Entry.Float.class.getName());

			throw new NullPointerException(
					String.format(
							"Unable to get minimum and maximum values for '%s' field because the '%s' annotation was not present.",
							field.getName(),
							Config.Entry.Float.class.getName()
					)
			);
		}

		return new FloatConfigOption<>(
				configClass.getDeclaredAnnotation(Config.class).name(),
				key,
				min,
				max,
				value,
				defaultValue
		);
	}

	private static <T> DoubleConfigOption<Double> createDoubleOption(Class<T> configClass, T config, T defaultConfig, Field field) throws IllegalAccessException {
		String key = field.getName();

		double value = field.getDouble(config);
		double defaultValue = field.getDouble(defaultConfig);

		double min, max;

		try {
			min = field.getDeclaredAnnotation(Config.Entry.Double.class).min();
			max = field.getDeclaredAnnotation(Config.Entry.Double.class).max();
		} catch (Exception e) {
			LOGGER.error("Unable to get minimum and maximum values for '{}' field because the '{}' annotation was not present.", field.getName(), Config.Entry.Float.class.getName());

			throw new NullPointerException(
					String.format(
							"Unable to get minimum and maximum values for '%s' field because the '%s' annotation was not present.",
							field.getName(),
							Config.Entry.Double.class.getName()
					)
			);
		}


		return new DoubleConfigOption<>(
				configClass.getDeclaredAnnotation(Config.class).name(),
				key,
				min,
				max,
				value,
				defaultValue
		);
	}

	@SuppressWarnings("unchecked")
	private static <T, E extends Enum<E>> ConfigOption<?> createEnumOption(Class<T> configClass, T config, T defaultConfig, Field field) throws IllegalAccessException {
		String key = field.getName();
		E[] values = ((Enum<E>) field.get(defaultConfig)).getDeclaringClass().getEnumConstants();
		E value = (E) field.get(config);
		E defaultValue = (E) field.get(defaultConfig);

		return new EnumConfigOption<>(
				configClass.getDeclaredAnnotation(Config.class).name(),
				key,
				values,
				value,
				defaultValue
		);
	}
}
