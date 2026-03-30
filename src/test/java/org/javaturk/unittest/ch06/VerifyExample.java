package org.javaturk.unittest.ch06;

import static org.mockito.Mockito.atLeast;
import static org.mockito.Mockito.atLeastOnce;
import static org.mockito.Mockito.atMost;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.inOrder;
import static org.mockito.Mockito.*;

import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.util.LinkedList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.mockito.InOrder;

public class VerifyExample {
	
	@Test
	public void testVerify1() throws IOException {
		OutputStream mock = mock(OutputStream.class);
		OutputStreamWriter osw = new OutputStreamWriter(mock);
		osw.close();
		verify(mock).close();
	}
	
	@Test
	public void testVerify2() {
		List<String> mockedList = mock(List.class);
		mockedList.add("one");
		mockedList.clear();

		verify(mockedList).add("one");
		verify(mockedList).clear();
//		verify(mockedList).add("second"); // Does not verify
	}

	@Test
	public void testVerify3() {
		// You can mock concrete classes, not just interfaces
		LinkedList mockedList = mock(LinkedList.class);

		// stubbing
		when(mockedList.get(0)).thenReturn("first");
		when(mockedList.get(1)).thenThrow(new RuntimeException());

		// following prints "first"
		System.out.println(mockedList.get(0));

		// following throws runtime exception
//		System.out.println(mockedList.get(1));

		// following prints "null" because get(999) was not stubbed
		System.out.println(mockedList.get(999));

		// Although it is possible to verify a stubbed invocation, usually it's just
		// redundant
		// If your code cares what get(0) returns, then something else breaks (often
		// even before verify() gets executed).
		// If your code doesn't care what get(0) returns, then it should not be stubbed.
		verify(mockedList).get(0);
	}

	@Test
	public void testVerify4() {
		LinkedList<String> mockedList = mock(LinkedList.class);
		
		// stubbing using built-in anyInt() argument matcher
		when(mockedList.get(anyInt())).thenReturn("element");

		// stubbing using custom matcher (let's say isValid() returns your own matcher
		// implementation):
		when(mockedList.contains(anyInt())).thenReturn(true);

		// following prints "element"
		System.out.println(mockedList.get(999));

		// you can also verify using an argument matcher
		verify(mockedList).get(anyInt());

		mockedList.add("123456");
		// argument matchers can also be written as Java 8 Lambdas
		verify(mockedList).add(argThat(someString -> someString.length() > 5));
	}
	
	@Test
	public void testVerify5() {
		LinkedList<String> mockedList = mock(LinkedList.class);
		
		 //using mock
		 mockedList.add("once");

		 mockedList.add("twice");
		 mockedList.add("twice");

		 mockedList.add("three times");
		 mockedList.add("three times");
		 mockedList.add("three times");

		 //following two verifications work exactly the same - times(1) is used by default
		 verify(mockedList).add("once");
		 verify(mockedList, times(1)).add("once");

		 //exact number of invocations verification
		 verify(mockedList, times(2)).add("twice");
		 verify(mockedList, times(3)).add("three times");

		 //verification using never(). never() is an alias to times(0)
		 verify(mockedList, never()).add("never happened");

		 //verification using atLeast()/atMost()
		 verify(mockedList, atMost(1)).add("once");
		 verify(mockedList, atLeastOnce()).add("three times");
		 verify(mockedList, atLeast(2)).add("three times");
		 verify(mockedList, atMost(5)).add("three times");
		 
		 clearInvocations(mockedList);
		 verify(mockedList, never()).add("once");
	}
	
	@Test
	public void testVerifyNoInteractions() {
		LinkedList mockedList1 = mock(LinkedList.class);
		LinkedList mockedList2 = mock(LinkedList.class);
		
//		mockedList1.addAll(mockedList2);

		verifyNoInteractions(mockedList1, mockedList2);
	}
	
	@Test
	public void testVerificationOrder() {
		// A. Single mock whose methods must be invoked in a particular order
		List singleMock = mock(List.class);

		// using a single mock
		singleMock.add("was added first");
		singleMock.add("was added second");

		// create an inOrder verifier for a single mock
		InOrder inOrder = inOrder(singleMock);

		// following will make sure that add is first called with "was added first",
		// then with "was added second"
		inOrder.verify(singleMock).add("was added first");
		inOrder.verify(singleMock).add("was added second");

		// B. Multiple mocks that must be used in a particular order
		List firstMock = mock(List.class);
		List secondMock = mock(List.class);

		// using mocks
		firstMock.add("was called first");
		secondMock.add("was called second");

		// create inOrder object passing any mocks that need to be verified in order
		inOrder = inOrder(firstMock, secondMock);

		// following will make sure that firstMock was called before secondMock
		inOrder.verify(firstMock).add("was called first");
		inOrder.verify(secondMock).add("was called second");

		// Oh, and A + B can be mixed together at will
	}
	
	@Test
	public void testArgumentMatcher() {
		class A {
			public void f(int i, String s1, String s2) {
			}

			public int g(Object o, boolean b) {
				return 5;
			}
		}

		A mock = mock(A.class);
		mock.f(1, "xxx", "third argument");
		verify(mock).f(anyInt(), anyString(), eq("third argument"));

		mock.g("s", true);
		verify(mock).g(anyString(), anyBoolean());
	}
}
