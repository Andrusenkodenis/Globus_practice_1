package org;

import Car_bmv.Car;
import Car_bmv.Truck;

public class Main {

    public static void main(String[] args) {

        Car car = new Car("BMW", 4);

        Truck truck = new Truck("Volvo", 15);

        // Работа с автомобилем
        car.accelerate(60);
        car.showCarInfo();

        System.out.println("---------");

        // Работа с грузовиком
        truck.accelerate(40);
        truck.brake(10);
        truck.showTruckInfo();
    }
}