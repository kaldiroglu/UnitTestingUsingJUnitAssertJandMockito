package org.javaturk.unittest.ch02;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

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
