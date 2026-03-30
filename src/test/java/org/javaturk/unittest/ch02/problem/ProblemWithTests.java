package org.javaturk.unittest.ch02.problem;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ProblemWithTests {
	
	@BeforeAll
	public static void seUpForClass() {
		System.out.println("==> in setUpForClass()");
	}

	@BeforeEach
	public void seUpForMethod() {
		System.out.println("==> in setUpForMethod()");
	}

	@Test
	public int testMethod1() {
		System.out.println("==> in testMethod1()");
		return 5;
	}
	
	@Test
	public void testMethod2(int i) {
		System.out.println("==> in testMethod2()");
	}
	
	@AfterAll
	public static void tearDownForMethod() {
		System.out.println("==> in tearDownForMethod()");
	}

	@AfterAll
	public static void tearDownForClass() {
		System.out.println("==> in tearDownForClass()");
	}

}
