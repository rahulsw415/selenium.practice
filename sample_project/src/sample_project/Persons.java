package sample_project;

public class Persons {

	public void work() {
		System.out.println("Employee is working");
	}


// Child class
class Dev extends Persons {
	@Override
	public void work() {
		System.out.println("Developer is writing code");
	}
}

// Another Child class
class QA extends Persons {
	@Override
	public void work() {
		System.out.println("Tester is testing applications");
	}
}
}