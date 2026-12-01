package com.Array;

public class Driver2 {
	public static void main(String []args) {
		int price[]= {1000,2000,3000, 6000};
		for(int i=0; i<price.length; i++) {
			int currentPrice=price[i];
			if(currentPrice>1000) {
				System.out.println(currentPrice);
			}
		}
	}

}
