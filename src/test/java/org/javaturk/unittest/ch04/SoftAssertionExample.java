package org.javaturk.unittest.ch04;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.SoftAssertions.*;

import org.assertj.core.api.SoftAssertions;
import org.javaturk.unittest.ch03.domain.Product;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class SoftAssertionExample {
	
private static Product expected, actual;
	
	@BeforeAll
	public static void setUp() {
		expected = new Product(11, "Chair", 849.99);
		actual = new Product(11, "CHair", 839.99);
	}
	
//	@Test
	public void test() {
		assertThat(actual).isEqualTo(expected);
		assertThat(actual.getPrice()).isEqualTo(expected.getPrice());
		assertThat(actual.getName()).isEqualTo(expected.getName());
		assertThat(actual.getName().startsWith("C")).isEqualTo(false);
		assertThat(actual.getName().length()).isGreaterThan(13);
	}
	
	/**
	 * Repeating test() method with SoftAssertions.
	 */
	@Test
	public void testSoftly1() {
		SoftAssertions softly = new SoftAssertions();

		softly.assertThat(actual).isEqualTo(expected);
		softly.assertThat(actual.getPrice()).isEqualTo(expected.getPrice());
		softly.assertThat(actual.getName()).isEqualTo(expected.getName());
		softly.assertThat(actual.getName().startsWith("C")).isEqualTo(false);
		softly.assertThat(actual.getName().length()).isGreaterThan(13);

		// Don't forget to call assertAll() otherwise no assertion errors are reported!
		softly.assertAll();
	}
	
	@Test
	public void testSoftly2() {
		SoftAssertions softly = new SoftAssertions();

		softly.assertThat(actual).isEqualTo(expected);
		softly.assertThat(actual.getPrice()).isEqualTo(839.99);
		softly.assertThat(actual.getName()).isEqualTo("CHair");
		softly.assertThat(actual.getName().startsWith("C")).isEqualTo(true);
		softly.assertThat(actual.getName().length()).isGreaterThan(13);

		// Don't forget to call assertAll() otherwise no assertion errors are reported!
		softly.assertAll();
	}
	
	@Test
	public void testSoftly3() {
		SoftAssertions.assertSoftly(softly -> {
			softly.assertThat(actual).isEqualTo(expected);
			softly.assertThat(actual.getPrice()).isEqualTo(839.99);
			softly.assertThat(actual.getName()).isEqualTo("CHair");
			softly.assertThat(actual.getName().startsWith("C")).isEqualTo(true);
			softly.assertThat(actual.getName().length()).isGreaterThan(13);
		});
	}
}
