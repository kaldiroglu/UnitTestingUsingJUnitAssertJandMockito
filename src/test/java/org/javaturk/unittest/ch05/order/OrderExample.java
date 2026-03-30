package org.javaturk.unittest.ch05.order;

import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.MethodOrderer.Alphanumeric;
import org.junit.jupiter.api.MethodOrderer.Random;

//@TestMethodOrder(OrderAnnotation.class)  // Use @Order for this annotation.
//@TestMethodOrder(Alphanumeric.class) // No need to use @Order for this annotation.
//@TestMethodOrder(Random.class) // No need to use @Order for this annotation.
public class OrderExample {

	@Test
	@Order(10)
	public void aTestMethod1() {
		System.out.println("==> in aTestMethod1()");
	}
	
	@Test
	@Order(400)
	public void testMethod2() {
		System.out.println("==> in testMethod2()");
	}
	
	@Test
	@Order(2)
	public void testOtherMethod() {
		System.out.println("==> in testOtherMethod()");
	}
	
	@Test
	@Order(3)
	public void ztestAnotherMethod() {
		System.out.println("==> in ztestAnotherMethod()");
	}
	
	@Test
	@Order(1)
	public void yetAnotherTestMethod() {
		System.out.println("==> in yetAnotherTestMethod()");
	}
}
