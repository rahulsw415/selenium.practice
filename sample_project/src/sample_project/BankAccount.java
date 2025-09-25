package sample_project;

class BankAccount {
	// Private variable (hidden from outside)
	private double balance;

	// Constructor
	public BankAccount(double initialBalance) {
		balance = initialBalance;
	}

	// Public method to deposit money
	public void deposit(double amount) {
		if (amount > 0) {
			balance += amount;
		}
	}

	// Public method to withdraw money
	public void withdraw(double amount) {
		if (amount > 0 && amount <= balance) {
			balance -= amount;
		}
	}

	// Public method to check balance
	public double getBalance() {
		return balance;
	}
}


