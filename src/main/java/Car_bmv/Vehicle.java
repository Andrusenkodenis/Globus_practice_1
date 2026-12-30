package Car_bmv;

public abstract class Vehicle {

    // Инкапсуляция: поля закрыты от прямого доступа
    private String brand;
    private int speed;

    public Vehicle(String brand) {
        this.brand = brand;
        this.speed = 0;
    }

    // Получаем марку
    public String getBrand() {
        return brand;
    }

    // Получаем скорость
    public int getSpeed() {
        return speed;
    }

    // Увеличиваем скорость
    public void accelerate(int value) {
        if (value > 0) {
            speed += value;
        }
    }

    // Уменьшаем скорость
    public void brake(int value) {
        if (value > 0) {
            speed -= value;

            if (speed < 0) {
                speed = 0;
            }
        }
    }

    public abstract void showDetails();

    public void showInfo() {
        System.out.println("Марка: " + brand);
        System.out.println("Скорость: " + speed);

        showDetails();
    }
}