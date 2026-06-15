package week1;

//Implement Singleton Design Pattern using a Car class.
class Car {

    // Single instance of Car
    private static Car carInstance;

    private String model;

    // Private constructor
    private Car() {
        model = "Tesla Model S";
        System.out.println("Car Created");
    }

    // Method to get the single object
    public static Car getInstance() {

        if (carInstance == null) {
            carInstance = new Car();
        }

        return carInstance;
    }

    public void displayCar() {
        System.out.println("Car Model: " + model);
    }
}

public class SingletonPatternDemo {

    public static void main(String[] args) {

        Car car1 = Car.getInstance();
        Car car2 = Car.getInstance();

        car1.displayCar();

        if (car1 == car2) {
            System.out.println("Both references point to the same Car object.");
        } else {
            System.out.println("Different objects created.");
        }
    }
}
