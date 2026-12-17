package RunTimePolymorphism;

class Emp {

	void work() {
		System.out.println("Employee is working");
	}
}

class Manager extends Emp {

	@Override
	void work() {
		System.out.println("Manager is managing the team");
	}
}

public class ManagerDemo {

	public static void main(String[] args) {

		Emp e = new Manager();

		e.work();
	}
}