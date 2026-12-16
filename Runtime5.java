package RunTimePolymorphism;

class Transport {
	void travel() {
		System.out.println("Transport is moving");
	}
}

class Bus extends Transport {
	@Override
	void travel() {
		System.out.println("Bus is travelling on road");
	}
}

public class Runtime5 {
	public static void main(String[] args) {
		Transport t = new Bus();
		t.travel();
	}
}