package com.practicas.cap8;

public class personExample {
    public static void main(String[] args) {
        Person p1 = new Person("Alejandro");
        Person p2 = new Person("Cece");

        System.out.println(p1.getName());
        System.out.println(p2.getName());

        System.out.println(Person.getCount()); // muestra 2 por que hay dos personas instancia
    }
}
