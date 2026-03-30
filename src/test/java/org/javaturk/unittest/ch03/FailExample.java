package org.javaturk.unittest.ch03;

import static org.junit.jupiter.api.Assertions.fail;

import org.javaturk.unittest.ch03.domain.MyException;
import org.junit.jupiter.api.Test;

public class FailExample {
	
	@Test
	public void testFail() {
		fail();
	}
	
	@Test
	public void testFailWithStringArg() {
		fail("This is a failure.");
	}
	
	@Test
	public void testFailWithThrowable() {
		fail(new MyException("A problem occurred."));
	}
	
	@Test
	public void testFailWithStringAndThrowable() {
		fail("This is a failure.", new MyException("Another problem occurred."));
	}
	
	@Test
	public void testFailWithSupplier() {
		fail(() -> "This is a clear failure.");
	}	
}
