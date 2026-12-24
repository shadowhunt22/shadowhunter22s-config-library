//
// Copyright (c) 2026 by ShadowHunter22. All rights reserved.
// See LICENSE file in the project root for details.
//

package dev.shadowhunter22.shadowhunter22sconfiglibrary.configs;

import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.annotation.Config;

@Config(name = "config-library", file = "test2")
public class TestConfig2 {
	public String TEST_1 = "Test"; // will be ignored

	@Config.Gui.Category
	@Config.Gui.Section
	@Config.Entry.Integer(min = 0, max = 100)
	public int TEST_2 = 3;

	@Config.Entry.Float(min = 0, max = 100)
	public float FLOAT_TEST_1 = 3f;

	@Config.Entry.Float(min = 0, max = 1)
	public float FLOAT_TEST_2 = 0.75f;

	@Config.Entry.Float(min = 0.5f, max = 1f)
	public float FLOAT_TEST_3 = 0.5f;

	@Config.Entry.Double(min = 0.5f, max = 1f)
	public double DOUBLE_TEST_1 = 0.5f;

	public boolean TEST_3 = true;

	Location TEST_4 = Location.TopLeft;

	@Config.Gui.Category
	@Config.Gui.Section
	public boolean TEST_5 = false;

	@Config.Gui.Section
	Location TEST_6 = Location.TopRight;

	Location TEST_7 = Location.BottomLeft;

	Location TEST_8 = Location.TopLeft;

	Location TEST_9 = Location.TopLeft;

	public enum Location {
		TopLeft,
		TopRight,
		BottomLeft,
		BottomRight
	}
}
