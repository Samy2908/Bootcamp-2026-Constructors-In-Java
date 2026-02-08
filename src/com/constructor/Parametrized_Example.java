package com.constructor;

public class Parametrized_Example {
	
	String WebName;
	int WebAge;

	Parametrized_Example(String name, int age) {
		this.WebName = name;
		this.WebAge = age;
	}
	
	public static void main(String[] args) {
		Parametrized_Example obj1 = new Parametrized_Example("Larry Page and Sergey Brin", 28);
		Parametrized_Example obj2 = new Parametrized_Example("https://google.com", 28);
		
		System.out.println("Founded by: " + obj1.WebName + "\nAge of the Website: " + obj1.WebAge);
		System.out.println("Website URL: " + obj2.WebName + "\nAge of the Website: " + obj2.WebAge);
		
	}

}
