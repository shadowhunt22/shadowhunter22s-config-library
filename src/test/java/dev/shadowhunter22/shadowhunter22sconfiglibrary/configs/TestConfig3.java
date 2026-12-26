//
// Copyright (c) 2026 by ShadowHunter22. All rights reserved.
// See LICENSE file in the project root for details.
//

package dev.shadowhunter22.shadowhunter22sconfiglibrary.configs;

import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.annotation.Config;

@Config(name = "config-library", file = "test3")
public class TestConfig3 {
	public boolean TEST_1 = true;

	@Config.Gui.Category
	public boolean TEST_2 = false;

	@Config.Gui.Category
	public boolean TEST_3 = false;
}
