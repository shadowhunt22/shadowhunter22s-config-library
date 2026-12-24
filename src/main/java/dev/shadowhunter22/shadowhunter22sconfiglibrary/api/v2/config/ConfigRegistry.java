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

import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.serializer.AbstractSerializer;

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
	 * @return a config manager that gives access to the config and all of its fields
	 */
	public static <T> ConfigManager<T> register(Class<T> configClass) {
		Objects.requireNonNull(configClass);

		if (ConfigRegistry.isRegistered(configClass)) {
			throw new RuntimeException(String.format("Config '%s' already registered", configClass));
		}

		ConfigManager<T> manager = new ConfigManager<>(configClass);
		CONFIGS.put(configClass, manager);

		return manager;
	}

	/**
	 * Given a class containing config information, register a config file and return a
	 * {@link ConfigManager} to get the config class and other relevant information.
	 *
	 * @param configClass the class to serialize to JSON. If this value is null, a {@link NullPointerException} is
	 *                    thrown.
	 * @param serializer a custom serializer used to serialize and deserialize the configClass.
	 *                   If this value is null, a {@link NullPointerException} is thrown.
	 * @return a config manager that gives access to the config and all of its fields
	 */
	public static <T> ConfigManager<T> register(Class<T> configClass, Function<Path, AbstractSerializer<T>> serializer) {
		Objects.requireNonNull(configClass);
		Objects.requireNonNull(serializer);

		if (ConfigRegistry.isRegistered(configClass)) {
			throw new RuntimeException(String.format("Config '%s' already registered", configClass));
		}

		ConfigManager<T> manager = new ConfigManager<>(configClass, serializer);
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
