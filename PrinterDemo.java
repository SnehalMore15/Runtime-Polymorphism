package RunTimePolymorphism;

class Device {

	void print() {
		System.out.println("Device is printing");
	}
}

class Printer extends Device {

	@Override
	void print() {
		System.out.println("Printer is printing documents");
	}
}

public class PrinterDemo {

	public static void main(String[] args) {

		Device d = new Printer();

		d.print();
	}
}