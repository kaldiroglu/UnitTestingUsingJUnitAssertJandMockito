package org.javaturk.unittest.ch02.lifecycle;

import org.junit.jupiter.api.*;

public class TestLifecycle2 {

	@BeforeAll
	public static void setUpForClass() {
		System.out.println("==> in setUpForClass() in TestLifecycle2");
//		return 2;
	}

	@BeforeEach
	public void setUpForMethod() {
		System.out.println("==> in setUpForMethod() in TestLifecycle2");
	}

	@Test
	public void testMethod() {
		System.out.println("==> in testMethod() in TestLifecycle2");
//		return 4;
//		fail();
	}
	
	@AfterEach
	public void tearDownForMethod() {
		System.out.println("==> in tearDownForMethod() in TestLifecycle2");
	}

	@AfterAll
	public static void tearDownForClass() {
		System.out.println("==> in tearDownForClass() in TestLifecycle2");
	}
}
