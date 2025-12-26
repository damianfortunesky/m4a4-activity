package com.activity.m4a4.chain;

import com.activity.m4a4.modelo.Ticket;

public class SoporteManager extends SoporteHandler {

    @Override
    public void manejar(Ticket ticket) {
        System.out.println("Manager resolvió el ticket crítico.");
    }
}