package com.Constructor;

public class Main1 {
	public static void main(String []args) {
		Product product = new Product();
		product.displayProductName();
		Product product1 = new Product(47329,"Laptop");
		product1.displayProductName();
		Product product2 = new Product(745893, "HP", 482799, 2, "Dairy");
		product2.displayProductName();
		
	}

}
