package com.practicas.cap8.animals;

public class Cat {
    Cat() {

    }

    void accessDog() {
        Dog d = new Dog("Rex");
        d.age = 3;
        d.pkgPrivate();
    }
}
