package org.javaturk.unittest.ch04;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Optional;

import org.javaturk.unittest.ch03.domain.Product;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class OptionalAssertions {
	
	private static Product actual, expected;

	@BeforeAll
	public static void setUp() {
		actual = new Product(12, "Chair", 849.99);
		expected = new Product(12, "Chair", 849.99);
	}
	
	@Test
	public void test1() {
		Optional<Integer> optional = Optional.ofNullable(1);
		assertThat(optional).isPresent().hasValue(1);
	}
	
	@Test
	public void test2() {
		Optional<Product> optional = Optional.of(actual);
		assertThat(optional).isPresent().hasValue(expected);
	}
}
