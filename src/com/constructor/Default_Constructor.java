package com.constructor;

public class Default_Constructor {
	
	public Default_Constructor() {
		System.out.println("This is the Constructor Class.");
		System.out.println("This is the Constructor Class line 2.");
	}

	
	public void method() {
		System.out.println("This is the Method block.");
	}

	public static void main(String[] args) {
		Default_Constructor obj = new Default_Constructor();
		obj.method();

	}

}
