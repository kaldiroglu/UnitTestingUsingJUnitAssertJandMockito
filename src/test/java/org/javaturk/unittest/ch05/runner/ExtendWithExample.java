package org.javaturk.unittest.ch05.runner;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.platform.runner.JUnitPlatform;
import org.junit.runner.RunWith;

//@ExtendWith(SpringPlatform.class)
public class ExtendWithExample {

	@Test
	public void testMethod1() {
		System.out.println("==> in testMethod1()");
	}
	
	@Test
	public void testMethod2() {
		System.out.println("==> in testMethod2()");
	}
	
	@Test
	public void testMethod3() {
		System.out.println("==> in testMethod3()");
	}
}