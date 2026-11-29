package com.SingleInheritance;

class Shape {
	void draw() {
		System.out.println("Shape drawn");
	}
}

class Circle extends Shape {
	void area() {
		System.out.println("Circle area");
	}
}

public class ShapeCircle {
	public static void main(String[] args) {
		Circle c = new Circle();
		c.draw();
		c.area();
	}

}
