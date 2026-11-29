package com.SingleInheritance;

class Fruit {
	void taste() {
		System.out.println("Fruit is sweet");
	}
}

class Mango extends Fruit {
	void colour() {
		System.out.println("Mango is yellow");
	}
}

public class FruitMango {
	public static void main(String[] args) {
		Mango m = new Mango();
		m.taste();
		m.colour();
	}

}
