package org.javaturk.unittest.ch03.equality;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class AssertArrayEqualsExample {
	
	private static int[] expected = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
	private static int[] actual = {1, 0, 3, 4, 5, 6, 77, 8, 9, 10};

	@Test
	public void testArrayEquals() {
		assertArrayEquals(expected, actual, "They must have the same elements at the same position.");
	}

}
