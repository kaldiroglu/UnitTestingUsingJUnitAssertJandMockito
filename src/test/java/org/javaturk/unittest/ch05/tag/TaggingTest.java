package org.javaturk.unittest.ch05.tag;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("Production")
public class TaggingTest {

	@Test
	@Tag("tax")
	public void testMethod1() {
		System.out.println("==> in testMethod1()");
	}

	@Test
	@Tag("import")
	public void testMethod2() {
		System.out.println("==> in testMethod2()");
	}
}
