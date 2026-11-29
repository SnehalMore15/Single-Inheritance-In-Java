package com.SingleInheritance;

class Employee {
	void work() {
		System.out.println("Employee works");
	}
}

class Manager extends Employee {
	void manage() {
		System.out.println("Manager manages");
	}
}

public class EmployeeManager {
	public static void main(String[] args) {
		Manager m = new Manager();
		m.work();
		m.manage();
	}

}
