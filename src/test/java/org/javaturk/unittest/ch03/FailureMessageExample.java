package org.javaturk.unittest.ch03;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.javaturk.unittest.ch03.domain.Product;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class FailureMessageExample {
	
	private static Product expected, actual;

	@BeforeAll
	public static void setUp() {
		expected = new Product(1, "Chair", 849.99);
		actual = new Product(11, "Chair", 849.49);
	}
	
	@Test
	public void testAssertEqualsWithObjectsWithString() {
		assertEquals(expected, actual, "Products must be equal.");
	}

}
