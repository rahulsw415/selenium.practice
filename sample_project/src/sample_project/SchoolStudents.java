package sample_project;

public class SchoolStudents {
	
	    // Static variable → shared among all students
	    static String schoolName = "ABC Public School";
	    
	    // Non-static variable → unique for each student
	    String studentName;
	    int rollNo;

	    // Constructor
	    SchoolStudents(String name, int roll) {
	        this.studentName = name;
	        this.rollNo = roll;
	    }

	    // Method to display student info
	    void displayInfo() {
	        System.out.println("Name: " + studentName + ", Roll: " + rollNo + ", School: " + schoolName);
	    }
	    

}
