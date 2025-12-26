package com.activity.m4a4.chain;

import com.activity.m4a4.modelo.Ticket;

public abstract class SoporteHandler {

    protected SoporteHandler siguiente;

    public void setSiguiente(SoporteHandler siguiente) {
        this.siguiente = siguiente;
    }

    public abstract void manejar(Ticket ticket);
}