package com.activity.m4a4.observer;

import com.activity.m4a4.modelo.Ticket;

public class EmailObserver implements ObservadorSoporte {

    @Override
    public void notificar(Ticket ticket) {
        System.out.println("Email enviado por ticket resuelto.");
    }
}