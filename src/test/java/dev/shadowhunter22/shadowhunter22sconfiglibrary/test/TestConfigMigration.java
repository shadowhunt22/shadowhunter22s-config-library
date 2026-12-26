//
// Copyright (c) 2026 by ShadowHunter22. All rights reserved.
// See LICENSE file in the project root for details.
//

package dev.shadowhunter22.shadowhunter22sconfiglibrary.test;

import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.migration.ConfigMigration;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.api.v2.migration.EnumSpecification;
import dev.shadowhunter22.shadowhunter22sconfiglibrary.configs.TestConfig2;

public class TestConfigMigration extends ConfigMigration {
	public TestConfigMigration() {
		EnumSpecification specification = this.specification();

		this
				.rename("floatTest1", "FLOAT_TEST_1")
				.rename("floatTest2", "FLOAT_TEST_2")
				.rename("floatTest3", "FLOAT_TEST_3")
				.rename("doubleTest1", "DOUBLE_TEST_1")

				.rename("test2", "TEST_2")
				.rename("test3", "TEST_3")
				.rename("test4", "TEST_4")
				.rename("test5", "TEST_5")
				.rename("test6", "TEST_6")
				.rename("test7", "TEST_7")
				.rename("test8", "TEST_8")

				.replaceValues("TEST_5", specification)
				.replaceValues("TEST_6", specification)
				.replaceValues("TEST_7", specification)
				.replaceValues("TEST_8", TestConfig2.Location.class, mapper -> { // or through a functional interface
					mapper.add("topLeft", "TopLeft");
					mapper.add("topRight", "TopRight");
					mapper.add("bottomLeft", "BottomLeft");
					mapper.add("bottomRight", "BottomRight");
				});
	}

	private EnumSpecification specification() {
		EnumSpecification specification = new EnumSpecification(TestConfig2.Location.class);

		specification.add("topLeft", "TopLeft");
		specification.add("topRight", "TopRight");
		specification.add("bottomLeft", "BottomLeft");
		specification.add("bottomRight", "BottomRight");

		return specification;
	}
}
