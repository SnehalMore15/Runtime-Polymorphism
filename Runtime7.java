package RunTimePolymorphism;

class Food {
	void prepare() {
		System.out.println("Preparing food");
	}
}

class Pizza extends Food {
	@Override
	void prepare() {
		System.out.println("Preparing pizza");
	}
}

public class Runtime7 {
	public static void main(String[] args) {
		Food f = new Pizza();
		f.prepare();
	}
}