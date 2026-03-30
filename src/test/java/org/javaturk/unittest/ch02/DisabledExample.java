package org.javaturk.unittest.ch02;

import org.junit.jupiter.api.*;

//@Disabled
public class DisabledExample {
	
	@BeforeAll
	public static void seUpForClass() {
		System.out.println("==> in seUpForClass()");
	}
	
	@BeforeEach
	public void seUpForMethod() {
		System.out.println("==> in seUpForMethod()");
	}
	
	@Test
	public void testMethodA() {
		System.out.println("==> in testMethodA()");
	}
	
	@Test
	@Disabled
	public void testMethodB() {
		System.out.println("==> in testMethodB()");
	}
	
	@AfterAll
	public static void tearDownForClass() {
		System.out.println("==> in tearDownForClass()");
	}
}
