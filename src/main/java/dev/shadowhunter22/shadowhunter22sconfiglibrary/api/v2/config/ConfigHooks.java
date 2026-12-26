package dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config;

import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.option.AbstractConfigOption;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;

public final class ConfigHooks {
	/**
	 * This method is called after a save operation takes place, usually when an option has been edited by a user.
	 */
	public final Event<AfterSave> afterSave = EventFactory.createArrayBacked(AfterSave.class, (listeners) -> () -> {
		for (AfterSave listener : listeners) {
			listener.afterSave();
		}
	});

	/**
	 * The purpose of the method is to "listen" for a change to a specific config option and then perform an operation.
	 *
	 * <p>Example usage:
	 *
	 * <pre>{@code
	 * @Config(name = "config-class")
	 * public class ConfigClass implements ConfigData {
	 *     public SomeEnum someEnum = SomeEnum.VALUE;
	 *
	 *     @Override
	 *     public <T extends ConfigData> void afterChange(Class<T> config, String key) {
	 *         if (config == ConfigClass.class && key.equals("someEnum")) {
	 *             // code
	 *         }
	 *     }
	 * }
	 * }</pre>
	 *
	 * @param config the config class that is emitting a change
	 * @param key    the name of the field that is being changed
	 */
	public final Event<AfterChange> afterChange = EventFactory.createArrayBacked(AfterChange.class, (listeners) -> (option) -> {
		for (AfterChange listener : listeners) {
			listener.afterChange(option);
		}
	});

	/**
	 * This method is called when a screen extending {@link AbstractConfigScreen}
	 * has been closed.
	 */
	public final Event<AfterScreenClose> afterScreenClose = EventFactory.createArrayBacked(AfterScreenClose.class, (listeners) -> () -> {
		for (AfterScreenClose listener : listeners) {
			listener.afterScreenClose();
		}
	});

	@FunctionalInterface
	public interface AfterSave {
		void afterSave();
	}

	@FunctionalInterface
	public interface AfterChange {
		void afterChange(AbstractConfigOption<?> option);
	}

	@FunctionalInterface
	public interface AfterScreenClose {
		void afterScreenClose();
	}
}
