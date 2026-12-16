package RunTimePolymorphism;

class Payment {
	void pay() {
		System.out.println("Payment is processing");
	}
}

class UPI extends Payment {
	@Override
	void pay() {
		System.out.println("Payment done using UPI");
	}
}

public class Runtime2 {
	public static void main(String[] args) {
		Payment p = new UPI();
		p.pay();
	}
}