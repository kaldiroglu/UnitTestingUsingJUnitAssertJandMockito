package org.javaturk.unittest.ch06;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.javaturk.unittest.ch06.domain.greet.Greeter;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import static org.mockito.Mockito.*;

import java.util.List;

public class ArgumentCaptorExample {
	
	@Mock
	private Greeter greeter;
	
	@Mock
	List mockedList;
	
	@Captor
	ArgumentCaptor argCaptor;
	
	public ArgumentCaptorExample() {
		MockitoAnnotations.openMocks(this);
	}

	@Test
	public void testArgumentCaptor1() {
		ArgumentCaptor<String> argument = ArgumentCaptor.forClass(String.class);
		greeter.greet("Zeynep");
		verify(greeter).greet(argument.capture());
		assertEquals("Zeynep", argument.getValue());
	}
	
	@Test
	public void testArgumentCaptor2() {
		mockedList.add("one");
	    Mockito.verify(mockedList).add(argCaptor.capture());
	    assertEquals("one", argCaptor.getValue());
	}
}
