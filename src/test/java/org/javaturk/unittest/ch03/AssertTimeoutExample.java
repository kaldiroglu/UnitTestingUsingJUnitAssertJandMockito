package org.javaturk.unittest.ch03;

import static org.junit.jupiter.api.Assertions.*;

//import static org.javaturk.tdd.ch03.assertion.AssertionsDemo.*;

import static java.time.Duration.*;

import org.junit.jupiter.api.Test;

public class AssertTimeoutExample {

	@Test
	void timeoutNotExceeded() {
		// The following assertion succeeds.
		assertTimeout(ofMillis(1010), () -> {
			Thread.sleep(1000);
		});
	}

	@Test
	void timeoutNotExceededWithResult() {
		// The following assertion succeeds, and returns the supplied object.
		String actualResult = assertTimeout(ofMinutes(2), () -> {
			return "a result";
		});
		assertEquals("a result", actualResult);
	}

	@Test
	void timeoutNotExceededWithMethod() {
		// The following assertion invokes a method reference and returns an object.
		String actualGreeting = assertTimeout(ofNanos(1), AssertionsDemo::greeting);
		assertEquals("Hello, World!", actualGreeting);
	}

	@Test
	void timeoutExceeded() {
		// The following assertion fails with an error message similar to:
		// execution exceeded timeout of 10 ms by 91 ms
		assertTimeout(ofMillis(10), () -> {
			// Simulate task that takes more than 10 ms.
			Thread.sleep(100);
		}, "Should not take more than 10 milisecond.");
	}
}
