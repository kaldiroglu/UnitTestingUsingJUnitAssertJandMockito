package org.javaturk.unittest.ch04;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDateTime;
import java.util.List;

import org.assertj.core.api.AbstractAssert;

public class SelfExample {

	public static void main(String[] args) {
		int outcome1 = 2;
		AbstractAssert assertObject = assertThat(outcome1);
		printType(assertObject);
		AbstractAssert self = assertObject.isEqualTo(2);
		printType(self);
		
		double outcome2 = 2.0;
		assertObject = assertThat(outcome2);
		printType(assertObject);
		self = assertObject.isEqualTo(2.0);
		printType(self);
		
		String outcome3 = "AssertJ";
		assertObject = assertThat(outcome3);
		printType(assertObject);
		self = assertObject.isEqualTo("AssertJ").isNotEqualTo("");
		printType(self);
		self = assertThat(outcome3).contains("ss").doesNotContainAnyWhitespaces().endsWith("J").hasSize(7);
		printType(self);
		
		LocalDateTime outcome4 = LocalDateTime.now();
		assertObject = assertThat(outcome4);
		printType(assertObject);
		self = assertObject.isEqualTo(outcome4);
		printType(self);
		
		List<Integer> outcome5= List.of(1, 2, 3);
		assertObject = assertThat(outcome5);
		printType(assertObject);
		self = assertThat(outcome5).contains(1, 2);
		printType(self);
	}
	
	public static void printType(AbstractAssert assertObject) {
		System.out.println("Type: " + assertObject.getClass().getName());
	}
}
