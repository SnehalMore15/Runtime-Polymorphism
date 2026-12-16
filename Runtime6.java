package RunTimePolymorphism;

class Person {
	void display() {
		System.out.println("Person details");
	}
}

class Student extends Person {
	@Override
	void display() {
		System.out.println("Student details");
	}
}

public class Runtime6 {
	public static void main(String[] args) {
		Person p = new Student();
		p.display();
	}
}