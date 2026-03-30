package org.javaturk.unittest.ch03.domain;

/**
 * @author <a href="mailto:akin@javaturk.org">Akin Kaldiroglu</a>
 *         <p>
 *         For more info please
 * @see <a href="http://www.javaturk.org">http://www.javaturk.org</a>
 * @see <a href="http://www.selsoft.academy">http://www.selsoft.academy</a>
 *      </p>
 */
public class Product implements Comparable<Product>{
	int no;
	String name;
	double price;

	public Product(int no, String name, double price) {
		this.no = no;
		this.name = name;
		this.price = price;
	}

	public int getNo() {
		return no;
	}

	public String getName() {
		return name;
	}

	public double getPrice() {
		return price;
	}

	@Override
	public String toString() {
		return "Product [no=" + no + ", name=" + name + ", price=" + price + "]";
	}

	@Override
	public boolean equals(Object p) {
		Product p1 = (Product) p;
		boolean b = false;
//		if (no == p1.no)
//			b = true;
		if (no == p1.no & name.equals(p1.name) & price == p1.price)
			b = true;
		return b;
	}

	public int hashCode() {
		return no + name.hashCode() + (int) price;
	}

	@Override
	public int compareTo(Product product) {
		int comparision = 0;
		if(no < product.no)
			comparision = -1;
		else if(no > product.no)
			comparision = 1;
		return comparision;
	}
}
