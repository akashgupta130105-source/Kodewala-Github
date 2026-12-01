package com.Finally;

public class FinallyTest {
    public static void main(String []args) {
    	try {
    		System.out.println("Try block");
    		return;
    	}finally {
    		System.out.println("Finally block");
    	}
//         System.out.println("Hello Java");
    }
}
