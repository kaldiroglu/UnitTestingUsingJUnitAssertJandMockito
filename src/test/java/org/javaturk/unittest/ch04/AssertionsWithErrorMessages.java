package org.javaturk.unittest.ch04;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.assertj.core.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class AssertionsWithErrorMessages {
	
	@Test
	public void test1() {
		int expected = 5;
		int outcome = 2 * 3;

		// JUnit Assertions class
		assertEquals(expected, outcome, "They must be equal."); 
		// AssertJ Assertions class
		assertThat(outcome).withFailMessage("They must be equal. Expected is %d but actual is %d", expected, outcome).isEqualTo(expected);
	}
	
	@Test
	public void test2() {
		int expected = 5;
		int outcome = 2 * 3;

		assertEquals(expected, outcome, () -> {
			StringBuffer sb = new StringBuffer();
			sb.append("They must");
			sb.append(" be equal.\"");
			return sb.toString();
		});
		
		assertThat(outcome).overridingErrorMessage(() -> {
			StringBuffer sb = new StringBuffer();
			sb.append("They must");
			sb.append(" be equal.\"");
			return sb.toString();
		}).isEqualTo(expected);
	}
}