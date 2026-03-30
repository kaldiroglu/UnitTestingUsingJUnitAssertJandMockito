package org.javaturk.unittest.ch02.problem;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ProblemWithFixture {
	
	@BeforeAll
	public void seUpForClass() {
		System.out.println("==> in setUpForClass()");
	}
	
	@BeforeAll
	public static void seUpForClass2() {
		System.out.println("==> in setUpForClass2()");
	}

	@BeforeEach
	public void seUpForMethod() {
		System.out.println("==> in setUpForMethod()");
	}

	@Test
	public void testMethod() {
		System.out.println("==> in testMethod()");
	}
	
	@AfterEach
	public void tearDownForMethod() {
		System.out.println("==> in tearDownForMethod()");
	}
	
	@AfterEach
	public void tearDownForMethod2() {
		System.out.println("==> in tearDownForMethod2()");
	}

	@AfterAll
	public static void tearDownForClass() {
		System.out.println("==> in tearDownForClass()");
	}
	
	@AfterAll
	public static void tearDownForClass2() {
		System.out.println("==> in tearDownForClass2()");
	}
}
