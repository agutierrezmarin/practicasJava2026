package com.practicas.cap7.project;

import java.time.LocalTime;
import java.util.Scanner;

/*
Aplicacion de consola; Asitente parque jurasico
gestion de dinosaurios, visitantes y empleados
*/
public class Main {
    // constantes del parque
    private static final int MAX_VISITORS = 500;
    private static final int OPEN_HOUR = 8;
    private static final int CLOSE_HOUR = 20;
    private static final int MAX_DINOS = 50;
    private static final int MAX_EMPLOYEE = 30;
    private static final int MAX_GUESTS = 200;

    // para el almacenamiento usaremos arreglos simples
    private Dinosaur[] dinosaurs = new Dinosaur[MAX_DINOS];
    private Employee[] employees = new Employee[MAX_EMPLOYEE];
    private Guess[] guesses = new Guess[MAX_GUESTS];

    private int dinoCount = 0;
    private int employeeCount = 0;
    private int guestCount = 0;
    private int visitorCount = 0; // cuenta el numero de visitantes actuales en el parque

    // Scanner compartido
    private final Scanner scanner = new Scanner(System.in);

    // punto de entrada
    public static void main(String[] args) {
        Main app = new Main();
        app.seedData(); // datos iniciales de demostracion
        app.start();

    }

    // este es el bucle principal
    private void start() {
        while (true) {
            displayMenu();
            int choise = readInt("Elige una opcion:");
            handleMenuChoise(choise);

        }
    }

    private void handleMenuChoise(int choise) {
        switch (choise) {
            case 1 -> addDinosaur();
            case 2 -> removeDinosaur();
            case 3 -> listDinosaurs();
            case 4 -> checkParkHours();
            case 5 -> guestGuest();
            case 6 -> checkVisitorsCount();
            case 7 -> manageStaff();
            case 8 -> showAverageAge();
            case 9 -> exitApp();
            default -> System.out.println("-> La opcion que selecciono no es valida...");

        }
    }

    private void manageStaff() {
        System.out.println("gestion de personal");
        System.out.println("a) agregar empleado");
        System.out.println("b) lista de empleados");
        String sub = readString("opcion (a/b): ").trim().toLowerCase();

        switch (sub) {
            case "a" -> addEmployee();
            case "b" -> listEmployee();
            default -> System.out.println("Opcion no reconocida");
        }
    }

    private void addEmployee() {

    }

    private void checkVisitorsCount() {
        System.out.println("Control de aforo");
        System.out.println("Visitantes actuales: " + visitorCount);
        System.out.println("capacidad maxima: " + MAX_VISITORS);

        int groupSize = readInt("tamaño del grupo que desea ingresar:");

        if (canGroupEnter(visitorCount, MAX_VISITORS, groupSize)) {
            visitorCount += groupSize;
            System.out.println("grupo de visitantes admitido en el parque: " + visitorCount);
        } else {
            int available = MAX_VISITORS - visitorCount;
            System.out.println("No hay aforo suficiente disponible " + available + " plazas.");
        }
    }

    private boolean canGroupEnter(int currentVisitors, int maxVisitors, int groupSize) {
        return (currentVisitors + groupSize) <= maxVisitors;
    }

    private void guestGuest() {
        System.out.println("Saluda al visitante");
        if (dinoCount == 0) {
            System.out.println("No hay dinosaurios registrados aun.");
            return;
        }
        String visitorName = readString("Nombre del visitante");
        listDinosaurs();
        int dinoIndex = readInt("Elige el dinosaurio anfitrion (1-" + dinoCount + "): ") - 1;
        if (dinoIndex < 0 || dinoIndex >= dinoCount) {
            System.out.println("Seleccion invalida....");
            return;
        }
        Dinosaur host = dinosaurs[dinoIndex];
        System.out.println("\n" + personalGreeting(host.getName(), visitorName));
        System.out.printf(" [%s  es un %s - %s, %.0f kg, come: %.2f kg/dia]%n", host.getName(), host.getSpecies(),
                host.lifeStage(), host.getWeightKg(), host.dailyFoodKg());

    }

    private String personalGreeting(String dinoName, String visitorName) {
        return "Bienvenido " + visitorName + " hoy te presentamos a " + dinoName
                + " uno de los fasinantes habitantes del parque jurasico. Disfruta tu visita";
    }

    private void checkParkHours() {
        System.out.println("-----Estado del parque------");
        if (isParkOpen()) {
            System.out.println("El parque esta abierto");
            System.out.printf("hora actual: %s | Cierre: %02d:00%n", LocalTime.now().withNano(0), CLOSE_HOUR);
        } else {
            System.out.println("El parque esta cerrado");
            System.out.printf("hora actual: %s | Apertura: %02d:00%n", LocalTime.now().withNano(0), OPEN_HOUR);
        }
    }

    private boolean isParkOpen() {
        LocalTime now = LocalTime.now();
        LocalTime open = LocalTime.of(OPEN_HOUR, 0);
        LocalTime close = LocalTime.of(CLOSE_HOUR, 0);
        return !now.isBefore(open) && now.isBefore(close);
    }

    private void removeDinosaur() {

        if (dinoCount == 0) {
            System.out.println("No existen dinosaurios regitrados");
            return;
        }
        listDinosaurs();
        int index = readInt("Numero de dinosarios a eliminar (1-" + dinoCount + ".):") - 1;
        if (index < 0 || index >= dinoCount) {
            System.out.println("-<Indice fuera de rango.");
            return;
        }
        String removeName = dinosaurs[index].getName();
        // desplazar elementos a la izquierda para rellenar el hueco
        for (int i = index; i < dinoCount; i++) {
            dinosaurs[i] = dinosaurs[i + 1];
        }
        dinosaurs[--dinoCount] = null;
        System.out.println("->" + removeName + " eliminado del parque.");
    }

    private void listDinosaurs() {
        if (dinoCount == 0) {
            System.out.println("No exiten dinosaurios registrados");
            return;
        }
        System.out.println("Dinosaurios en el parque");
        System.out.printf("%-4s %-12s %-18s %8s %10s %-10s %s%n", '#', "Nombre", "Especio", "Edad", "Peso(Kg.)",
                "Etapa", "Comida/dia");
        System.out.println("-".repeat(76));
        for (int i = 0; i < dinoCount; i++) {
            System.out.printf("%-4d %s%n", i + 1, dinosaurs[i]);
        }
    }

    private void addDinosaur() {
        if (dinoCount >= MAX_DINOS) {
            System.out.println("->El paeque tiene el maximo de dinosaurios permitidos " + MAX_DINOS + ".");
            return;
        }
        System.out.println("---------Registrar nuevo dinosaurio---------");
        String name = readString("Nombre: ");
        String species = readString("Especie: ");
        int age = readInt("Edad en años: ");
        double weight = readDouble("Peso en Kg.: ");

        dinosaurs[dinoCount++] = new Dinosaur(name, species, age, weight);
        System.out.println("* " + name + " agragado correctamente");
    }

    // eliminar dinosaurio

    // menu de la aplicacion
    private void displayMenu() {
        System.out.println("=========Asistente parque Jurasico=======");
        System.out.println("1: Agregar dinosaurio");
        System.out.println("2: eliminar dinosaurio");
        System.out.println("3: listar dinosaurios");
        System.out.println("4: verificar horario del parque");
        System.out.println("5: saludar a huesped");
        System.out.println("6: control de aforo");
        System.out.println("7: gestionar personal");
        System.out.println("8: edad promedio de dinosarios");
        System.out.println("9: salir");
    }

}
