package sample_project;

public class InheritanceExample {

	public static void main(String[] args) {
		Car myCar = new Car();

		// Inherited method from Vehicle
		myCar.drive();

		// Car’s own method
		myCar.showBrand();

	}

}
