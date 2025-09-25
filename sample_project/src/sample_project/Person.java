package sample_project;

class Person {
	String name;
	int age;

	// Default Constructor
	public Person() {
		System.out.println("Person Default Constructor Called");
	}

	// Parameterized Constructor
	public Person(String name, int age) {
		this.name = name;
		this.age = age;
		System.out.println("Person Parameterized Constructor Called");
	}
}




