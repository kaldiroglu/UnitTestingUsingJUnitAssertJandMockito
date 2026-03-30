package org.javaturk.unittest.ch02.lifecycle;


import java.util.Date;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

@ExtendWith(MyTestInstancePostProcessor.class)
public class TestLifecycle6 {
	private Date date;

	@BeforeAll
	public static void seUpForClass() {
		System.out.println("==> in seUpForClass() in TestLifecycle6");
	}
	
	@BeforeEach
	public void seUpForMethod() {
		System.out.println("==> in seUpForMethod() in TestLifecycle6");
	}

	@Test
	public void testMethod() {
		System.out.println("==> in testMethod() in TestLifecycle6");
		System.out.println("\nDate: " + date + "\n");
	}
	
	@AfterEach
	public void tearDownForMethod() {
		System.out.println("==> in tearDownForMethod() in TestLifecycle6");
	}

	@AfterAll
	public static void tearDownForClass() {
		System.out.println("==> in tearDownForClass() in TestLifecycle6");
	}
	
	public void setDate(Date date) {
		this.date = date;
	}
}
