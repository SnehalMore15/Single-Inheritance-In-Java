package com.SingleInheritance;

class Teacher {
	void teach() {
		System.out.println("Teacher teaches");
	}
}

class Professor extends Teacher {
	void research() {
		System.out.println("Professor researches");
	}
}

public class TeacherProfessor {
	public static void main(String[] args) {
		Professor p = new Professor();
		p.teach();
		p.research();
	}

}
