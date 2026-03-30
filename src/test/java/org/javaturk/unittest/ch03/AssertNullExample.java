package org.javaturk.unittest.ch03;

import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

public class AssertNullExample {
	
	@Test
	public void testAssertNull() {
		assertNull(null);
	}
	
	@Test // Why don't we see the String message?
	public void testAssertNullWithString() {
		assertNull(null, "It must be null.");
	}
	
	@Test
	public void testAssertNullWithStringSupplier() {
		assertNull(null, () -> "It must definitely be null.");
	}
}
