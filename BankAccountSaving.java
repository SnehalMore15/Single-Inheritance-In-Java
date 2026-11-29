package com.SingleInheritance;

class BankAccount {
	void deposit() {
		System.out.println("Money deposited");
	}
}

class Saving extends BankAccount {
	void interest() {
		System.out.println("Interest added");
	}
}

public class BankAccountSaving {
	public static void main(String[] args) {
		Saving s = new Saving();
		s.deposit();
		s.interest();
	}

}
