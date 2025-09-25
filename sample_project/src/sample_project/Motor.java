package sample_project;

public abstract class Motor {

    abstract void start(); // no body → incomplete

    static class Car extends Motor {
        void start() {
            System.out.println("Car starts with key");
        }
    }

    static class Bike extends Motor {
        void start() {
            System.out.println("Bike starts with button");
        }
    }

    public static void main(String[] args) {
        // ❌ Not allowed: Motor m = new Motor(); (error)

        // ✅ Allowed: Create objects of static inner classes
        Motor m1 = new Car();   // Motor reference, Car object
        m1.start();

        Motor m2 = new Bike();  // Motor reference, Bike object
        m2.start();
    }
}
