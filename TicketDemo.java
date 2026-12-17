package RunTimePolymorphism;

class Ticket {

	void calculateFare() {
		System.out.println("Calculating ticket fare");
	}
}

class TrainTicket extends Ticket {

	@Override
	void calculateFare() {
		System.out.println("Train ticket fare is 250 rupees");
	}
}

public class TicketDemo {

	public static void main(String[] args) {

		Ticket t = new TrainTicket();

		t.calculateFare();
	}
}