package com.practicas.cap7.project;

public class Guess {
    private String name;
    private int age;

    public Guess(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return String.format("$-20s | %d años", name, age);
    }

}
