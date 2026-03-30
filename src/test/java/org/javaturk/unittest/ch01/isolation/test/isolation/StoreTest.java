package org.javaturk.unittest.ch01.isolation.test.isolation;

import org.javaturk.unittest.ch01.isolation.domain.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class StoreTest {
	
	@Test
	void testAddInventorySuccess() {
		// Arrange
		Store store = new Store();

		// Act
		store.addInventory(Product.Book, 20);

		// Assert
		assertEquals(20, store.getInventory(Product.Book));
	}
	
}
