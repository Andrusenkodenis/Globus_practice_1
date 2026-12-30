package Car_bmv;

public class Car extends Vehicle {

    private int doors;

    public Car(String brand, int doors) {
        super(brand);
        this.doors = doors;
    }

    @Override
    public void showDetails() {
        System.out.println("Количество дверей: " + doors);
    }
}