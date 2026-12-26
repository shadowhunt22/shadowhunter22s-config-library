package dev.shadowhunter22.shadowhunter22sconfiglibrary;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.ConfigManager;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.ConfigRegistry;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.option.AbstractConfigOption;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.option.type.BooleanConfigOption;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.option.type.DoubleConfigOption;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.option.type.EnumConfigOption;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.option.type.FloatConfigOption;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.option.type.IntegerConfigOption;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.schema.ConfigSchema;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.configs.TestConfig2;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ConfigHooksTests {
	@Test
	void testConfigSavedHook() {
		ConfigManager<TestConfig2> manager = ConfigRegistry.getConfigManager(TestConfig2.class);

		AtomicBoolean triggered = new AtomicBoolean(false);

		manager.hooks.afterSave.register(() -> triggered.set(true));
		manager.save();

		Assertions.assertTimeoutPreemptively(Duration.ofSeconds(1), () -> {
			while (!triggered.get()) {
				Thread.sleep(10);
			}
		});
	}

	@Test
	@SuppressWarnings("unchecked")
	void testConfigOptionChangeHook() {
		ConfigManager<TestConfig2> manager = ConfigRegistry.getConfigManager(TestConfig2.class);

		AtomicInteger triggered = new AtomicInteger(0);

		manager.hooks.afterChange.register((_) -> triggered.addAndGet(1));

		List<AbstractConfigOption<?>> options = new ArrayList<>();

		for (ConfigSchema.Category category : manager.getSchema().categories()) {
			for (ConfigSchema.Section section : category.sections()) {
				options.addAll(section.options());
			}
		}

		for (AbstractConfigOption<?> option : options) {
			switch (option) {
				case BooleanConfigOption booleanConfigOption -> booleanConfigOption.setValue(true);
				case DoubleConfigOption doubleConfigOption -> doubleConfigOption.setValue(1d);
				case EnumConfigOption<?> enumConfigOption -> ((EnumConfigOption<TestConfig2.Location>) enumConfigOption).setValue(TestConfig2.Location.TopLeft);
				case FloatConfigOption floatConfigOption -> floatConfigOption.setValue(100f);
				case IntegerConfigOption integerConfigOption -> integerConfigOption.setValue(100);
				default -> throw new IllegalStateException("Unexpected value: " + option);
			}
		}

		Assertions.assertTimeoutPreemptively(Duration.ofSeconds(1), () -> {
			while (triggered.get() != 10) {
				Thread.sleep(10);
			}
		});
	}

	@BeforeEach
	void ensureConfigRegistered() {
		if (!ConfigRegistry.isRegistered(TestConfig2.class)) {
			ConfigRegistry.register(TestConfig2.class);
		}
	}
}
