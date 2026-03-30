package org.javaturk.unittest.ch04;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDate;
import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;

public class TemporalAssertions {
	
	@Test
	public void test1() {
		LocalDate today = LocalDate.now();
		LocalDate yesterday = today.minusDays(1);
		
		assertThat(yesterday).isBefore(today);
		
		LocalDate tomorrow = today.plusDays(1);
		
		assertThat(tomorrow).isAfter(today);
		assertThat(today).isBetween(today, tomorrow);
	}
	
	@Test
	public void test2() throws InterruptedException {
		LocalDateTime now = LocalDateTime.now();
		Thread.sleep(1);
		LocalDateTime newNow = LocalDateTime.now();
		
		assertThat(newNow).isAfter(now);
	}
}
