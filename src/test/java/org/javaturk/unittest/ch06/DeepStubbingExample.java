package org.javaturk.unittest.ch06;

import static org.mockito.Mockito.mock;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.invocation.InvocationOnMock;
import org.mockito.stubbing.Answer;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class DeepStubbingExample {

	@Test
	public void testStubbingDeepStub() {
		A mock = mock(A.class, RETURNS_DEEP_STUBS);
//		A mock = mock(A.class);

		when(mock.getB().getC().getName()).thenReturn("C");

		assertEquals("C", mock.getB().getC().getName());
	}

	class A {
		B b = new B();

		public B getB() {
			return b;
		}
	}

	class B {
		C c = new C();

		public C getC() {
			return c;
		}
	}

	class C {
		String name;
		public String getName() {
			return name;
		}
	}
}
