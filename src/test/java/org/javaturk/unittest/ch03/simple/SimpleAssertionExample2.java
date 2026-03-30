package org.javaturk.unittest.ch03.simple;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.Test;

public class SimpleAssertionExample2 {
	
	@Test
	public void testFail() {
		fail();
	}
	
	@Test
	public void testAssertTrue() {
		assertTrue(true);
	}
	
	@Test
	public void testAssertFalse() {
		assertFalse(false);
	}
	
	@Test
	public void testAssertNull() {
		assertNull(null);
	}
	
	@Test
	public void testAssertNotNull() {
		assertNotNull(new Object());
	}
}
