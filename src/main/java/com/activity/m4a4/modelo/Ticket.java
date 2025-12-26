package com.activity.m4a4.modelo;

public class Ticket {

    private final String descripcion;
    private final Severidad severidad;

    public Ticket(String descripcion, Severidad severidad) {
        this.descripcion = descripcion;
        this.severidad = severidad;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public Severidad getSeveridad() {
        return severidad;
    }
}