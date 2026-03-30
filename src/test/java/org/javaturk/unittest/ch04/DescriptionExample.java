package org.javaturk.unittest.ch04;


import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

public class DescriptionExample {
	
	@Test
	public void test1() {
		assertThat(true).as("Checking equality").isEqualTo(true);
		
		int i = 1;
		int j = 1;
		assertThat(i).as("Checking equality").isEqualTo(j);
		assertThat(i).describedAs("Checking equality %d and %d", i, j).isEqualTo(j);
		assertThat(i).as(() -> "Checking equality " + i + " and " + j).isEqualTo(j);
	}
	
	@Test
	public void test2() { 
		String s1 = "I love AssertJ";
		String s2 = "I love ASSERTJ";
		assertThat(s1).as("Check if %s and %s are equal.", s1, s2).isNotEqualTo(s2);
		assertThat(s1).as("Check if %s starts with %s.", s1, "I").startsWith("I");
		assertThat(s1).describedAs("Check if %s has more character than %d.", s1, 10).hasSizeGreaterThan(10);
	}
	
	/**
	 * Don't do this way!
	 */
	@Test
	public void test3() { 
		String s1 = "I love AssertJ";
		String s2 = "I love ASSERTJ";
		assertThat(s1).isNotEqualTo(s1).as("Check if %s and %s are equal.", s1, s2);
//		assertThat(s1).startsWith("i").describedAs("Check if %s starts with %s.", s1, "I");
	}
}
