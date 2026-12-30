package Car_bmv;

public class Main {

    public static void main(String[] args) {

        Car car = new Car("BMW", 4);

        Truck truck = new Truck("Volvo", 15);

        // Работа с автомобилем
        System.out.println("=== АВТОМОБИЛЬ ===");

        car.accelerate(60);
        car.showInfo();

        System.out.println("---------");

        // Работа с грузовиком
        System.out.println("=== ГРУЗОВИК ===");

        truck.accelerate(40);
        truck.brake(10);
        truck.loadCargo(5);

        truck.showInfo();

        System.out.println("---------");

        truck.unloadCargo();
        truck.showInfo();
    }
}