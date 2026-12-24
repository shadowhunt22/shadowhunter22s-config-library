package dev.shadowhunter22.shadowhunter22sconfiglibrary.impl.gui.widget.entry;

import java.util.ArrayList;
import java.util.List;

import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.ConfigManager;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.option.ConfigOption;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.impl.gui.ConfigOptionsList;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.impl.gui.widget.AbstractButtonWidget;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.impl.gui.widget.ResetButtonWidget;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractButton;
import net.minecraft.client.gui.components.AbstractStringWidget;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.network.chat.Component;

import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Internal
public abstract class ConfigOptionEntry<T> extends ConfigOptionsList.Entry {
	protected final Minecraft minecraft = Minecraft.getInstance();

	protected final ConfigManager<?> manager;
	protected final ConfigOption<T> option;

	private final AbstractStringWidget label;
	protected final List<AbstractWidget> buttons;
	private final AbstractButton resetButton;

	public ConfigOptionEntry(ConfigManager<?> manager, ConfigOption<T> option) {
		this.manager = manager;
		this.option = option;

		this.label = this.buildLabelWidget();
		this.buttons = this.buildButtonWidgets();
		this.resetButton = this.buildResetButtonWidget();

		this.addWidget(this.label);

		for (AbstractWidget button : this.buttons) {
			this.addWidget(button);
		}

		this.addWidget(this.resetButton);
	}

	protected abstract List<AbstractWidget> buildButtonWidgets();

	protected AbstractStringWidget buildLabelWidget() {
		return new StringWidget(250, 20, this.translatableText(this.option.getTranslationKey()), this.minecraft.font);
	}

	protected AbstractButtonWidget buildResetButtonWidget() {
		return ResetButtonWidget.builder(this.option, button -> {
			this.option.setValue(this.option.getDefaultValue());
			this.update();
		}).dimensions(this.getWidth() - 45, 0, 20, 20).build();
	}

	public void update() {
		// TODO: SAVE CONFIG AND UPDATE CONFIG CLASS FIELDS

		for (AbstractWidget button : this.buttons) {
			if (button != null) {
				button.setMessage(this.option.getText());
			}
		}

		if (this.resetButton != null) {
			this.resetButton.active = this.option.getValue() != this.option.getDefaultValue();
		}
	}

	@Override
	public void extractContent(GuiGraphicsExtractor graphics, boolean hovered) {
		this.label.setX(this.getContentX() + 15);

		int x = this.getContentRight() - 38;
		this.resetButton.setX(x);

		for (AbstractWidget button : this.buttons) {
			x -= button.getWidth() + 3;

			button.setX(x);
		}

		super.extractContent(graphics, hovered);
	}

	protected Component translatableText(String text) {
		return Component.translatable(text).withStyle(ChatFormatting.GRAY);
	}
}
