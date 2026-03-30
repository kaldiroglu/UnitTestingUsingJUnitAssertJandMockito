package org.javaturk.unittest.ch03;

import static org.junit.jupiter.api.Assertions.assertFalse;
import org.junit.jupiter.api.Test;

public class AssertFalseExample {
	
	@Test
	public void testAssertFalseWithCondition() {
		assertFalse(false);
	}
	
	@Test
	public void testAssertFalseWithConditionAndString() {
		assertFalse(false, "That must be false.");
	}
	
	@Test
	public void testAssertFalseWithConditionAndStringSupplier() {
		assertFalse(false, () -> "That must definitely be false.");
	}
	
	@Test
	public void testAssertFalseWithBooleanSupplier() {
		assertFalse(() -> false);
	}
	
	@Test
	public void testAssertFalseWithBooleanSupplierAndString() {
		assertFalse(() -> false, "That must obviously be false.");
	}

	@Test
	public void testAssertFalseWithBooleanSupplierAndStringSupplier() {
		assertFalse(() -> false, () -> "That must certainly be false.");
	}
}
