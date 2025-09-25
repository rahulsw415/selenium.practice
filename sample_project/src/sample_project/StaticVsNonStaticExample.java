package sample_project;

public class StaticVsNonStaticExample {

	
	
	public static void main(String[] args) {
		// Create objects
		SchoolStudents s1 = new SchoolStudents("Rahul", 101);
		SchoolStudents s2 = new SchoolStudents("Priya", 102);

        // Display details
        s1.displayInfo();
        s2.displayInfo();

        // Changing static variable using class name
       // SchoolStudents.schoolName = "XYZ International School";

        System.out.println("\nAfter changing schoolName:");
        s1.displayInfo();
        s2.displayInfo();

	}

}
