package Car_bmv;

public class Truck extends Vehicle {

    private double loadCapacity;

    public Truck(String brand, double loadCapacity) {
        super(brand);
        this.loadCapacity = loadCapacity;
    }

    public void showTruckInfo() {
        showInfo();
        System.out.println("Грузоподъёмность: " + loadCapacity + " тонн");
    }
}