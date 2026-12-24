//
// Copyright (c) 2026 by ShadowHunter22. All rights reserved.
// See LICENSE file in the project root for details.
//

package dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.serializer;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import dev.shadowhunter22.shadowhunter22sconfiglibrary.ShadowHunter22sConfigLibrary;

import org.apache.commons.lang3.SerializationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class DefaultSerializer<T> extends AbstractSerializer<T> {
	private final Gson gson;

	private DefaultSerializer(Path path, Gson gson) {
		super(path);

		this.gson = gson;
	}

	public DefaultSerializer(Path path) {
		this(path, new GsonBuilder().setPrettyPrinting().create());
	}

	@Override
	public void serialize(T config) throws SerializationException {
		this.writeToFile(config);
	}

	@Override
	public T deserialize(Class<T> configClass) throws SerializationException {
		Path configPath = this.path;

		// TODO: FILE SANITIZATION

		if (Files.exists(configPath)) {
			try (BufferedReader fileReader = Files.newBufferedReader(configPath)) {
				T object = this.gson.fromJson(fileReader, configClass);
				fileReader.close();

				return object;
			} catch (IOException e) {
				this.logger().warn("Unable to deserialize config file: {}", configPath);

				throw new SerializationException(e);
			}
		} else {
			T config = this.constructConfig(configClass);

			this.writeToFile(config);

			return config;
		}
	}

	protected void writeToFile(T config) {
		this.createDirectoryIfAbsent();

		try (BufferedWriter fileWriter = Files.newBufferedWriter(this.path)) {
			this.gson.toJson(config, fileWriter);
		} catch (IOException e) {
			this.logger().warn("Unable to serialize config file: {}", this.path);

			throw new SerializationException(e);
		}
	}

	@Override
	protected Logger logger() {
		return LoggerFactory.getLogger(ShadowHunter22sConfigLibrary.MOD_ID + "/v2/DefaultSerializer");
	}
}
