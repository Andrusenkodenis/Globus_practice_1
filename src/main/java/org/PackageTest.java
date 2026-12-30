package org;

public class PackageTest {
    public static void main(String[] args) {

        // Доступ в том же пакете

        AccessExample obj = new AccessExample();

        System.out.println(obj.a); // публичный
        System.out.println(obj.b); // защищенный
        System.out.println(obj.c); // дефолтный

        obj.showPrivate(); // приватный через метод
    }
}
