package org.javaturk.unittest.ch04;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

public class StringAssertionExample {
	private static String s1 = "I love AssertJ";
//	private static String s2 = "I love ASSERTJ";

	@Test
	public void test1() {
		// From AbstractAssert
		assertThat(s1).isEqualTo("I love AssertJ");
		assertThat(s1).isEqualTo("I love AssertJ").isNotEqualTo("I love ASSERTJ");
		assertThat(s1).startsWith("I");
		assertThat(s1).startsWith("I").endsWith("J");
		assertThat(s1).startsWith("I").endsWith("J").isEqualTo("I love AssertJ");
		assertThat(s1).startsWith("I").endsWith("J").isEqualToIgnoringCase("I love ASSERTJ");
	}
}
