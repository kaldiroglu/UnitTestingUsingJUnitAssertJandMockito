package org.javaturk.unittest.ch05.runner;

import org.junit.jupiter.api.Test;

//@ExtendWith(SpringPlatform.class)
class ExtendWithExample {

	@Test
	void testMethod1() {
		System.out.println("==> in testMethod1()");
	}
	
	@Test
	void testMethod2() {
		System.out.println("==> in testMethod2()");
	}
	
	@Test
	void testMethod3() {
		System.out.println("==> in testMethod3()");
	}
}
