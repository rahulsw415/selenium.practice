package sample_project;

public class InterfaceExample {

	public static void main(String[] args) {
		 Emp dev = new Developer();
	        Emp tester = new Tester();

	        dev.work();
	        dev.getSalary();

	        tester.work();
	        tester.getSalary();
	    }
}