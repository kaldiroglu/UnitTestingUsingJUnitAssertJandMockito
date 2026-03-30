package org.javaturk.unittest.ch04;

import static org.assertj.core.api.Assertions.assertThat;

import org.javaturk.unittest.ch03.domain.Product;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class MatchesExample {

	private static Product actual;

	@BeforeAll
	public static void setUp() {
		actual = new Product(12, "Chair", 849.99);
	}

	/**
	 * Compare this usage assertWith()
	 */
	@Test
	public void test1() {
		assertThat(actual.getNo()).matches(no -> no < 100);
		assertThat(actual).matches(p -> p.getNo() < 100).matches(p -> p.getNo() > 10);
		assertThat(actual).matches(p -> p.getNo() < 100).matches(p -> p.getNo() > 11).matches(p -> p.getName().equals("Chair"));
	}
	
	@Test
	public void test2() {
		assertThat(actual.getNo()).matches(no -> no < 100, "No must be smaller than 100");
		assertThat(actual).matches(p -> p.getNo() < 100, "No must be smaller than 100").matches(p -> p.getNo() > 10, "No must be bigger than 10");
		assertThat(actual).matches(p -> p.getNo() < 100, "No must be smaller than 100").matches(p -> p.getNo() > 11, "No must be bigger than 11").matches(p -> p.getName().equals("Chair"), "Name must be \"Chair\"");
	}
}
