package org.javaturk.unittest.ch04;

import static org.assertj.core.api.Assertions.assertThat;

import org.javaturk.unittest.ch03.domain.Product;
import org.javaturk.unittest.ch03.domain.ProductComparator;
import org.junit.jupiter.api.Test;

public class ComparableAssertions {

	@Test
	public void test1() {
		int actual1 = 100;
		assertThat(actual1).isBetween(95, 102);
		assertThat(actual1).isGreaterThan(95);
		assertThat(actual1).isGreaterThanOrEqualTo(100);
		assertThat(actual1).isLessThan(102);
		assertThat(actual1).isLessThanOrEqualTo(100);

		assertThat(actual1).isBetween(100, 100);
		assertThat(actual1).isStrictlyBetween(99, 101);

		char actual2 = 'k';
		assertThat(actual2).isBetween('g', 'o');
		assertThat(actual2).isGreaterThan('i');
		assertThat(actual2).isGreaterThanOrEqualTo('k');
		assertThat(actual2).isLessThan('z');
		assertThat(actual2).isLessThanOrEqualTo('x');

		assertThat(actual2).isBetween('k', 'k');
		assertThat(actual2).isStrictlyBetween('j', 'l');
	}

	@Test
	public void test2  () {
		Product expected = new Product(11, "Chair", 849.99);
		Product actual = new Product(11, "CHair", 849.99);
		
		assertThat(actual).isEqualByComparingTo(expected);
//		assertThat(actual).isNotEqualByComparingTo(expected); // This doesn't pass
		assertThat(actual).usingComparator(new ProductComparator()).isEqualTo(expected);
//		assertThat(actual).usingComparator(new ProductComparator()).isEqualByComparingTo(expected); // This doesn't call ProductComparator.
//		assertThat(actual).isEqualTo(expected); // This doesn't pass
	}
}
