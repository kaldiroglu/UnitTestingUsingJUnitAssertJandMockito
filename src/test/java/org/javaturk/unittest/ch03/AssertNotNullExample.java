package org.javaturk.unittest.ch03;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;

public class AssertNotNullExample {
	
	@Test
	public void testAssertNotNull() {
		assertNotNull(new String());
	}
	
	@Test // Why don't we see the String message?
	public void testAssertNotNullWithString() {
		assertNotNull(new String(), "It must not be null.");
	}
	
	@Test
	public void testAssertNotNullWithStringSupplier() {
		assertNotNull(new String(), () -> "It must definitely not be null.");
	}
}
