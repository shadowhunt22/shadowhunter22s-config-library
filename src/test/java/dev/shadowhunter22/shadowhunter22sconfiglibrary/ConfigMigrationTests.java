package dev.shadowhunter22.shadowhunter22sconfiglibrary;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.annotation.Config;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.configs.TestConfig2;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.test.TestConfigMigration;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class ConfigMigrationTests {
	@Test
	void testTestConfig2Migration(@TempDir Path directory) throws IOException {
		this.setupMigrationFile(directory);

		new TestConfigMigration().migrate(directory.resolve(this.getFileName()));

		JsonObject json = this.readConfigFile(directory);

		Assertions.assertNotNull(json);

		Assertions.assertTrue(json.has("FLOAT_TEST_1"));
		Assertions.assertTrue(json.has("FLOAT_TEST_2"));
		Assertions.assertTrue(json.has("FLOAT_TEST_3"));

		Assertions.assertTrue(json.has("DOUBLE_TEST_1"));

		Assertions.assertTrue(json.has("TEST_2"));
		Assertions.assertTrue(json.has("TEST_3"));
		Assertions.assertTrue(json.has("TEST_4"));

		Assertions.assertTrue(json.has("TEST_5"));
		Assertions.assertTrue(json.has("TEST_6"));
		Assertions.assertTrue(json.has("TEST_7"));
	}

	@Test
	void testEnumMigration(@TempDir Path directory) throws IOException {
		this.setupMigrationFile(directory);

		new TestConfigMigration().migrate(directory.resolve(this.getFileName()));

		JsonObject json = this.readConfigFile(directory);

		Assertions.assertNotNull(json);

		Assertions.assertEquals("TopLeft", json.get("TEST_5").getAsString());
		Assertions.assertEquals("TopRight", json.get("TEST_6").getAsString());
		Assertions.assertEquals("BottomLeft", json.get("TEST_7").getAsString());
		Assertions.assertEquals("BottomRight", json.get("TEST_8").getAsString());
	}

	private void setupMigrationFile(@TempDir Path directory) {
		String jsonString = """
				{
				"test2": 3,
				"floatTest1": 3.0,
				"floatTest2": 0.75,
				"floatTest3": 0.5,
				"doubleTest1": 0.5,
				"test3": true,
				"test4": false,
				"test5": "topLeft",
				"test6": "topRight",
				"test7": "bottomLeft",
				"test8": "bottomRight"
				}""";

		try {
			Files.writeString(directory.resolve(this.getFileName()), jsonString);
		} catch (IOException e) {
			throw new RuntimeException(e);
		}
	}

	private JsonObject readConfigFile(Path directory) throws IOException {
		BufferedReader reader = Files.newBufferedReader(directory.resolve(this.getFileName()));

		return JsonParser.parseReader(reader).getAsJsonObject();
	}

	private String getFileName() {
		Config definition = TestConfig2.class.getAnnotation(Config.class);

		return definition.file().isEmpty() ? "options.json" : definition.file();
	}
}
