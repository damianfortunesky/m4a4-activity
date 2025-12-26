package com.activity.m4a4.chain;

import com.activity.m4a4.modelo.Severidad;
import com.activity.m4a4.modelo.Ticket;

public class SoporteBasico extends SoporteHandler {

    @Override
    public void manejar(Ticket ticket) {
        if (ticket.getSeveridad() == Severidad.BAJA) {
            System.out.println("Soporte Básico resolvió el ticket.");
        } else if (siguiente != null) {
            siguiente.manejar(ticket);
        }
    }
}