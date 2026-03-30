package org.javaturk.unittest.ch05;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalUnit;
import java.util.EnumSet;
import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EmptySource;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;


public class ParameterizedTestExample {

	@ParameterizedTest
	@ValueSource(strings = { "racecar", "radar", "able was I ere I saw elba" })
	void palindromes(String candidate) {
		System.out.println(candidate);
	}
	
	@ParameterizedTest
	@ValueSource(ints = { 1, 2, 3 })
	void testWithValueSource(int argument) {
	    assertTrue(argument > 0 && argument < 4);
	}
	
	@ParameterizedTest
	@NullSource
	@EmptySource
	@ValueSource(strings = { "", "   ", "\t", "\n" })
	void testNullEmptyAndBlankStrings(String text) {
		System.out.println("Text:==>" + text + "<==");
	    assertTrue(text == null || text.trim().isEmpty());
	}
	
	@ParameterizedTest
	@NullAndEmptySource
	void nullAndEmptyStrings(String text) {
		System.out.println("Text:==>" + text + "<==");
	    assertTrue(text == null || text.trim().isEmpty());
	}
	
//	@ParameterizedTest
//	@ValueSource(strings = { " ", "   ", "\t", "\n" })
//	void nullEmptyAndBlankStrings(String text) {
//	    assertTrue(text == null || text.trim().isEmpty());
//	}
	
	@ParameterizedTest
	@EmptySource
	void testEmptyList(List list) {
	    assertTrue(list.isEmpty());
	}
	
	@ParameterizedTest
	@EnumSource(ChronoUnit.class)
	void testWithEnumSource(TemporalUnit unit) {
		System.out.println(unit);
	    assertNotNull(unit);
	}
	
	@ParameterizedTest
	@MethodSource("stringProvider")
	void testWithExplicitLocalMethodSource(String argument) {
		System.out.println(argument);
	    assertNotNull(argument);
	}

	static Stream<String> stringProvider() {
	    return Stream.of("apple", "banana", "pear");
	}
	
	@ParameterizedTest
	@MethodSource("org.javaturk.unittest.ch05.StringSourceClass#stringSource")
	void testWithExplicitExternalMethodSource(String argument) {
		System.out.println(argument);
	    assertNotNull(argument);
	}
}

class StringSourceClass {
	public static Stream<String> stringSource() {
	    return Stream.of("orange", "pear", "avokado");
	}
}
