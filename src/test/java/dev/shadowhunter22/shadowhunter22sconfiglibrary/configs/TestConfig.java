//
// Copyright (c) 2026 by ShadowHunter22. All rights reserved.
// See LICENSE file in the project root for details.
//

package dev.shadowhunter22.shadowhunter22sconfiglibrary.configs;

import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.annotation.Config;

@Config(name = "config-library", file = "test")
public class TestConfig {
	public String test1 = "Test";

	@Config.Gui.Section
	@Config.Entry.Integer(min = 0, max = 100)
	public int test2 = 3;

	public boolean test3 = true;

	@Config.Gui.Section
	public boolean test4 = false;

	Location test5 = Location.topLeft;

	Location test6 = Location.topRight;

	Location test7 = Location.bottomLeft;

	public enum Location {
		topLeft,
		topRight,
		bottomLeft,
		bottomRight
	}
}
