package com.practicas.cap7.project;

public class Dinosaur {
    private String name;
    private String species;
    private int age; // edad en años
    private double weightKg;

    public Dinosaur(String name, String species, int age, double weightKg) {
        this.name = name;
        this.species = species;
        this.age = age;
        this.weightKg = weightKg;
    }

    public String getName() {
        return name;
    }

    public String getSpecies() {
        return species;
    }

    public int getAge() {
        return age;
    }

    public double getWeightKg() {
        return weightKg;
    }

    // metodos de comportamiento
    /*
     * Determina la etapa de vida del dinosaurio
     * 
     * @return "hatchling", "juvenile", "adult"
     */
    public String lifeStage() {
        if (age <= 2) {
            return "hatchling";
        }
        if (age <= 9) {
            return "juvenile";
        }
        return "adult";
    }

    /*
     * calcula la racion de comida diaria 3% de su masa corporal
     * 
     * @return kilogramos de comida por dia
     */
    public double dailyFoodKg() {
        return weightKg * 0.03;
    }

    @Override
    public String toString() {
        return String.format("%-12s | %-18s | %3s | %3d años | %8.1f kg | %-10s | %.2f kg/dia ", name, species, age,
                weightKg, lifeStage(), dailyFoodKg());
    }

}
