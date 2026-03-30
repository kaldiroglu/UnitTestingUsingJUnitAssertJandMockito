package org.javaturk.unittest.ch06;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

/**
 * https://javadoc.io/static/org.mockito/mockito-core/3.3.0/org/mockito/InjectMocks.html 
 * @author akin
 *
 */
public class InjectMocksExample {

	@InjectMocks
	private A a;

	@Mock
	B b;

	@Mock
	C c;

	@Mock
	D d;

	@BeforeEach
	public void setUp() {
		MockitoAnnotations.openMocks(this);
	}

	@Test
	public void testInjectB() {
		assertNotNull(a.getB());
	}

	@Test
	public void testInjectC() {
		assertNotNull(a.getC());
	}

	@Test
	public void testInjectD() {
		assertNotNull(a.getD());
	}
}

class A {
	private B b; // Field injection
	private C c; // Constructor injection
	private D d; // Property injection

	public A() {
		System.out.println("in A()");
	}

//	// Constructor injection
//	public A(C c) {
//		System.out.println("in A(C c)");
//		this.c = c;
//	}

	// Property injection
//	public void setD(D d) {
//		System.out.println("in setD()");
//		this.d = d;
//	}

	public B getB() {
		return b;
	}

	public C getC() {
		return c;
	}

	public D getD() {
		return d;
	}
}

class B {

}

class C {

}

class D {

}