package org.javaturk.unittest.ch06;

import static org.mockito.Mockito.mock;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

public class StubbingWithDoNothing {

	@Test
	public void testStubbingDoNothing() {
		class A {
			List<String> list = new ArrayList<>();

			public void add(String s) {
				list.add(s);
			}

			public String get(int index) {
				return list.get(index);
			}
		}

		A mock = mock(A.class);
		doNothing().when(mock).add(anyString());
		when(mock.get(anyInt())).thenReturn("X"); // Replace "X" with anyString()

		mock.add("one");
		System.out.println("Value: " + mock.get(0));
	}
}
