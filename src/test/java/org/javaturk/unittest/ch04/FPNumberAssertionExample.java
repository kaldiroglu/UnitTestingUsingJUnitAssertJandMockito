package org.javaturk.unittest.ch04;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

public class FPNumberAssertionExample {
	
	@Test
	public void test1() {
		 assertThat(Double.NaN).isNaN();
		 assertThat(0.0 / 0.0).isNaN();
		 assertThat(1.0 / 0.0).isInfinite();
		 assertThat(0.0F * Float.POSITIVE_INFINITY).isNaN();
		 
		 assertThat(1.0).isNotNaN();
		 assertThat(-1.0F).isNotInfinite();
	}
}
