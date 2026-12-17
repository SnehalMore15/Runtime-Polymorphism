package RunTimePolymorphism;

class Camera {

	void capture() {
		System.out.println("Camera is capturing image");
	}
}

class DSLR extends Camera {

	@Override
	void capture() {
		System.out.println("DSLR is capturing high quality image");
	}
}

public class DSLRDemo {

	public static void main(String[] args) {

		Camera c = new DSLR();

		c.capture();
	}
}