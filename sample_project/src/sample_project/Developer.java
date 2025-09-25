package sample_project;

public class Developer implements Emp {
	@Override
	public void work() {
		System.out.println("Developer is writing code.");
	}

	@Override
	public void getSalary() {
		System.out.println("Developer salary credited.");
	}
}

// Another implementation
class Tester implements Emp {
    @Override
    public void work() {
        System.out.println("Tester is testing software.");
    }

    @Override
    public void getSalary() {
        System.out.println("Tester salary credited.");
    }
}


