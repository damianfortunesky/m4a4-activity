package com.activity.m4a4.observer;

import com.activity.m4a4.modelo.Ticket;

public class SlackObserver implements ObservadorSoporte {

    @Override
    public void notificar(Ticket ticket) {
        System.out.println("Mensaje enviado a Slack.");
    }
}