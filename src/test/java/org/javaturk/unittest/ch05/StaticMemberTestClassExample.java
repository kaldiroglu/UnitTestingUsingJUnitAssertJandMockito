package org.javaturk.unittest.ch05;

import org.junit.jupiter.api.Test;

public class StaticMemberTestClassExample {
	
	static class StaticMemberTestClass{
		
		@Test
		public void test1() {
			System.out.println("==> in test1() in StaticMemberTestClass");
		}
		
		@Test
		public void test2() {
			System.out.println("==> in test2() in StaticMemberTestClass");
		}
	}
}
