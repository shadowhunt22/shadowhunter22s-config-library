package dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.migration;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

import org.jetbrains.annotations.ApiStatus;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class ConfigMigration {
	private final List<Consumer<JsonObject>> migrationSteps = new ArrayList<>();

	private final Gson gson = new GsonBuilder().setPrettyPrinting().create();

	// TODO: ADD JAVADOC ON HOW THIS WORKS
	public final ConfigMigration rename(String oldKey, String newKey) {
		this.migrationSteps.add(json -> {
			if (json.has(oldKey) && !json.has(newKey)) {
				json.add(newKey, json.remove(oldKey));
			}
		});

		return this;
	}

	private ConfigMigration replaceValues(String key, Map<String, String> values) {
		this.migrationSteps.add(json -> {
			JsonElement value = json.get(key);

			if (value == null || !value.isJsonPrimitive()) {
				return;
			}

			String newValue = values.get(value.getAsString());

			if (newValue != null) {
				json.addProperty(key, newValue);
			}
		});

		return this;
	}

	// TODO: MIGRATE OLD JAVADOC ON HOW THIS WORKS
	public final ConfigMigration replaceValues(String key, EnumSpecification specification) {
		specification.validate();

		return this.replaceValues(key, specification.pairs());
	}

	// TODO: MIGRATE OLD JAVADOC ON HOW THIS WORKS
	public final <E extends Enum<E>> ConfigMigration replaceValues(String key, Class<E> enumClass, Consumer<EnumSpecification> mapper) {
		EnumSpecification specification = new EnumSpecification(enumClass);
		mapper.accept(specification);

		specification.validate();

		return this.replaceValues(key, specification.pairs());
	}

	@ApiStatus.Internal
	public final void migrate(Path configLocation) {
		if (!configLocation.toFile().exists()) {
			return;
		}

		try {
			JsonObject json = JsonParser.parseString(Files.readString(configLocation)).getAsJsonObject();
			JsonObject original = json.deepCopy();

			for (Consumer<JsonObject> step : this.migrationSteps) {
				step.accept(json);
			}

			if (json.equals(original)) {
				return;
			}

			Path backupConfig = configLocation.resolveSibling(configLocation.getFileName() + ".bak");
			Files.copy(configLocation, backupConfig, StandardCopyOption.REPLACE_EXISTING);

			try (BufferedWriter writer = Files.newBufferedWriter(configLocation)) {
				this.gson.toJson(json, writer);
			} catch (IOException e) {
				throw new RuntimeException(e);
			}
		} catch (IOException e) {
			throw new RuntimeException(e);
		}
	}
}
