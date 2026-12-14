package org;

public class Main {

    public static void main(String[] args) {

        // Задача 1. Проверить, является ли число чётным
        int number1 = 7;

        if (number1 % 2 == 0) {
            System.out.println(number1 + " — чётное число");
        } else {
            System.out.println(number1 + " — нечётное число");
        }


        // Задача 2. Найти максимум из двух чисел
        int a = 15, b = 23;

        if (a > b) {
            System.out.println("Максимум: " + a);
        } else {
            System.out.println("Максимум: " + b);
        }


        // Задача 3. Определить знак числа
        int number2 = -5;

        if (number2 > 0) {
            System.out.println("Число положительное");
        } else if (number2 < 0) {
            System.out.println("Число отрицательное");
        } else {
            System.out.println("Число равно нулю");
        }


        // Задача 4. Определить, является ли год високосным
        int year = 2024;

        if (year % 400 == 0 ||
                (year % 4 == 0 && year % 100 != 0)) {
            System.out.println(year + " — високосный год");
        } else {
            System.out.println(year + " — невисокосный год");
        }
    }
}
