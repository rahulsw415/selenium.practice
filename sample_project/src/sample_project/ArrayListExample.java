package sample_project;

import java.util.ArrayList;

public class ArrayListExample {

	public static void main(String[] args) {

		ArrayList<String> students = new ArrayList<>();

		students.add("John");
		students.add("Alice");
		students.add("Bob");
		students.add("Rohan");
		
		System.out.println(students.get(2));

		for (String student : students) {
			System.out.println("Student: " + student);
		}

	}

}
