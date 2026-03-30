package org.javaturk.unittest.ch03.equality;

import static org.junit.jupiter.api.Assertions.assertIterableEquals;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class AssertIterableEqualsExample {
	
//	private static List<Integer> expected = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
//	private static List<Integer> actual = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
	private static List<Integer> expected;
	private static List<Integer> actual;
	
	@BeforeAll
	public static void setUp() {
		Integer array1[] = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11};
		expected = Arrays.asList(array1);
		Integer array2[] = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
		actual = Arrays.asList(array2);
	}

	@Test
	public void testIterableEquals() {
		assertIterableEquals(expected, actual, "They must have the same elements at the same position.");
	}
}
