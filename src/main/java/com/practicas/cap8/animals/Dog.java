package com.practicas.cap8.animals;

public class Dog {
    private String dogName;
    protected int age;

    public Dog(String dogName) {
        this.dogName = dogName;
    }

    void pkgPrivate() {
        System.out.println(dogName);
    }
}
