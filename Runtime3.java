package RunTimePolymorphism;

class Shape {
	void draw() {
		System.out.println("Drawing a shape");
	}
}

class Rectangle extends Shape {
	@Override
	void draw() {
		System.out.println("Drawing a rectangle");
	}
}

public class Runtime3 {
	public static void main(String[] args) {
		Shape s = new Rectangle();
		s.draw();
	}
}