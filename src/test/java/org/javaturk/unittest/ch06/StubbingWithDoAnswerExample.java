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

public class StubbingWithDoAnswerExample {

	@Test
	public void testStubbingWithAnswer1() {
		class A {
			public void f(int x, int y) {
				System.out.println("Doing something with " + x + " and " + y);
			}
		}

		A mock = mock(A.class);

		mock.f(3, 5);
	}
	
	@Test
	public void testStubbingWithAnswer2() {
		class A {
			public void f(int x, int y) {
				System.out.println("Doing something with " + x + " and " + y);
			}
		}

		A mock = mock(A.class);

		doAnswer(new Answer() {
			public Object answer(InvocationOnMock invocation) {
				Object[] args = invocation.getArguments();
				Object mock = invocation.getMock();
				System.out.println("Called with arguments: " + Arrays.toString(args) + " on mock: " + mock);
				return null;
			}
		}).when(mock).f(anyInt(), anyInt());

		mock.f(3, 5);
	}
}
