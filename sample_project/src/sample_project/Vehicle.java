package sample_project;

public class Vehicle {

	int speed = 50;

	void drive() {
		System.out.println("Vehicle is driving at speed: " + speed);
	}
}

// Child class (inherits from Vehicle)
class Car extends Vehicle {
	String brand = "Toyota";

	void showBrand() {
		System.out.println("Car brand: " + brand);
	}

}
