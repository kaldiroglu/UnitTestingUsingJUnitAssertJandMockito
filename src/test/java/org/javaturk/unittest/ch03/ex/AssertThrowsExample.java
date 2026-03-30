package org.javaturk.unittest.ch03.ex;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.javaturk.unittest.ch03.domain.Car;
import org.javaturk.unittest.ch03.domain.ex.NegativeArgumentException;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class AssertThrowsExample {
	
	private static Car car;
	
	@BeforeAll
	public static void setUp() {
		car = new Car("Mercedes", "CLK180", "2020", 0, 2000);
		car.accelerate(100);
	}
	
	@Test
	public void testAssertThrows() {
		int distance = -100;
		assertThrows(NegativeArgumentException.class, () -> {car.go(distance);} );
	}
	
//	@Test(expected=NegativeArgumentException.class)
//	public void testAssertThrowsJUnit4() {
//		int distance = -100;
//		car.go(distance);
//		assertThrows(NegativeArgumentException.class, () -> {car.go(distance);} );
//	}
	
	@Test
	public void testAssertDoesNotThrow1() {
		int distance = 100;
//		car.go(distance);
		assertDoesNotThrow(() -> {car.go(distance);});
	}
	
	@Test
	public void testAssertDoesNotThrow2() {
		int distance = 100;
		assertDoesNotThrow(() -> {car.go(distance);}, "Distance can not be negative.");
	}
}
