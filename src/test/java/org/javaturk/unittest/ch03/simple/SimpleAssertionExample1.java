package org.javaturk.unittest.ch03.simple;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class SimpleAssertionExample1 {

	@Test
	public void simpleSuccessfulTest() {
		// Arrange
		int expected = 5;

		// Act
		int outcome = 2 * 3;

		// Assert
		assertEquals(expected, outcome);
//		assertEquals(expected, outcome, "They must be equal.");
//		assertEquals(expected, outcome, () -> {
//			StringBuffer sb = new StringBuffer();
//			sb.append("They must");
//			sb.append(" be equal.\"");
//			return sb.toString();
//		});
	}

//	@Test
//	public void simpleUnsuccessfulTest() {
//		// Arrange
//		int expected = 5;
//
//		// Act
//		int outcome = 2 * 3;
//
//		// Assert
//		assertEquals(expected, outcome, "They must be equal.");
//	}
}
