package org.iesalandalus.programacion.robot.modelo;

import java.util.Objects;

public class Robot {

    private Zona zona;
    private Orientacion orientacion;
    private Coordenada coordenada;

    public Robot() {
        this(new Zona());
    }

    public Robot(Zona zona) {
        this(zona, Orientacion.NORTE);
    }

    public Robot(Zona zona, Orientacion orientacion) {
        this(zona, orientacion, Objects.requireNonNull(zona, "La zona no puede ser nula.").getCentro());
    }

    public Robot(Zona zona, Orientacion orientacion, Coordenada coordenada) {
        setZona(zona);
        setOrientacion(orientacion);
        setCoordenada(coordenada);
    }

    public Robot(Robot robot) {
        Objects.requireNonNull(robot, "El robot no puede ser nulo.");
        // Zona, Orientacion y Coordenada son inmutables, así que no hay aliasing
        zona = robot.getZona();
        orientacion = robot.getOrientacion();
        coordenada = robot.getCoordenada();
    }

    public Zona getZona() {
        return zona;
    }

    private void setZona(Zona zona) {
        this.zona = Objects.requireNonNull(zona, "La zona no puede ser nula.");
    }

    public Orientacion getOrientacion() {
        return orientacion;
    }

    private void setOrientacion(Orientacion orientacion) {
        this.orientacion = Objects.requireNonNull(orientacion, "La orientación no puede ser nula.");
    }

    public Coordenada getCoordenada() {
        return coordenada;
    }

    private void setCoordenada(Coordenada coordenada) {
        Objects.requireNonNull(coordenada, "La coordenada no puede ser nula.");
        if (!zona.pertenece(coordenada)) {
            throw new IllegalArgumentException("La coordenada no pertenece a la zona.");
        }
        this.coordenada = coordenada;
    }

    public void avanzar() throws RobotExcepcion {
        int x = coordenada.x();
        int y = coordenada.y();
        Coordenada nuevaCoordenada = switch (orientacion) {
            case NORTE -> new Coordenada(x, y + 1);
            case NORESTE -> new Coordenada(x + 1, y + 1);
            case ESTE -> new Coordenada(x + 1, y);
            case SURESTE -> new Coordenada(x + 1, y - 1);
            case SUR -> new Coordenada(x, y - 1);
            case SUROESTE -> new Coordenada(x - 1, y - 1);
            case OESTE -> new Coordenada(x - 1, y);
            case NOROESTE -> new Coordenada(x - 1, y + 1);
        };
        if (!zona.pertenece(nuevaCoordenada)) {
            throw new RobotExcepcion("No se puede avanzar, ya que se sale de la zona.");
        }
        coordenada = nuevaCoordenada;
    }

    public void girarALaDerecha() {
        int total = Orientacion.values().length;
        orientacion = Orientacion.values()[(orientacion.ordinal() + 1) % total];
    }

    public void girarALaIzquierda() {
        int total = Orientacion.values().length;
        orientacion = Orientacion.values()[(orientacion.ordinal() + total - 1) % total];
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Robot that)) return false;
        return Objects.equals(zona, that.zona) && orientacion == that.orientacion
                && Objects.equals(coordenada, that.coordenada);
    }

    @Override
    public int hashCode() {
        return Objects.hash(zona, orientacion, coordenada);
    }

    @Override
    public String toString() {
        return String.format("Robot[zona=%s, orientacion=%s, coordenada=%s]", zona, orientacion, coordenada);
    }
}
