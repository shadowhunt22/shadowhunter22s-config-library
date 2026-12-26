package dev.shadowhunter22.shadowhunter22sconfiglibrary;

import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.ConfigManager;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.schema.ConfigClassParser;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.schema.ConfigSchema;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.configs.TestConfig;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.configs.TestConfig2;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.configs.TestConfig3;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ConfigClassParserTests {
	@Test
	void testParsingTestConfig() {
		ConfigManager<TestConfig> manager = new ConfigManager<>(TestConfig.class);

		ConfigSchema schema = ConfigClassParser.parse(TestConfig.class, manager);

		Assertions.assertNotNull(schema);
		Assertions.assertEquals(1, schema.categories().size());
		Assertions.assertEquals("test2", schema.categories().getFirst().id());
		Assertions.assertEquals(0, schema.categories().getFirst().options().size());

		Assertions.assertEquals(2, schema.categories().getFirst().sections().size());
		Assertions.assertEquals("test2", schema.categories().getFirst().sections().getFirst().id());
		Assertions.assertEquals(2, schema.categories().getFirst().sections().getFirst().options().size());

		Assertions.assertEquals("test4", schema.categories().getFirst().sections().getLast().id());
		Assertions.assertEquals(4, schema.categories().getFirst().sections().getLast().options().size());
	}

	@Test
	void testParsingTestConfig2() {
		ConfigManager<TestConfig2> manager = new ConfigManager<>(TestConfig2.class);

		ConfigSchema schema = ConfigClassParser.parse(TestConfig2.class, manager);

		Assertions.assertNotNull(schema);
		Assertions.assertEquals(2, schema.categories().size());

		// Category 1

		ConfigSchema.Category firstCategory = schema.categories().getFirst();

		Assertions.assertEquals("TEST_2", firstCategory.id());
		Assertions.assertEquals(0, firstCategory.options().size());

		Assertions.assertEquals(1, firstCategory.sections().size());
		Assertions.assertEquals("TEST_2", firstCategory.sections().getFirst().id());
		Assertions.assertEquals(7, firstCategory.sections().getFirst().options().size());

		// Category 2

		ConfigSchema.Category secondCategory = schema.categories().getLast();

		Assertions.assertEquals("TEST_5", secondCategory.id());
		Assertions.assertEquals(0, secondCategory.options().size());
		Assertions.assertEquals(2, secondCategory.sections().size());

		ConfigSchema.Section firstSection = secondCategory.sections().getFirst();

		Assertions.assertEquals("TEST_5", firstSection.id());
		Assertions.assertEquals(1, firstSection.options().size());

		ConfigSchema.Section secondSection = secondCategory.sections().getLast();

		Assertions.assertEquals("TEST_6", secondSection.id());
		Assertions.assertEquals(4, secondSection.options().size());
	}

	@Test
	void testParsingTestConfig3() {
		ConfigManager<TestConfig3> manager = new ConfigManager<>(TestConfig3.class);

		ConfigSchema schema = ConfigClassParser.parse(TestConfig3.class, manager);

		Assertions.assertNotNull(schema);
		Assertions.assertEquals(3, schema.categories().size());

		// Category 1

		ConfigSchema.Category firstCategory = schema.categories().getFirst();

		Assertions.assertEquals("TEST_1", firstCategory.id());
		Assertions.assertEquals(1, firstCategory.options().size());

		// Category 2

		ConfigSchema.Category secondCategory = schema.categories().get(1);

		Assertions.assertEquals("TEST_2", secondCategory.id());
		Assertions.assertEquals(1, secondCategory.options().size());

		// Category 3

		ConfigSchema.Category thirdCategory = schema.categories().getLast();

		Assertions.assertEquals("TEST_3", thirdCategory.id());
		Assertions.assertEquals(1, thirdCategory.options().size());
	}
}
