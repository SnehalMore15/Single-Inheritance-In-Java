package com.SingleInheritance;

class College {
	String collegeName = "ABC College";
	String location = "Pune";
}

class Department extends College {
	void display() {
		System.out.println("College: " + collegeName);
		System.out.println("Location: " + location);
		System.out.println("Department: Computer Science");
	}
}

public class SingleInheritance3 {
	public static void main(String[] args) {
		Department d = new Department();
		d.display();
	}
}