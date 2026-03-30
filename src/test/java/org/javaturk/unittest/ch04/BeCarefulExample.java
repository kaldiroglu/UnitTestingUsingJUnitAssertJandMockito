package org.javaturk.unittest.ch04;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

public class BeCarefulExample {
	private static String s1 = "I love AssertJ";
	private static String s2 = "I love ASSERTJ";

	@Test
	public void test1() {
		assertThat(s1);
		assertThat(true);
		assertThat(1 == 1);
		assertThat(s1.equals(s2));
	}
}
