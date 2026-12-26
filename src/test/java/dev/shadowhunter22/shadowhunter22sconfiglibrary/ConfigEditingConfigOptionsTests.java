package dev.shadowhunter22.shadowhunter22sconfiglibrary;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;

import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.annotation.Config;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.ConfigManager;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.ConfigRegistry;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.option.type.BooleanConfigOption;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.option.type.DoubleConfigOption;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.option.type.EnumConfigOption;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.option.type.FloatConfigOption;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.option.type.IntegerConfigOption;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.schema.ConfigSchema;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.configs.TestConfig;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.configs.TestConfig2;

import net.fabricmc.loader.api.FabricLoader;

import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInfo;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;

public class ConfigEditingConfigOptionsTests {
	@Test
	@WithConfig(value = TestConfig.class)
	void testBooleanOption() {
		ConfigManager<TestConfig> manager = ConfigRegistry.getConfigManager(TestConfig.class);
		ConfigSchema schema = manager.getSchema();

		ConfigSchema.Category category = schema.categories().getFirst();
		ConfigSchema.Section section = category.sections().getLast();
		BooleanConfigOption option = (BooleanConfigOption) section.options().getFirst();

		try {
			Assertions.assertFalse(option.getDefaultValue());

			Assertions.assertFalse(option.getValue());

			option.setValue(true);
			manager.save();

			JsonElement element = this.readConfigValue(TestConfig.class, "test4");

			Assertions.assertNotNull(element);
			Assertions.assertTrue(element.getAsBoolean());
			Assertions.assertFalse(option.getDefaultValue());
		} catch (IOException e) {
			throw new RuntimeException(e);
		} finally {
			option.setValue(option.getDefaultValue());
			manager.save();
		}
	}

	@Test
	@WithConfig(value = TestConfig2.class)
	void testDoubleOption() {
		ConfigManager<TestConfig2> manager = ConfigRegistry.getConfigManager(TestConfig2.class);
		ConfigSchema schema = manager.getSchema();

		ConfigSchema.Category category = schema.categories().getFirst();
		ConfigSchema.Section section = category.sections().getFirst();
		DoubleConfigOption option = (DoubleConfigOption) section.options().get(4);

		try {
			Assertions.assertEquals(0.5d, option.getDefaultValue());
			Assertions.assertEquals(0.5d, option.getValue());

			option.setValue(0.755d);
			manager.save();

			JsonElement element = this.readConfigValue(TestConfig2.class, "DOUBLE_TEST_1");

			Assertions.assertNotNull(element);
			Assertions.assertEquals(0.755d, element.getAsDouble());
			Assertions.assertEquals(0.5d, option.getDefaultValue());
		} catch (IOException e) {
			throw new RuntimeException(e);
		} finally {
			option.setValue(option.getDefaultValue());
			manager.save();
		}
	}

	@Test
	@WithConfig(value = TestConfig2.class)
	void testFloatOption() {
		ConfigManager<TestConfig2> manager = ConfigRegistry.getConfigManager(TestConfig2.class);
		ConfigSchema schema = manager.getSchema();

		ConfigSchema.Category category = schema.categories().getFirst();
		ConfigSchema.Section section = category.sections().getFirst();
		FloatConfigOption option = (FloatConfigOption) section.options().get(1);

		try {
			Assertions.assertEquals(3f, option.getDefaultValue());
			Assertions.assertEquals(3f, option.getValue());

			option.setValue(75.343f);
			manager.save();

			JsonElement element = this.readConfigValue(TestConfig2.class, "FLOAT_TEST_1");

			Assertions.assertNotNull(element);
			Assertions.assertEquals(75.343f, element.getAsFloat());
			Assertions.assertEquals(3f, option.getDefaultValue());
		} catch (IOException e) {
			throw new RuntimeException(e);
		} finally {
			option.setValue(option.getDefaultValue());
			manager.save();
		}
	}

	@Test
	@WithConfig(value = TestConfig2.class)
	void testEnumOption() {
		ConfigManager<TestConfig2> manager = ConfigRegistry.getConfigManager(TestConfig2.class);
		ConfigSchema schema = manager.getSchema();

		ConfigSchema.Category category = schema.categories().getLast();
		ConfigSchema.Section section = category.sections().getLast();

		@SuppressWarnings("unchecked")
		EnumConfigOption<TestConfig2.Location> option = (EnumConfigOption<TestConfig2.Location>) section.options().getFirst();

		TestConfig2.Location[] values = TestConfig2.Location.values();

		try {
			Assertions.assertEquals(TestConfig2.Location.TopLeft, option.getDefaultValue());
			Assertions.assertEquals(TestConfig2.Location.TopLeft, option.getValue());

			for (int i = 1; i < values.length; i++) {
				option.cycle();
				manager.save();

				JsonElement element = this.readConfigValue(TestConfig2.class, "TEST_6");

				Assertions.assertNotNull(element);
				Assertions.assertEquals(values[i], TestConfig2.Location.valueOf(element.getAsString()));
				Assertions.assertEquals(TestConfig2.Location.TopLeft, option.getDefaultValue());
			}
		} catch (IOException e) {
			throw new RuntimeException(e);
		} finally {
			option.setValue(option.getDefaultValue());
			manager.save();
		}
	}

	@Test
	@WithConfig(value = TestConfig.class)
	void testIntegerOption() {
		ConfigManager<TestConfig> manager = ConfigRegistry.getConfigManager(TestConfig.class);
		ConfigSchema schema = manager.getSchema();

		ConfigSchema.Category category = schema.categories().getFirst();
		ConfigSchema.Section section = category.sections().getFirst();
		IntegerConfigOption option = (IntegerConfigOption) section.options().getFirst();

		try {
			Assertions.assertEquals(3, option.getDefaultValue());
			Assertions.assertEquals(3, option.getValue());

			option.setValue(88);
			manager.save();

			JsonElement element = this.readConfigValue(TestConfig.class, "test2");

			Assertions.assertNotNull(element);
			Assertions.assertEquals(88, element.getAsInt());
			Assertions.assertEquals(3, option.getDefaultValue());
		} catch (IOException e) {
			throw new RuntimeException(e);
		} finally {
			option.setValue(option.getDefaultValue());
			manager.save();
		}
	}

	@BeforeEach
	@AfterEach
	void cleanUpTest(TestInfo info) throws IOException {
		Optional<WithConfig> method = info.getTestMethod()
				.map(m -> m.getAnnotation(WithConfig.class));

		if (method.isEmpty()) {
			throw new IllegalStateException();
		}

		Class<?> clazz = method.get().value();

		Config definition = clazz.getAnnotation(Config.class);

		Path configFile = FabricLoader.getInstance().getConfigDir()
				.resolve(definition.name())
				.resolve(definition.file() + ".json");

		Files.deleteIfExists(configFile);

		if (!ConfigRegistry.isRegistered(clazz)) {
			ConfigRegistry.register(clazz);
		}

		ConfigRegistry.getConfigManager(clazz).save();
	}

	@Nullable JsonElement readConfigValue(Class<?> config, String key) throws IOException {
		Config definition = config.getAnnotation(Config.class);

		Path configFile = FabricLoader.getInstance().getConfigDir()
				.resolve(definition.name())
				.resolve(definition.file() + ".json");

		try (BufferedReader reader = Files.newBufferedReader(configFile)) {
			JsonElement element = JsonParser.parseReader(reader);

			return element.getAsJsonObject().get(key);
		}
	}
}

