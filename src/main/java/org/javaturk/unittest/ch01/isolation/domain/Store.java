package org.javaturk.unittest.ch01.isolation.domain;

import java.util.HashMap;
import java.util.Map;

public class Store {
	private Map<Product, Integer> inventory = new HashMap<Product, Integer>();

	public boolean hasEnoughInventory(Product product, int quantity) {
		return getInventory(product) >= quantity;
	}

	public void removeInventory(Product product, int quantity) throws Exception {
		if (inventory.containsKey(product)) {
			if (!hasEnoughInventory(product, quantity)) {
				throw new Exception("No such product!");
			}

			int quantityInStore = inventory.get(product);
			quantityInStore -= quantity;
			inventory.put(product, quantityInStore);
		}
	}

	public void addInventory(Product product, int quantity) {
		if (inventory.containsKey(product)) {
			int quantityInStore = inventory.get(product);
			quantityInStore += quantity;
			inventory.put(product, quantityInStore);
		} else {
			inventory.put(product, quantity);
		}
	}

	public int getInventory(Product product) {
		if (inventory.containsKey(product))
			return inventory.get(product);
		else
			return 0;
	}
}
