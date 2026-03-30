package org.javaturk.unittest.ch03.equality;

import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;

import org.javaturk.unittest.ch03.domain.Product;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class AssertSameAndNotSameExample {
	
	private static Product expected, actual;

	@BeforeAll
	public static void setUp() {
		expected = new Product(1, "Chair", 849.99);
		actual = new Product(1, "Chair", 849.49);
	}
	
	@Test
	public void testAssertSame() {
		expected = actual;
		assertSame(expected, actual, "They must point to the same object.");
	}
	
	@Test
	public void testAssertSameForStringConstants() {
		String expectedString = "Java";
		String actualString = "Java";
		assertSame(expectedString, actualString, "They must point to the same object.");
	}
	
	@Test
	public void testAssertSameForStringObjects() {
		String expectedString = new String("Java");
		String actualString = new String("Java");
		assertNotSame(expectedString, actualString, "They must point to the same object.");
	}
	
	@Test
	public void testAssertNotSame() {
		assertNotSame(expected, actual, "They must not point to the same object.");
	}
}
