package com.Finally;

public class Driver1 {
	public static void main(String []args) {
		String name = "Akash";
		System.out.println(name.length());
		String className="com.Finally.Driver1";
		try {
			Class.forName(className);
			System.out.println("Class loaded..");
		}catch(ClassNotFoundException e) {
			e.printStackTrace();
		}
		finally {
			System.out.println("Finally excuted");
		}
	}

}
