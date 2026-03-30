package org.javaturk.unittest.ch03;

import static org.junit.jupiter.api.Assertions.assertLinesMatch;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class AssertLinesMatchExample {
	
//	private static List<String> expected = List.of("Java", "\\d+", "JUnit");
//	private static List<String> actual = List.of("Java", "14", "JUnit");
	
	private static List<String> expected;
	private static List<String> actual;
	
	@BeforeAll
	public static void setUp() {
		String array1[] = {"Java", "\\d+", "JUnit"};
		expected = Arrays.asList(array1);
		String array2[] = {"Java", "14", "JUnit"};
		actual = Arrays.asList(array2);
	}

	@Test
	public void whenAssertingEqualityListOfStrings_thenEqual() {
		assertLinesMatch(expected, actual);
	}
}
