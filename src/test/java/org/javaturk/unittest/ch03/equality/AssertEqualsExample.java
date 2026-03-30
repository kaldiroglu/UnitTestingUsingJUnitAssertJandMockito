package org.javaturk.unittest.ch03.equality;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.javaturk.unittest.ch03.domain.Product;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class AssertEqualsExample {

	private static Product expected, actual;

	@BeforeAll
	public static void setUp() {
		expected = new Product(11, "Chair", 849.99);
		actual = new Product(11, "Chair", 849.49);
	}

	@Test
	public void testAssertEqualsWithPrimitiveInts() {
		assertEquals(1, 1);
	}

	@Test
	public void testAssertEqualsWithPrimitiveIntsWithString() {
		assertEquals(1, 1, "They must be equal.");
	}

	@Test
	public void testAssertEqualsWithPrimitiveIntsWithStringProvider() {
		assertEquals(1, 1, () -> "They must definitely be equal.");
	}
	
	@Test
	public void testAssertEqualsWithPrimitiveDoubles() {
		assertEquals(1, 1.0);
	}

	@Test
	public void testAssertEqualsWithPrimitiveDoublesWithString() {
		assertEquals(1, 1.0, "They must be equal.");
	}

	@Test
	public void testAssertEqualsWithPrimitiveDoublesWithStringProvider() {
		assertEquals(1, 1.0, () -> "They must definitely be equal.");
	}

	@Test
	public void testAssertEqualsWithObjects() {
		assertEquals(expected, actual);
	}

	@Test
	public void testAssertEqualsWithObjectsWithString() {
		assertEquals(expected, actual, "Products must be equal.");
	}

	@Test
	public void testAssertEqualsWithObjectsWithStringProvider() {
		assertEquals(expected, actual, () -> "Products must definitely be equal.");
	}
}
