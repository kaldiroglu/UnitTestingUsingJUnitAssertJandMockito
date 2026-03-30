package org.javaturk.unittest.ch01.isolation.test.isolation;

import org.javaturk.unittest.ch01.isolation.domain.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CustomerTest1 {
	
	@Test
	public void purchaseSucceedsWhenEnoughInventory() throws Exception {
		// Arrange
		var store = new Store();
		store.addInventory(Product.Shampoo, 10);
		var customer = new Customer();

		// Act
		boolean success = customer.purchase(store, Product.Shampoo, 5);

		// Assert
		assertTrue(success);
		assertEquals(5, store.getInventory(Product.Shampoo));
	}

	@Test
	public void purchaseFailsWhenNotEnoughInventory() throws Exception {
		// Arrange
		var store = new Store();
		store.addInventory(Product.Shampoo, 10);
		var customer = new Customer();

		// Act
		boolean success = customer.purchase(store, Product.Shampoo, 15);

		// Assert
		assertFalse(success);
		assertEquals(10, store.getInventory(Product.Shampoo));
	}
}
