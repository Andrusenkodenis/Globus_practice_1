package Car_bmv;

public class Truck extends Vehicle implements Loadable {

    private double loadCapacity;
    private double currentLoad;

    public Truck(String brand, double loadCapacity) {
        super(brand);
        this.loadCapacity = loadCapacity;
        this.currentLoad = 0;
    }

    @Override
    public void showDetails() {
        System.out.println("Грузоподъёмность: " + loadCapacity + " тонн");
        System.out.println("Текущий груз: " + currentLoad + " тонн");
    }

    @Override
    public void loadCargo(double tons) {
        if (tons > 0 && currentLoad + tons <= loadCapacity) {
            currentLoad += tons;
            System.out.println("Груз загружен: " + tons + " тонн");
        } else {
            System.out.println("Невозможно загрузить такой груз!");
        }
    }

    @Override
    public void unloadCargo() {
        currentLoad = 0;
        System.out.println("Груз разгружен");
    }
}