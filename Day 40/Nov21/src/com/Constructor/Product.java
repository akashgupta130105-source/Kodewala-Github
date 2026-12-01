package com.Constructor;

public class Product {
int productId;
String productName;
double price;
int quantity;
String category;
public Product() {
	super();
	this.productName = "Unknown";
	this.category =  "General" ;
}
public Product(int productId, String productName) {
	super();
	this.productId = productId;
	this.productName = productName;
}
public Product(int productId, String productName, double price, int quantity, String category) {
	super();
	this.productId = productId;
	this.productName = productName;
	this.price = price;
	this.quantity = quantity;
	this.category = category;
	
	if(price <0) {
		throw new IllegalArgumentException("Product price is not be negative");
	}
	 if(quantity<0) {
		throw new IllegalArgumentException("no item is alaways greater");
	}
	 if(productName==null || productName.isBlank()) {
	throw new IllegalArgumentException("Name cannot be null or empty");
	 }
}
     public void displayProductName() {
    	 System.out.println("productId = "+productId);
    	 System.out.println("productName = "+ productName);
    	 System.out.println("price = "+price);
    	 System.out.println("quantity = "+quantity );
    	 System.out.println("catgegory = "+ category);
     }
     


}
