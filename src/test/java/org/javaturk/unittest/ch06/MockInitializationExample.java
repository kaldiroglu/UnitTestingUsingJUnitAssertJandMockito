package org.javaturk.unittest.ch06;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.javaturk.unittest.ch06.domain.greet.Greeter;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

public class MockInitializationExample {

	@Mock
	private Greeter greeter1;
	
	private Greeter greeter2;

	public MockInitializationExample() {
		MockitoAnnotations.openMocks(this);
		greeter2 = Mockito.mock(Greeter.class);
	}

	@Test
	public void testSelam1NotNull() {
		assertNotNull(greeter1);
	}
	
	@Test
	public void testSelam2NotNull() {
		assertNotNull(greeter2);
	}
}
