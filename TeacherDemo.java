package RunTimePolymorphism;

class Teacher {

	void teach() {
		System.out.println("Teacher is teaching");
	}
}

class MathTeacher extends Teacher {

	@Override
	void teach() {
		System.out.println("Math Teacher is teaching Mathematics");
	}
}

public class TeacherDemo {

	public static void main(String[] args) {

		Teacher t = new MathTeacher();

		t.teach();
	}
}