package org.iesalandalus.programacion.robot;

import org.iesalandalus.programacion.robot.modelo.ControladorRobot;
import org.iesalandalus.programacion.robot.modelo.Coordenada;
import org.iesalandalus.programacion.robot.modelo.Orientacion;
import org.iesalandalus.programacion.robot.modelo.Robot;
import org.iesalandalus.programacion.robot.modelo.RobotExcepcion;
import org.iesalandalus.programacion.robot.modelo.Zona;
import org.iesalandalus.programacion.robot.vista.Consola;

public class Main {

    private static final int SALIR = 6;

    private static ControladorRobot controladorRobot;

    private static void ejecutarOpcion(int opcion) {
        switch (opcion) {
            case 1 -> controlarRobotDefecto();
            case 2 -> controlarRobotZona();
            case 3 -> controlarRobotZonaOrientacion();
            case 4 -> controlarRobotZonaOrientacionCoordenada();
            case 5 -> ejecutarComando();
            default -> { /* No hay nada que ejecutar con la opción salir */ }
        }
    }

    private static void controlarRobotDefecto() {
        controladorRobot = new ControladorRobot(new Robot());
        Consola.mostrarRobot(controladorRobot);
    }

    private static void controlarRobotZona() {
        Zona zona = Consola.elegirZona();
        controladorRobot = new ControladorRobot(new Robot(zona));
        Consola.mostrarRobot(controladorRobot);
    }

    private static void controlarRobotZonaOrientacion() {
        Zona zona = Consola.elegirZona();
        Orientacion orientacion = Consola.elegirOrientacion();
        controladorRobot = new ControladorRobot(new Robot(zona, orientacion));
        Consola.mostrarRobot(controladorRobot);
    }

    private static void controlarRobotZonaOrientacionCoordenada() {
        Zona zona = Consola.elegirZona();
        Orientacion orientacion = Consola.elegirOrientacion();
        Robot robot = null;
        do {
            Coordenada coordenada = Consola.elegirCoordenada();
            try {
                robot = new Robot(zona, orientacion, coordenada);
            } catch (IllegalArgumentException e) {
                System.out.println("ERROR: " + e.getMessage());
            }
        } while (robot == null);
        controladorRobot = new ControladorRobot(robot);
        Consola.mostrarRobot(controladorRobot);
    }

    private static void ejecutarComando() {
        if (controladorRobot == null) {
            System.out.println("ERROR: Primero debes crear un robot.");
        } else {
            try {
                controladorRobot.ejecutar(Consola.elegirComando());
            } catch (RobotExcepcion e) {
                System.out.println("ERROR: " + e.getMessage());
            }
            Consola.mostrarRobot(controladorRobot);
        }
    }

    public static void main(String[] args) {
        int opcion;
        do {
            opcion = Consola.elegirOpcion();
            ejecutarOpcion(opcion);
        } while (opcion != SALIR);
        Consola.despedirse();
    }
}
