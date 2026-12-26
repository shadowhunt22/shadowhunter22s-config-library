//
// Copyright (c) 2026 by ShadowHunter22. All rights reserved.
// See LICENSE file in the project root for details.
//

package dev.shadowhunter22.shadowhunter22sconfiglibrary.impl.gui.category;

import java.util.function.Consumer;

import dev.shadowhunter22.shadowhunter22sconfiglibrary.impl.gui.ConfigOptionsList;

import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.tabs.Tab;
import net.minecraft.client.gui.layouts.Layout;
import net.minecraft.client.gui.layouts.LinearLayout;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.network.chat.Component;

import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Internal
public class CategoryTab implements Tab {
	private final ConfigOptionsList list;
	private final Component title;

	protected final LinearLayout layout = LinearLayout.vertical();

	public CategoryTab(Component title, ConfigOptionsList list) {
		this.title = title;
		this.list = list;
	}

	public ConfigOptionsList getWidget() {
		return this.list;
	}

	public Component getTabTitle() {
		return this.title;
	}

	@Override
	public Component getTabExtraNarration() {
		return Component.empty();
	}

	@Override
	public void visitChildren(Consumer<AbstractWidget> consumer) {
		consumer.accept(this.list);
	}

	@Override
	public void doLayout(ScreenRectangle tabArea) {
	}

	@Override
	public Layout getLayout() {
		return this.layout;
	}
}
