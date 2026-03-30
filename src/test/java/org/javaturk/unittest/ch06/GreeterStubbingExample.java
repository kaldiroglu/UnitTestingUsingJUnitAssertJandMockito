package org.javaturk.unittest.ch06;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import org.javaturk.unittest.ch06.domain.greet.Greeter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import static org.mockito.Mockito.*;
import org.mockito.MockitoAnnotations;

public class GreeterStubbingExample {
	
	@Mock
	Greeter greeter;
	
	@BeforeEach
	public void setUp() throws Exception {
		MockitoAnnotations.openMocks(this);
	}

	@Test
	public void simpleWhen1() {
		String s = "Hello All :)";
		when(greeter.greet("All")).thenReturn(s);

		String answer = greeter.greet("All");

		assertEquals(s, answer);
	}
	
	@Test
	public void simpleWhen2() {
		String name = "All";
		when(greeter.greet(name)).thenReturn("Hello " + name + " :)");

		String answer = greeter.greet(name);
		System.out.println(answer);
		
		String expected = "Hello All :)";
		assertEquals(expected, answer);
	}
	
	@Test
	public void simpleWhen3() {
		String s = " :) ";
		when(greeter.greet(anyString())).thenReturn(s);

		String answer = greeter.greet("Mary");
		assertEquals(s, answer);
	}
	
	@Test
	public void simpleWhenWithCallRealMethod() {
		when(greeter.greet(anyString())).thenCallRealMethod();
		
		String name = "Mary";
		String answer = greeter.greet(name);
		assertEquals("Hello " + name + " :)", answer);
	}
	
	@Test
	public void testAssertThrows() {
		when(greeter.greet(null)).thenThrow(new IllegalArgumentException("Problem with whom."));
		assertThrows(IllegalArgumentException.class, ()-> greeter.greet(null));
		
		when(greeter.greet("")).thenThrow(new IllegalArgumentException("Problem with whom."));
		assertThrows(IllegalArgumentException.class, ()-> greeter.greet(""));
	}
	
	@Test
	public void testDoThrow() {
		doThrow(new IllegalArgumentException("Problem with whom.")).when(greeter).greet(null);

		assertThrows(IllegalArgumentException.class, ()-> greeter.greet(null));
	}
	
	@Test
	public void verifyOnce() {
		greeter.greet("All");
		verify(greeter).greet("All");  
	}
	
	@Test
	public void verifyNever() {  
		verify(greeter, never()).greet("All"); 
	}
}

