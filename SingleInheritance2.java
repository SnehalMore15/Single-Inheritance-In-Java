package com.SingleInheritance;

class Product {
	String brand = "Samsung";
	double price = 25000;
}

class Mobile extends Product {
	void showDetails() {
		System.out.println("Brand: " + brand);
		System.out.println("Price: " + price);
	}
}

public class SingleInheritance2 {
	public static void main(String[] args) {
		Mobile m = new Mobile();
		m.showDetails();
	}
}