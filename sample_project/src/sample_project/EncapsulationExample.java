package sample_project;

public class EncapsulationExample {

	public static void main(String[] args) {
		BankAccount acc = new BankAccount(1000);

        // You cannot directly access balance (acc.balance ❌)
        acc.deposit(500);
        acc.withdraw(200);

        // Access balance only through method
        System.out.println("Final Balance: " + acc.getBalance());
    }

}
