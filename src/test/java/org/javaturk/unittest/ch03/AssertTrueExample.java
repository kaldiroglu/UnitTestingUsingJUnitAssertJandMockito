package org.javaturk.unittest.ch03;

import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class AssertTrueExample {
	
	@Test
	public void testAssertTrueWithCondition() {
		assertTrue(true);
	}
	
	@Test
	public void testAssertTrueWithConditionAndString() {
		assertTrue(true, "That's true.");
	}
	
	@Test
	public void testAssertTrueWithConditionAndStringSupplier() {
		assertTrue(true, () -> "That's true.");
	}
	
	@Test
	public void testAssertTrueWithBooleanSupplier() {
		assertTrue(() -> true);
	}
	
	@Test
	public void testAssertTrueWithBooleanSupplierAndString() {
		assertTrue(() -> true, "That's definitely true.");
	}

	@Test
	public void testAssertTrueWithBooleanSupplierAndStringSupplier() {
		assertTrue(() -> true, () -> "That's certainly true.");
	}
}
