package com.Exception;

public class NullPointer {

	public void main(String []args) {
		NullPointer nullPointer = new NullPointer();
		nullPointer.method();
	}
	
  public void method() {
	  String name = null;
	  
	  
	  try {
		  System.out.println(name.length());  
	  }
	  catch(NullPointerException e){
		  System.out.println("Name cannot be negetive");
		  e.printStackTrace();
		  
	  }
  
  }
}
