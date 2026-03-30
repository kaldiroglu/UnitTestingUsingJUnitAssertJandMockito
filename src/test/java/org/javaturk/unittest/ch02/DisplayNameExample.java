package org.javaturk.unittest.ch02;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("A better name for DisplayNameExample 😇")
public class DisplayNameExample {

	@BeforeAll
	public static void seUpForClass() {
		System.out.println("==> in seUpForClass()");
	}

	@Test
	@DisplayName("A test to check whether the methods works fine 🧐")
	public void testMethod() {
		System.out.println("==> in testMethod()");
	}

	@AfterAll
	public static void tearDownForClass() {
		System.out.println("==> in tearDownForClass()");
	}
}
