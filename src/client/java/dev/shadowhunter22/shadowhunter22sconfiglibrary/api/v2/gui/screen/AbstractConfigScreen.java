package dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.gui.screen;

import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.ConfigManager;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.impl.TranslationUtil;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public abstract class AbstractConfigScreen extends Screen {
	protected final ConfigManager<?> manager;
	private final Screen parent;

	protected AbstractConfigScreen(ConfigManager<?> manager, Screen parent) {
		super(Component.translatable(TranslationUtil.translationKey("screen.title", manager.getDefinition().name())));

		this.manager = manager;
		this.parent = parent;
	}

	protected abstract void init();

	@Override
	public void onClose() {
		this.minecraft.gui.setScreen(this.parent);
	}
}
