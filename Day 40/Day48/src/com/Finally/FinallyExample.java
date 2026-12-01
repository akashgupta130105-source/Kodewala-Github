package com.Finally;

public class FinallyExample {
    public static void main(String []args) {
    	int[] numbers= {1, 2, 3};
    	try {
    		System.out.println(numbers[5]);
    	}catch(ArrayIndexOutOfBoundsException e){
    		System.out.println("Exception caught. ");
    		e.printStackTrace();
    		
    	}finally {
    		System.out.println("Fianlly block excuted");
    	}
    	System.out.println("Program continue");
    }
}
