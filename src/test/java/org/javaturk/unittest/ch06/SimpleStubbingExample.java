package org.javaturk.unittest.ch06;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;
import java.io.*;
import java.util.Iterator;

import org.junit.jupiter.api.Test;

/**
 * From https://gojko.net/2009/10/23/mockito-in-six-easy-examples/
 *
 */
public class SimpleStubbingExample {
	
	@Test
	public void simpleWhen() {
		// Arrange
		Iterator<String> i = mock(Iterator.class);
		when(i.next()).thenReturn("Hello").thenReturn("World");
		
		// Act
		String result = i.next() + " " + i.next();
		
		//Assert
		assertEquals("Hello World", result);
	}

	@Test
	public void whenWhenWithArguments1() {
		Comparable<String> c = mock(Comparable.class);
		when(c.compareTo("Test")).thenReturn(1);
		assertEquals(1, c.compareTo("Test"));
	}

	/**
	 * You can use ArgumentMatcher for parameters.
	 */
	@Test
	public void whenWhenWithArguments2() {
		Comparable<Integer> c = mock(Comparable.class);
		when(c.compareTo(anyInt())).thenReturn(-1);
		assertEquals(-1, c.compareTo(5));
	}

	/**
	 * You can use mock objects as parameters.
	 * @throws IOException
	 */
	@Test
	public void simpleDoThrow() throws IOException {
		OutputStream mock = mock(OutputStream.class);
		OutputStreamWriter osw = new OutputStreamWriter(mock);
		doThrow(new IOException()).when(mock).close();
		assertThrows(IOException.class, ()-> osw.close());
	}
}
