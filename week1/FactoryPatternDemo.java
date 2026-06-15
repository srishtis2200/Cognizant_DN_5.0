package week1;

interface Vehicle {
    void drive();
}

class CarVehicle implements Vehicle {

    @Override
    public void drive() {
        System.out.println("Driving a Car");
    }
}

class BikeVehicle implements Vehicle {

    @Override
    public void drive() {
        System.out.println("Riding a Bike");
    }
}

class TruckVehicle implements Vehicle {

    @Override
    public void drive() {
        System.out.println("Driving a Truck");
    }
}

class VehicleFactory {

    public Vehicle getVehicle(String vehicleType) {

        if (vehicleType == null) {
            return null;
        }

        if (vehicleType.equalsIgnoreCase("Car")) {
            return new CarVehicle();
        }
        else if (vehicleType.equalsIgnoreCase("Bike")) {
            return new BikeVehicle();
        }
        else if (vehicleType.equalsIgnoreCase("Truck")) {
            return new TruckVehicle();
        }

        return null;
    }
}

public class FactoryPatternDemo {

    public static void main(String[] args) {

        VehicleFactory factory = new VehicleFactory();

        Vehicle car = factory.getVehicle("Car");
        car.drive();

        Vehicle bike = factory.getVehicle("Bike");
        bike.drive();

        Vehicle truck = factory.getVehicle("Truck");
        truck.drive();
    }
}