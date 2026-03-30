package org.javaturk.unittest.ch03.equality;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.javaturk.unittest.ch03.domain.Product;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class AssertEqualsWithDeltaExample {

	private static Product expected, actual;

	@BeforeAll
	public static void setUp() {
		expected = new Product(1, "Chair", 849.99);
		actual = new Product(1, "Chair", 849.49);
	}
	
	@Test
	public void testAssertEqualsWithPrimitiveFloatsByDelta() {
		assertEquals(1, 1.1, 0.11); // Try with 0.1 delta
	}
	
	@Test
	public void testAssertEqualsWithPrimitiveDoublesByDelta1() {
		assertEquals(1, 1.1, 0.2);
	}
	
	@Test
	public void testAssertEqualsWithPrimitiveDoublesByDelta2() {
		assertEquals(expected.getPrice(), actual.getPrice(), 0.5);
	}
}
