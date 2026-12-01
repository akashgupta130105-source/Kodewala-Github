package com.Revision;

public class  Overloading1 {
	
	public int m1(int a, int b) {
		System.out.println("Overloading1.m1()");
		return b;
		
	}
	
   
	public int m1(int a, int b, int c) {
		
		return c;
	
		
		
	}
   public class Calculator {

	    // Method 1
	    public int add(int a, int b) {
	        return a + b;
	    }
        
	    // Method 2
	    public int add(int a, int b, int c) {
	    	
	    	return a + b + c;
	    }
	        
	    }

	    // Method 3
	    public double add(double a, double b) {
	        return a + b;
	    }

}
