package org.javaturk.unittest.ch04;


import org.javaturk.unittest.ch03.domain.Product;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

import java.util.Date;

public class AssertThatExample {
	private static Product expected, actual;
	
	@BeforeAll
	public static void setUp() {
		expected = new Product(11, "Chair", 849.99);
		actual = new Product(11, "Chair", 849.99);
	}
	
	@Test
	public void test1() throws InterruptedException {
		assertThat(1).isEqualTo(1);
		assertThat(true).isEqualTo(true);
		
		Date date1 = new Date();
		Date date2 = date1;
		
		assertThat(date1).isEqualTo(date2);
		assertThat(date1).isNotNull().isEqualTo(date2);
		
		Thread.sleep(1);
		
		Date date3 = new Date();
		assertThat(date3).isAfter(date1);
		assertThat(date3).isAfter(date2);
		assertThat(date3).isAfter(date1).isAfter(date2);
		
		Thread.sleep(1);
		
		Date date4 = new Date();
		assertThat(date3).isAfter(date1).isAfter(date2).isBefore(date4);
		assertThat(date3).isCloseTo(date4, 10);
		assertThat(date3).isBetween(date1, date4);
//		assertThat(date3).isInSameHourAs(date1).isInSameHourAs(date2).isInSameHourAs(date4);
//		assertThat(date3).isInSameMinuteAs(date1).isInSameMinuteAs(date2).isInSameMinuteAs(date4);
//		assertThat(date3).isInSameSecondAs(date1).isInSameSecondAs(date2).isInSameSecondAs(date4);
		
		assertThat(date1).isInThePast();
		
		Date date5 = new Date(date4.getTime() + 1_000_000_000);
		assertThat(date5).isInTheFuture();
	}
	
	@Test
	public void test2() {
		assertThat(actual).isEqualTo(expected);
		assertThat(actual.getPrice()).isEqualTo(expected.getPrice());
		assertThat(actual.getName()).isEqualTo(expected.getName());
		assertThat(actual.getName().startsWith("A")).isEqualTo(false);
		assertThat(actual.getName().length()).isGreaterThan(3);
	}
	
	@Test
	public void test3() { 
		String s1 = "I love AssertJ";
		String s2 = "I love ASSERTJ";
		assertThat(s1).isEqualTo(s1);
		assertThat(s1).startsWith("I");
		assertThat(s1).startsWith("I").endsWith("J");
		assertThat(s1).startsWith("I").endsWith("J").isEqualTo("I love AssertJ");
		assertThat(s1).startsWith("I").endsWith("J").isEqualToIgnoringCase(s2);
	}
}
