package com.practicas.cap8.farm;

import com.practicas.cap8.*;
import com.practicas.cap8.animals.Dog;

public class Pig {
    public static void main(String[] args) {
        Dog d = new Dog("Rex"); // Ok, dog y su constructor son de publicos
        // d.pkgPrivate(); error el metodo es de tipo privado esta en paquete diferente

    }
}
