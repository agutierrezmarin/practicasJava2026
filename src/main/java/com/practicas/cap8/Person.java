package com.practicas.cap8;

public class Person {
    private String name;
    private static int count; // una sola clase para toda la clase

    Person(String aName) {
        name = aName;
        Person.count++; // sintaxis correcta para enfatrizar el caracter estatico
    }

    public String getName() {
        return name;
    }

    public static int getCount() {
        return Person.count;
    }

}
