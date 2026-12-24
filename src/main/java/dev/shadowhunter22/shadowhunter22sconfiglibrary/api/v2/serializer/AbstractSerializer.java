//
// Copyright (c) 2026 by ShadowHunter22. All rights reserved.
// See LICENSE file in the project root for details.
//

package dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.serializer;

import java.io.IOException;
import java.lang.reflect.Constructor;
import java.nio.file.Files;
import java.nio.file.Path;

import org.apache.commons.lang3.SerializationException;
import org.slf4j.Logger;

public abstract class AbstractSerializer<T> {
	protected final Path path;

	public AbstractSerializer(Path path) {
		this.path = path;
	}

	protected void createDirectoryIfAbsent() {
		Path directory = this.path.getParent();

		if (!Files.exists(directory)) {
			this.logger().info("Unable to find a config file for {}.  Creating...", directory.getFileName());

			try {
				Files.createDirectories(this.path.getParent());
			} catch (IOException e) {
				throw new RuntimeException(e);
			}
		}
	}

	protected T constructConfig(Class<T> configClass) {
		try {
			Constructor<T> constructor = configClass.getDeclaredConstructor();
			constructor.setAccessible(true);

			return constructor.newInstance();
		} catch (ReflectiveOperationException e) {
			throw new RuntimeException(e);
		}
	}

	public abstract void serialize(T config) throws SerializationException;

	public abstract T deserialize(Class<T> configClass) throws SerializationException;

	protected abstract Logger logger();
}
