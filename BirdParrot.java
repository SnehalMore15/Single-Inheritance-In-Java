package com.SingleInheritance;

class Bird {
	void fly() {
		System.out.println("Bird flies");
	}
}

class Parrot extends Bird {
	void talk() {
		System.out.println("Parrot talks");
	}
}

public class BirdParrot {
	public static void main(String[] args) {
		Parrot p = new Parrot();
		p.fly();
		p.talk();
	}

}
