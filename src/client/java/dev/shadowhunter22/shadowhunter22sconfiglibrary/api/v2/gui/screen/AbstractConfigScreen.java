package dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.gui.screen;

import java.util.List;

import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.ConfigManager;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.option.AbstractConfigOption;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.config.schema.ConfigSchema;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.impl.TranslationUtil;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.impl.gui.ConfigOptionsList;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.impl.gui.category.CategoryTab;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.tabs.MenuTabBar;
import net.minecraft.client.gui.components.tabs.Tab;
import net.minecraft.client.gui.components.tabs.TabManager;
import net.minecraft.client.gui.components.tabs.TabNavigationBar;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.util.CommonColors;

import org.apache.commons.compress.utils.Lists;

public abstract class AbstractConfigScreen extends Screen {
	// TODO: MAKE THE CONFIG SCREEN BUILDABLE WITH HELPER METHODS

	protected final ConfigManager<?> manager;
	private final Screen parent;

	protected boolean renderingCategories = false;

	protected AbstractConfigScreen(ConfigManager<?> manager, Screen parent) {
		super(Component.translatable(TranslationUtil.translationKey("screen.title", manager.getDefinition().name())));

		this.manager = manager;
		this.parent = parent;
	}

	protected abstract void init();

	@Override
	public void extractRenderState(GuiGraphicsExtractor graphics) {
		super.extractRenderState(graphics);

		graphics.text(this.font, this.title, this.width / 2 - (this.font.width(this.title) / 2), this.renderingCategories ? 37 : 10, CommonColors.WHITE, true);
	}

	protected ConfigOptionsList createCategory(ConfigSchema.Category category) {
		ConfigOptionsList list = new ConfigOptionsList(this.minecraft, this.width, this.height, 54);

		for (AbstractConfigOption<?> option : category.options()) {
			list.addOption(this.manager, option);
		}

		for (ConfigSchema.Section section : category.sections()) {
			list.addSection(this.manager, section);

			for (AbstractConfigOption<?> option : section.options()) {
				list.addOption(this.manager, option);
			}
		}

		list.refresh();

		return list;
	}

	@Override
	public void onClose() {
		this.manager.hooks.afterScreenClose.invoker().afterScreenClose();

		this.minecraft.gui.setScreen(this.parent);
	}

	protected Tab[] getTabs() {
		List<Tab> tabs = Lists.newArrayList();

		for (ConfigSchema.Category category : this.manager.getSchema().categories()) {
			tabs.add(
					new CategoryTab(
							Component.translatable(
									TranslationUtil.translationKey(
										"text",
										this.manager.getDefinition().name(),
										category.id(),
										"@Category"
									)
							),
							this.createCategory(category)
					)
			);
		}

		return tabs.toArray(new Tab[0]);
	}

	/**
	 * Builds, initializes, selects the first tab, and adds a {@link TabNavigationBar} as a drawable child.  If only one category has been created,
	 * then only a singular {@link ConfigOptionsList} will be added and not a {@link TabNavigationBar}.
	 */
	public void addTabWidget() {
		Tab[] tabs = this.getTabs();

		if (tabs.length == 0) {
			return;
		}

		if (tabs.length == 1) {
			CategoryTab tab = ((CategoryTab) tabs[0]);

			this.addRenderableWidget(tab.getWidget());
		} else {
			TabManager tabManager = new TabManager(this::addRenderableWidget, this::removeWidget);

			MenuTabBar.Builder builder = MenuTabBar.builder(tabManager, this.width);

			for (Tab tab : tabs) {
				Component title;

				if (tab instanceof CategoryTab categoryTab) {
					title = categoryTab.getTabTitle();
				} else {
					title = Component.literal("Unknown");
				}

				builder.addTab(title, tab);
			}

			TabNavigationBar widget = builder.build();

			this.addRenderableWidget(widget);

			widget.selectTab(0, false);
			widget.arrangeElements(this.width);

			this.renderingCategories = true;
		}
	}
}
