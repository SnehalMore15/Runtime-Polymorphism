package RunTimePolymorphism;

class Notification {

	void send() {
		System.out.println("Sending notification");
	}
}

class EmailNotification extends Notification {

	@Override
	void send() {
		System.out.println("Sending Email Notification");
	}
}

public class NotificationDemo {

	public static void main(String[] args) {

		Notification n = new EmailNotification();

		n.send();
	}
}