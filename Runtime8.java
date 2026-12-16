package RunTimePolymorphism;

class Machine {
	void operate() {
		System.out.println("Machine is operating");
	}
}

class WashingMachine extends Machine {
	@Override
	void operate() {
		System.out.println("Washing machine is washing clothes");
	}
}

public class Runtime8 {
	public static void main(String[] args) {
		Machine m = new WashingMachine();
		m.operate();
	}
}