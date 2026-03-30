package org.javaturk.unittest.ch06;


import org.junit.jupiter.api.Test;
import org.mockito.InOrder;

import static org.mockito.Mockito.*;


public class StubbingConsequtiveCallsExample {

	@Test
	public void testConsecutive1() {
		class A {
			public String f(String s) {
				return "x";
			}
		}

		A mock = mock(A.class);
		when(mock.f("some arg")).thenReturn("1").thenReturn("2").thenThrow(new RuntimeException());

		// First call: prints 1
		System.out.println(mock.f("some arg"));

		// Second call: prints 2
		System.out.println(mock.f("some arg"));

		// Third call: throws runtime exception:
//		System.out.println(mock.f("some arg"));
	}

	@Test
	public void testConsecutive2() {
		class A {
			public String f(String s) {
				return "x";
			}
		}

		A mock = mock(A.class);
		when(mock.f("some arg")).thenReturn("one", "two", "three").thenThrow(new RuntimeException());

		System.out.println(mock.f("some arg"));
		System.out.println(mock.f("some arg"));
		System.out.println(mock.f("some arg"));
//		System.out.println(mock.f("some arg"));
	}
}
