package org.javaturk.unittest.ch03.domain;

import java.util.Comparator;

public class ProductComparator implements Comparator<Product> {

	@Override
	public int compare(Product product1, Product product2) {
		System.out.println("ProductComparator: Comparing " + product1 + " and " + product2);
		int comparision = 0;
		if(product1.no < product2.no)
			comparision = -1;
		else if(product1.no > product2.no)
			comparision = 1;
		return comparision;
	}
}
