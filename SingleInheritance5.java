package com.SingleInheritance;

class Hospital {
	String hospitalName = "City Hospital";
	String location = "Kolhapur";
}

class Doctor extends Hospital {
	String doctorName = "Amit";
	String specialization = "Cardiologist";

	void display() {
		System.out.println("Hospital Name: " + hospitalName);
		System.out.println("Location: " + location);
		System.out.println("Doctor Name: " + doctorName);
		System.out.println("Specialization: " + specialization);
	}
}

public class SingleInheritance5 {
	public static void main(String[] args) {
		Doctor d = new Doctor();
		d.display();
	}
}