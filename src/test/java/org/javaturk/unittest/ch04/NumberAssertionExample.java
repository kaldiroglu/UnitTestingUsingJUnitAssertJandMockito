package org.javaturk.unittest.ch04;

import static org.assertj.core.api.Assertions.assertThat;

import org.assertj.core.data.Offset;
import org.assertj.core.data.Percentage;
import org.junit.jupiter.api.Test;

public class NumberAssertionExample {
	
	@Test
	public void test1() {
		int i1 = 12;
		int i2 = -41;
		assertThat(i1).isPositive();
		assertThat(i2).isNotPositive();
		assertThat(i1).isPositive().isGreaterThan(i2);
		assertThat(i2).isNotPositive().isLessThan(i1);
	}
	
	@Test
	public void test2() {
		int i1 = 1000;
		int i2 = 990;
		int i3 = 1005;
		assertThat(i1).isBetween(i2, i3);
		assertThat(i1).isStrictlyBetween(999, 1001);
//		assertThat(i1).isStrictlyBetween(1000, 1000); // fails
		
		assertThat(i2).isCloseTo(i1, Offset.offset(10));
//		assertThat(i2).as("Strict offset in effective.").isCloseTo(i1, Offset.strictOffset(10));
		assertThat(i2).isCloseTo(i1, Percentage.withPercentage(1.0));
	}
	
	@Test
	public void test3() {
		int i1 = 12;
		int i2 = -41;
		assertThat(i1).isPositive();
		assertThat(i2).isNotPositive();
		assertThat(i1).isPositive().isGreaterThan(i2);
		assertThat(i2).isNotPositive().isLessThan(i1);
	}
	
	@Test
	public void test4() {
		int i1 = 0;
		int i2 = 1;
		assertThat(i1).isZero();
		assertThat(i2).isOne().isNotZero();
	}
}
