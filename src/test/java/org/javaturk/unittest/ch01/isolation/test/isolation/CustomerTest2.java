package org.javaturk.unittest.ch01.isolation.test.isolation;


import org.javaturk.unittest.ch01.isolation.domain.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

public class CustomerTest2 {
	
	@Mock
	private Store store;
	
	@BeforeEach
	public void setUp() {
		MockitoAnnotations.openMocks(this);
		store = Mockito.mock(Store.class);
	}
	
	@Test
	public void purchaseSucceedsWhenEnoughInventory() throws Exception {
		// Arrange
		when(store.hasEnoughInventory(Product.Shampoo, 5)).thenReturn(true);
		when(store.getInventory(Product.Shampoo)).thenReturn(5);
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
		when(store.hasEnoughInventory(Product.Shampoo, 15)).thenReturn(false);
		when(store.getInventory(Product.Shampoo)).thenReturn(10);
		var customer = new Customer();

		// Act
		boolean success = customer.purchase(store, Product.Shampoo, 15);

		// Assert
		assertFalse(success);
		assertEquals(10, store.getInventory(Product.Shampoo));
	}
}
