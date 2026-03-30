package org.javaturk.unittest.ch04;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

public class ListAssertionExample {
	private static List<Integer> expected1, expected2, expected3;
	private static List<Integer> actual;

	@BeforeAll
	public static void setUp() {
		actual = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
		expected1 = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
		expected2 = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11);
		expected3 = actual;
	}

	@Test
	public void test1() {
		// From AbstractAssert
		assertThat(actual).isEqualTo(expected1);
		assertThat(actual).isNotEqualTo(expected2);
	}

	@Test
	public void test2() {
		// From AbstractAssert
		assertThat(actual).isSameAs(expected3);
		assertThat(actual).isNotSameAs(expected2);
	}

	@Test
	public void test3() {
		// From AbstractListAssert
		assertThat(actual).isSorted();
	}

	@Test
	public void test4() {
		// From AbstractIterableAssert
		assertThat(expected1).contains(1);
		assertThat(expected1).doesNotContain(11);
	}

	@Test
	public void test5() {
		// From AbstractIterableAssert
		Predicate<Integer> isEven = e -> e % 2 == 0;
		Predicate<Integer> isPositive = e -> e > 0;
		assertThat(expected1).allMatch(isPositive);
		assertThat(expected1).anyMatch(isEven);
	}

	@Test
	public void test6() {
		Consumer<Integer> consumer1 = e -> {
			assertThat(e).isGreaterThan(0); // Using AbstractIntegerAssert
			assertThat(e).isLessThan(100); // Using AbstractIntegerAssert
		};

		Consumer<Integer> consumer2 = e -> {
			assertThat(e).isGreaterThan(10);
			assertThat(e).isLessThan(100);
		};

		// From AbstractIterableAssert
		assertThat(expected1).allSatisfy(consumer1);
		assertThat(expected2).anySatisfy(consumer2);

		Consumer<Integer> consumer3 = e -> {
			assertThat(e).isGreaterThan(0).isLessThan(100);
		};
		
		// From AbstractIterableAssert
		assertThat(expected1).allSatisfy(consumer3);
	}
}
