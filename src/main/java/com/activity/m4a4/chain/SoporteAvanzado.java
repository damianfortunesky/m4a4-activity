package com.activity.m4a4.chain;

import com.activity.m4a4.modelo.Severidad;
import com.activity.m4a4.modelo.Ticket;

public class SoporteAvanzado extends SoporteHandler {

    @Override
    public void manejar(Ticket ticket) {
        if (ticket.getSeveridad() == Severidad.MEDIA) {
            System.out.println("Soporte Avanzado resolvió el ticket.");
        } else if (siguiente != null) {
            siguiente.manejar(ticket);
        }
    }
}