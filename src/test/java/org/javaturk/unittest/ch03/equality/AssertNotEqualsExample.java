package org.javaturk.unittest.ch03.equality;

import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.javaturk.unittest.ch03.domain.Product;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class AssertNotEqualsExample {

	private static Product unexpected, actual;

	@BeforeAll
	public static void setUp() {
		unexpected = new Product(1, "Chair", 849.99);
		actual = new Product(2, "Sofa", 1249.49);
	}

	@Test
	public void testAssertNotEquals() {
		assertNotEquals(1, 12);
	}

	@Test
	public void testAssertEqualsWithString() {
		assertNotEquals(1, 12, "They must not be equal.");
	}

	@Test
	public void testAssertEqualsWithStringProvider() {
		assertNotEquals(1, 12, () -> "They must definitely not be equal.");
	}

	@Test
	public void testAssertNotEqualsWithObjects() {
		assertNotEquals(unexpected, actual);
	}

	@Test
	public void testAssertNotEqualsWithObjectsWithString() {
		assertNotEquals(unexpected, actual, "Products must not be equal.");
	}

	@Test
	public void testAssertNotEqualsWithObjectsWithStringProvider() {
		assertNotEquals(unexpected, actual, () -> "Products must definitely not be equal.");
	}
}
