package interfacePackage;

public class InterfaceDemo {
    public static void main(String[] args) {
        Car c1 = new ElectricCar();
        Car c2 = new FuelCar();
        ElectricCar ec1 = new ElectricCar();

        c1.start();
        c1.accelerate();
        c1.brake();

        ec1.handbrake();

        c2.start();
        c2.accelerate();
        c2.brake();
    }
}

interface Car {
    void start();
    void accelerate();
    void brake();
}

class ElectricCar implements Car{
    @Override
    public void start() {
        System.out.println("Electric car has started");
    }

    @Override
    public void accelerate() {
        System.out.println("Electric car is accelarating");
    }

    @Override
    public void brake() {
        System.out.println("Electric car is braking");
    }

    public void handbrake() {
        System.out.println("Handbrake initiated");
    }
}

class FuelCar implements Car {
    @Override
    public void start() {
        System.out.println("Fuel car has started");
    }

    @Override
    public void accelerate() {
        System.out.println("Fuel car is accelerating");
    }

    @Override
    public void brake() {
        System.out.println("Fuel car is braking");
    }
}
