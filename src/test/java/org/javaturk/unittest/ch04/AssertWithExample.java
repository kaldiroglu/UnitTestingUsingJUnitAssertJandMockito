package org.javaturk.unittest.ch04;


import org.javaturk.unittest.ch03.domain.Product;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;
import java.util.function.Consumer;

public class AssertWithExample {
	private static Product actual1, actual2;
	
	@BeforeAll
	public static void setUp() {
		actual1 = new Product(11, "Chair", 849.99);
		actual2 = new Product(24, "Sofa", 2099.99);
	}
	
	@Test
	public void test() {
		Consumer<Product> consumer = p -> {
			assertThat(p.getNo()).isEqualTo(11);
			assertThat(p.getName()).contains("Chair");
			assertThat(p.getPrice()).isEqualTo(849.99);
		};
		
		assertWith(actual1, consumer);
	}
}
