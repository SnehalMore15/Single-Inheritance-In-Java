package com.SingleInheritance;

class Account {
	int accountNumber = 12345;
	double balance = 50000;
}

class SavingsAccount extends Account {
	void display() {
		System.out.println("Account Number: " + accountNumber);
		System.out.println("Balance: " + balance);
	}
}

public class SingleInheritance4 {
	public static void main(String[] args) {
		SavingsAccount s = new SavingsAccount();
		s.display();
	}
}