package RunTimePolymorphism;

class Account {
	void accountType() {
		System.out.println("General account");
	}
}

class SavingsAccount extends Account {
	@Override
	void accountType() {
		System.out.println("Savings account");
	}
}

public class Runtime9 {
	public static void main(String[] args) {
		Account a = new SavingsAccount();
		a.accountType();
	}
}