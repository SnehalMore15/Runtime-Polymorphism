package RunTimePolymorphism;

class Appliance {
	void switchOn() {
		System.out.println("Appliance is switched on");
	}
}

class Fan extends Appliance {
	@Override
	void switchOn() {
		System.out.println("Fan is switched on");
	}
}

public class Runtime10 {
	public static void main(String[] args) {
		Appliance a = new Fan();
		a.switchOn();
	}
}