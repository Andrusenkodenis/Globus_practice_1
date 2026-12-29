package org;

public class Task_15 {
    public static void main(String[] args) {
        // Объяви переменные всех 8 примитивных типов и выведи их значения

        byte t = 5;
        short a = 1;
        int b = 2;
        double c = 3.3;
        long d = 4L;
        char e = 'A';
        float f = 4.5f;
        boolean g = true;

        System.out.println(t + " " + a + " " + b + " " + c + " " + d + " " + e + " " + f + " " + g);

        // Создай константу для числа π и посчитай площадь круга

        final double PI = 3.14;
        double radius = 5;
        double area = PI * radius * radius;
        System.out.println("Площадь круга: " + area);

        // Подсчёт "стоимости" с использованием констант

        final double PRICE_PER_KG = 250.50; // цена за кг
        final double DISCOUNT = 0.10; // скидка
        final int MIN_KG_FOR_DISCOUNT = 10; // 10кг нужно для получения скидки

        double discount = (PRICE_PER_KG * MIN_KG_FOR_DISCOUNT) * DISCOUNT;
        double totalPrice = (PRICE_PER_KG * MIN_KG_FOR_DISCOUNT) - discount;
        System.out.println("Скидка от 10 кг: " + discount);
        System.out.println("Итоговая стоимость с учётом скидки: " + totalPrice);
    }
}
