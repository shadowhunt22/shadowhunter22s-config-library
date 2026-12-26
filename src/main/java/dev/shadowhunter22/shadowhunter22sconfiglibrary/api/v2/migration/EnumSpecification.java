package dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.migration;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.stream.Stream;

public final class EnumSpecification {
	private final Map<String, String> keyValuePairs = new HashMap<>();
	private final Class<? extends Enum<?>> enumClass;

	public <E extends Enum<E>> EnumSpecification(Class<E> enumClass) {
		if (enumClass == null) {
			throw new IllegalStateException("The value of 'enumClass' cannot be null! Add enum class by calling EnumMapper#enumClass!");
		}

		this.enumClass = enumClass;
	}

	public void add(String key1, String key2) {
		this.keyValuePairs.put(key1, key2);
	}

	public <E extends Enum<E>> void add(String key1, E key2) {
		this.keyValuePairs.put(key1, key2.name());
	}

	public <E extends Enum<E>> void add(E key1, E key2) {
		this.keyValuePairs.put(key1.name(), key2.name());
	}

	void validate() {
		this.keyValuePairs.forEach((key1, key2) -> {
			if (key1.isEmpty()) {
				throw new IllegalStateException("The value of 'key1' cannot be empty!");
			}

			if (key2.isEmpty()) {
				throw new IllegalStateException("The value of 'key2' cannot be empty!");
			}

			Stream<Enum<?>> stream = Arrays.stream(this.enumClass.getEnumConstants());
			boolean constantExists = stream.anyMatch(constant -> constant.name().equals(key2));

			if (!constantExists) {
				throw new NoSuchElementException("Could not find value with '" + key2 + "' in " + this.enumClass.getName());
			}
		});
	}

	Map<String, String> pairs() {
		return this.keyValuePairs;
	}
}
