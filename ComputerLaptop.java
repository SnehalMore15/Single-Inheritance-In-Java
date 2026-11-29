package com.SingleInheritance;

class Computer {
	void on() {
		System.out.println("Computer ON");
	}
}

class Laptop extends Computer {
	void carry() {
		System.out.println("Laptop portable");
	}
}

public class ComputerLaptop {
	public static void main(String[] args) {
		Laptop l = new Laptop();
		l.on();
		l.carry();
	}

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
