package org.javaturk.unittest.ch02.lifecycle;


import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

@ExtendWith(CallbackExample.class)
public class TestLifecycle3 {

	@BeforeAll
	public static void seUpForClass() {
		System.out.println("==> in seUpForClass() in TestLifecycle3");
	}
	
	@BeforeEach
	public void seUpForMethod() {
		System.out.println("==> in seUpForMethod() in TestLifecycle3");
	}

	@Test
	public void testMethod1() {
//		fail("Not implemented yet.");
		System.out.println("==> in testMethod1() in TestLifecycle3");
	}
	
	@Test
	public void testMethod2() {
		System.out.println("==> in testMethod2() in TestLifecycle3");
	}
	
	@Test
	public void testMethod3() {
		System.out.println("==> in testMethod3() in TestLifecycle3");
	}
	
	@AfterEach
	public void tearDownForMethod() {
		System.out.println("==> in tearDownForMethod() in TestLifecycle3");
	}

	@AfterAll
	public static void tearDownForClass() {
		System.out.println("==> in tearDownForClass() in TestLifecycle3");
	}
}
