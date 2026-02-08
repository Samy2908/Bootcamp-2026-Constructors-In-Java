package com.constructor;

public class Parametrized_Constructor_Overloading {

	public Parametrized_Constructor_Overloading(int a, int b) {
		int c = a + b;
		System.out.println(c);
	}
	
	public Parametrized_Constructor_Overloading(double a, double b) {
		double c = a + b;
		System.out.println("The sum of the double is: " + c);
	}
	
	public Parametrized_Constructor_Overloading(String a, String b) {
		String c = a + b;
		System.out.println(c);
	}
	
	public void display() {
		System.out.println("Successfull created the Constructors above.");
	}
	
	
	public static void main(String[] args) {
		Parametrized_Constructor_Overloading obj = new Parametrized_Constructor_Overloading(100, 200);
		obj.display();
		
		Parametrized_Constructor_Overloading obj2 = new Parametrized_Constructor_Overloading(30.44, 34.123);
		obj.display();
		Parametrized_Constructor_Overloading obj3 = new Parametrized_Constructor_Overloading("ass", "add");
		obj.display();
		
		System.out.println();

	}

}
