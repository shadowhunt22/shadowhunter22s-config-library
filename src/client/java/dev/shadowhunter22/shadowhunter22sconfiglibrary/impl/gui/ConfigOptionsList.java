package dev.shadowhunter22.shadowhunter22sconfiglibrary.impl.gui;

import java.util.ArrayList;
import java.util.List;

import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.ConfigManager;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.option.ConfigOption;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.option.NumberConfigOption;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.option.type.BooleanConfigOption;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.option.type.DoubleConfigOption;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.option.type.EnumConfigOption;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.option.type.FloatConfigOption;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.option.type.IntegerConfigOption;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.impl.gui.widget.entry.BooleanEntry;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.impl.gui.widget.entry.EnumEntry;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.impl.gui.widget.entry.SliderEntry;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.ContainerObjectSelectionList;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.narration.NarratableEntry;

import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Internal
public class ConfigOptionsList extends ContainerObjectSelectionList<ConfigOptionsList.Entry> {
	public ConfigOptionsList(Minecraft minecraft, int width, int height, int y) {
		super(minecraft, width, height - y, y, 27);
	}

	public void add(ConfigOptionsList.Entry entry) {
		this.addEntry(entry);
	}

	public void addOption(ConfigManager<?> manager, ConfigOption<?> option) {
		ConfigOptionsList.Entry entry = switch(option) {
			case BooleanConfigOption booleanConfigOption -> new BooleanEntry(manager, booleanConfigOption);
			case NumberConfigOption<? extends Number> numberConfigOption -> new SliderEntry<>(manager, numberConfigOption);
			case EnumConfigOption<?> enumConfigOption -> new EnumEntry<>(manager, enumConfigOption);
			default -> throw new IllegalStateException("Unexpected value: " + option);
		};

		this.addEntry(entry);
	}

	@Override
	public int getRowWidth() {
		return this.width - 10;
	}

	@Override
	protected int scrollBarX() {
		return this.width - 10;
	}

	@Override
	protected void extractListBackground(GuiGraphicsExtractor graphics) {
	}

	@Override
	protected void extractListSeparators(GuiGraphicsExtractor graphics) {
	}

	public static abstract class Entry extends ContainerObjectSelectionList.Entry<Entry> {
		private final List<AbstractWidget> widgets = new ArrayList<>();

		protected <T extends AbstractWidget> T addWidget(T widget) {
			this.widgets.add(widget);
			return widget;
		}

		@Override
		public List<? extends NarratableEntry> narratables() {
			return this.widgets;
		}

		@Override
		public void extractContent(GuiGraphicsExtractor graphics, boolean hovered) {
			for (AbstractWidget widget : this.widgets) {
				widget.setY(this.getContentY());
				widget.extractRenderState(graphics);
			}
		}

		@Override
		public List<? extends GuiEventListener> children() {
			return this.widgets;
		}
	}
}
