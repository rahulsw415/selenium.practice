package sample_project;

public class Emp_Sal {

	public static void main(String[] args) {

		Employee emp = new Employee();
		emp.setName("Rahul");
		emp.setSalary(60000);
		emp.sal=6000;
		//emp.setSalary=7000;

		// Using getter to read value
		System.out.println("Employee Name: " + emp.getName());
		System.out.println("Employee Salary: " + emp.getSalary());

		// Setter enforces validation
		emp.setSalary(-20000); // prints: Invalid salary amount

	}

}
