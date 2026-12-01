package com.Exception;

public class Test {
      public static void main(String []args) {
    	 mathod1();
    	  System.out.println("Main method");
      }
 
 static void mathod1() {
	 try {
		 method2();
   	 }catch(ArithmeticException e) {
   		 System.out.println("Any any amout cannot be 0");
   		 e.printStackTrace();
   	 }
	
	 System.out.println("Method1");
 }
 static void method2() {
	 int result= 10/0;
	 System.out.println(result);
	 System.out.println("Method2");
 }
}
