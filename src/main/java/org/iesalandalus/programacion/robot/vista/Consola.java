package org.iesalandalus.programacion.robot.vista;

import org.iesalandalus.programacion.robot.modelo.ControladorRobot;
import org.iesalandalus.programacion.robot.modelo.Coordenada;
import org.iesalandalus.programacion.robot.modelo.Orientacion;
import org.iesalandalus.programacion.robot.modelo.Zona;
import org.iesalandalus.programacion.utilidades.Entrada;

public class Consola {

    private static final int MIN_OPCION = 1;
    private static final int MAX_OPCION = 6;

    private Consola() {
    }

    public static void mostrarMenuPrincipal() {
        System.out.println();
        System.out.println("***** CONTROL DE ROBOT *****");
        System.out.println("1. Controlar un robot por defecto.");
        System.out.println("2. Controlar un robot indicando su zona.");
        System.out.println("3. Controlar un robot indicando su zona y orientación.");
        System.out.println("4. Controlar un robot indicando su zona, orientación y coordenada inicial.");
        System.out.println("5. Ejecutar un comando.");
        System.out.println("6. Salir.");
    }

    public static int elegirOpcion() {
        int opcion;
        do {
            mostrarMenuPrincipal();
            System.out.print("Elige una opción: ");
            opcion = Entrada.entero();
            if (opcion < MIN_OPCION || opcion > MAX_OPCION) {
                System.out.println("ERROR: La opción elegida no es válida.");
            }
        } while (opcion < MIN_OPCION || opcion > MAX_OPCION);
        return opcion;
    }

    public static Zona elegirZona() {
        Zona zona = null;
        do {
            System.out.print("Introduce el ancho de la zona: ");
            int ancho = Entrada.entero();
            System.out.print("Introduce el alto de la zona: ");
            int alto = Entrada.entero();
            try {
                zona = new Zona(ancho, alto);
            } catch (IllegalArgumentException e) {
                System.out.println("ERROR: " + e.getMessage());
            }
        } while (zona == null);
        return zona;
    }

    public static void mostrarMenuOrientacion() {
        System.out.println();
        System.out.println("***** ORIENTACIONES *****");
        for (Orientacion orientacion : Orientacion.values()) {
            System.out.printf("%d. %s%n", orientacion.ordinal() + 1, orientacion);
        }
    }

    public static Orientacion elegirOrientacion() {
        int opcion;
        int total = Orientacion.values().length;
        do {
            mostrarMenuOrientacion();
            System.out.print("Elige una orientación: ");
            opcion = Entrada.entero();
            if (opcion < 1 || opcion > total) {
                System.out.println("ERROR: La orientación elegida no es válida.");
            }
        } while (opcion < 1 || opcion > total);
        return Orientacion.values()[opcion - 1];
    }

    public static Coordenada elegirCoordenada() {
        System.out.print("Introduce la componente X de la coordenada: ");
        int x = Entrada.entero();
        System.out.print("Introduce la componente Y de la coordenada: ");
        int y = Entrada.entero();
        return new Coordenada(x, y);
    }

    public static char elegirComando() {
        System.out.print("Introduce el comando a ejecutar (A: avanzar, D: girar a la derecha, I: girar a la izquierda): ");
        return Entrada.caracter();
    }

    public static void mostrarRobot(ControladorRobot controladorRobot) {
        if (controladorRobot == null) {
            System.out.println("ERROR: No hay ningún robot que mostrar.");
        } else {
            System.out.println(controladorRobot.getRobot());
        }
    }

    public static void despedirse() {
        System.out.println("¡Hasta la próxima!");
    }
}