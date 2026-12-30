package Car_bmv;

public class Car extends Vehicle {

    private int doors;

    public Car(String brand, int doors) {
        super(brand);
        this.doors = doors;
    }

    public void showCarInfo() {
        showInfo();
        System.out.println("Количество дверей: " + doors);
    }
}