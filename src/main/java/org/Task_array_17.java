package org;

import java.util.Arrays;

public class Task_array_17 {
    public static void main(String[] args) {

        // Заполняет массив из 10 случайных чисел от 1 до 100.

        int[] numbers = new int[10];

        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = (int) (Math.random() * 100) + 1;
            System.out.println(numbers[i]);
        }

        // Выводит массив.

        int[] numbers2 = {10, 20, 30, 40, 50};
        for (int i = 0; i < numbers2.length; i++) {
            System.out.println(numbers2[i]);
        }

        // Находит сумму, среднее, максимум, минимум.

        int[] numbers3 = {10, 20, 30, 40, 50};

        int sum = 0;
        int min = numbers3[0];
        int max = numbers3[0];

        for (int x : numbers3) {
            sum += x;
            if (x < min) {
                min = x;
            }
            if (x > max) {
                max = x;
            }
        }

        double avg = (double) sum / numbers3.length;
        System.out.println("Average is " + avg);
        System.out.println("Min is " + min);
        System.out.println("Max is " + max);
        System.out.println("Sum is " + sum);

        // Считает количество чётных и нечётных.

        int[] numbers4 = {10, 15, 20, 7, 8, 3};

        int evenCount = 0;
        int oddCount = 0;

        for (int x : numbers4) {
            if (x % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
        }

        System.out.println("Четные" + evenCount);
        System.out.println("Нечетные" + oddCount);

        // Разворачивает массив и выводит его.

        int[] numbers5 = {10, 20, 30, 40, 50};

        int left = 0;
        int right = numbers5.length - 1;

        while (left < right) {
            int temp = numbers5[left];
            numbers5[left] = numbers5[right];
            numbers5[right] = temp;

            left++;
            right--;
        }

        for (int x : numbers5) {
            System.out.println(x);
        }

        // Сортирует и выводит отсортированный массив.

        int[] numbers6 = {30, 40, 10, 20, 50};
        Arrays.sort(numbers6);
        System.out.println(Arrays.toString(numbers6));
    }
}
