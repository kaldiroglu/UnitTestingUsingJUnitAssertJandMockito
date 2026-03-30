package org.javaturk.unittest.ch06.mocking.simple.greeting.test;

import org.junit.Before;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import static org.mockito.Mockito.*;

import org.javaturk.unittest.ch06.mocking.simple.greeting.Greeter;
import org.javaturk.unittest.ch06.mocking.simple.greeting.GreetingApplication;
import org.javaturk.unittest.ch06.mocking.simple.greeting.MessageRenderer;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class GreetingApplicationTestWithMocking {
	private static GreetingApplication app;
	
	@Mock
	Greeter greeter;
	
	@Mock
	MessageRenderer renderer;
	
	@BeforeAll
	public static void setUpClass() {
		app = new GreetingApplication();
	}
	
	@BeforeEach
	public void setUp() throws Exception {
		MockitoAnnotations.openMocks(this);
		greeter.setMessageRenderer(renderer);
		String name = "Ahmet";
		when(greeter.greet(name)).thenReturn("Selam " + name + " :)");
	}
	
	@Test
	public void testDoGreetSelam() {
		String name = "Ahmet";
		String expectedGreeting = "Selam " + name + " :)"; 
		String actualGreeting = app.doGreet(greeter, renderer, name);
		assertEquals(expectedGreeting, actualGreeting);
	}

}
