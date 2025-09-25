package sample_project;

public class PolymorphismExample {

	public static void main(String[] args) {
        // Parent reference, different child objects
		Developer p1 = new Developer(); // polymorphic reference
		Tester p2 = new Tester();    // polymorphic reference

        p1.work(); // Calls Developer's work()
        p2.work(); // Calls Tester's work()
    


	}

}
