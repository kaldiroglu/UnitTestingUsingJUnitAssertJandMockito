package org.javaturk.unittest.ch02.lifecycle;


import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class TestLifecycle1 {
	
	@BeforeAll
	public static void seUpForClass() {
		System.out.println("==> in seUpForClass() in TestLifecycle1");
	}
	
	@Test
	public void testMethod() {
//		fail("Just failing :)");
		System.out.println("==> in testMethod() in TestLifecycle1");
	}
	
	@AfterAll
	public static void tearDownForClass() {
		System.out.println("==> in tearDownForClass() in TestLifecycle1");
	}
}
