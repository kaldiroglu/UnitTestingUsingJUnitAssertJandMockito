package org.javaturk.unittest.ch06;

import java.util.*;

import org.javaturk.unittest.ch06.domain.greet.Greeter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockitoAnnotations;
import org.mockito.Spy;

import static org.mockito.Mockito.*;

public class SpyExample {
	
	@Spy
	Greeter greeterSpy = new Greeter();
	
	@BeforeEach
	public void setUp() {
		MockitoAnnotations.openMocks(this) ;
	}

	@Test
	public void testSpy1() {
		List list = new LinkedList();
		List spy = spy(list);

		// optionally, you can stub out some methods:
//		when(spy.size()).thenReturn(100);
//
//		// using the spy calls real methods
		//spy.add("ones");
		spy.add("two");
//
//		// prints "one" - the first element of a list
//		System.out.println(spy.get(0));
//
//		// prints "two" - the second element of a list
//		System.out.println(spy.get(1));
//
//		// size() method was stubbed - 100 is printed
//		System.out.println(spy.size());

		// optionally, you can verify
		//verify(spy).add("one");
		verify(spy, times(1)).add("one");
		verify(spy).add("two");
	}
	
	@Test
	public void testSpy2() {
		System.out.println(greeterSpy.greet("Zeynep"));
		verify(greeterSpy).greet(anyString());
	}
}
