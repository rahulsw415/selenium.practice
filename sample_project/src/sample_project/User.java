package sample_project;

//Child Class
public class User extends Person {

	String department;

	// Constructor with super()
	public User(String name, int age, String department) {
		super(name, age); // Calls the parent constructor
		this.department = department;
		System.out.println("Employee Constructor Called");
	}

	// Display method
	void display() {
		System.out.println("Name: " + name + ", Age: " + age + ", Department: " + department);
	}
}
