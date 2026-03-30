package org.javaturk.unittest.ch02.lnstance;

import org.junit.jupiter.api.TestInstance;
import static org.junit.jupiter.api.TestInstance.Lifecycle.*;

import org.junit.jupiter.api.Test;

//@TestInstance(PER_CLASS)
public class TestInstanceExample {
	
	private static int count;
	
	public TestInstanceExample() {
		count++;
		System.out.println("In TestInstanceLifecycleExample: " + count);
	}
	
	@Test
	public void test1() {
	}
	
	@Test
	public void test2() {
	}
	
	@Test
	public void test3() {
	}
}
