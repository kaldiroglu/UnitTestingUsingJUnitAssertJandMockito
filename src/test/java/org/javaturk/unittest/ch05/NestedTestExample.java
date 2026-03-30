package org.javaturk.unittest.ch05;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

public class NestedTestExample {
	
	private static String string;
	private LocalDateTime now;
	
	@BeforeAll
	public static void setUpForClass() {
		string = new String("MyString");
	}
	
	@BeforeEach
	public void setUpForMethod() {
		now = LocalDateTime.now();
	}
	
	@Nested
	class NestedTest1{
		@Test
		public void testAssertEquals() {
			assertEquals("MyString", string);
		}
	}
	
	@Test
	public void testNotNull() {
		assertNotNull("Java");
	}
	
	@Nested
	class NestedTest2{
		@Test
		public void testAssertEquals() {
			LocalDateTime rightNow = LocalDateTime.now();
			assertTrue(rightNow.isAfter(now));
		}
	}
}
