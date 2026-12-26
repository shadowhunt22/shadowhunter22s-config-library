//
// Copyright (c) 2026 by ShadowHunter22. All rights reserved.
// See LICENSE file in the project root for details.
//

package dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config;

import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;

import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.migration.ConfigMigration;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.serializer.AbstractSerializer;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.serializer.DefaultSerializer;

import org.jspecify.annotations.Nullable;

/**
 * This class is used to register configs. To register a config, call {@link ConfigRegistry#register(Class)},
 * passing in the config class as a parameter.
 *
 * <p>This class also provides helper methods to retrieve information about a given config, such as, determining whether a config
 * was registered, getting a config's manager, getting a config's screen provider, a config's definition, or if any of a config class' fields
 * have certain annotations.
 */
public class ConfigRegistry {
	private static final Map<Class<?>, ConfigManager<?>> CONFIGS = new HashMap<>();

	/**
	 * Given a class containing config information, register a config file and return a
	 * {@link ConfigManager} to get the config class and other relevant information.
	 *
	 * @param configClass the class to serialize to JSON. If this value is null, a {@link NullPointerException} is
	 *                    thrown.
	 * @return a config manager that gives access to the config and all of its fields.
	 */
	public static <T> ConfigManager<T> register(Class<T> configClass) {
		return register(configClass, null, DefaultSerializer::new);
	}

	/**
	 * Given a class containing config information, register a config file and return a
	 * {@link ConfigManager} to get the config class and other relevant information.
	 *
	 * @param configClass the class to serialize to JSON. If this value is null, a {@link NullPointerException} is
	 *                    thrown.
	 * @param configMigration a migration instance to migrate an old mod config to a new one. If this value is null, a {@link NullPointerException} is
	 *                        thrown.
	 * @return a config manager that gives access to the config and all of its fields.
	 */
	public static <T> ConfigManager<T> register(Class<T> configClass, ConfigMigration configMigration) {
		Objects.requireNonNull(configMigration);

		return register(configClass, configMigration, DefaultSerializer::new);
	}

	/**
	 * Given a class containing config information, register a config file and return a
	 * {@link ConfigManager} to get the config class and other relevant information.
	 *
	 * @param configClass the class to serialize to JSON. If this value is null, a {@link NullPointerException} is
	 *                    thrown.
	 * @param serializer a custom serializer used to serialize and deserialize the configClass.
	 *                   If this value is null, a {@link NullPointerException} is thrown.
	 * @return a config manager that gives access to the config and all of its fields.
	 */
	public static <T> ConfigManager<T> register(Class<T> configClass, Function<Path, AbstractSerializer<T>> serializer) {
		return register(configClass, null, serializer);
	}

	/**
	 * Given a class containing config information, register a config file and return a
	 * {@link ConfigManager} to get the config class and other relevant information.
	 *
	 * @param configClass the class to serialize to JSON. If this value is null, a {@link NullPointerException} is
	 *                    thrown.
	 * @param configMigration a migration instance to migrate an old mod config to a new one.
	 * @param serializer a custom serializer used to serialize and deserialize the configClass.
	 *                   If this value is null, a {@link NullPointerException} is thrown.
	 * @return a config manager that gives access to the config and all of its fields.
	 */
	public static <T> ConfigManager<T> register(Class<T> configClass, @Nullable ConfigMigration configMigration, Function<Path, AbstractSerializer<T>> serializer) {
		Objects.requireNonNull(configClass);
		Objects.requireNonNull(serializer);

		if (ConfigRegistry.isRegistered(configClass)) {
			throw new RuntimeException(String.format("Config '%s' already registered", configClass));
		}

		ConfigManager<T> manager = new ConfigManager<>(configClass, configMigration, serializer);
		CONFIGS.put(configClass, manager);

		return manager;
	}

	public static boolean isRegistered(Class<?> configClass) {
		return CONFIGS.containsKey(configClass);
	}

	@SuppressWarnings("unchecked")
	public static <T> ConfigManager<T> getConfigManager(Class<T> configClass) {
		if (!ConfigRegistry.isRegistered(configClass)) {
			throw new RuntimeException(String.format("Could not find config file '%s'. Was it registered?", configClass));
		}

		return (ConfigManager<T>) CONFIGS.get(configClass);
	}
}
