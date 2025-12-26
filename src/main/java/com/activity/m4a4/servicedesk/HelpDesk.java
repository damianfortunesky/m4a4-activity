package com.activity.m4a4.servicedesk;

import java.util.ArrayList;
import java.util.List;

import com.activity.m4a4.chain.SoporteHandler;
import com.activity.m4a4.modelo.Ticket;
import com.activity.m4a4.strategy.EstrategiaSla;
import com.activity.m4a4.observer.ObservadorSoporte;

public class HelpDesk {

    private final EstrategiaSla estrategiaSla;
    private final SoporteHandler handler;
    private final List<ObservadorSoporte> observadores = new ArrayList<>();

    public HelpDesk(EstrategiaSla estrategiaSla, SoporteHandler handler) {
        this.estrategiaSla = estrategiaSla;
        this.handler = handler;
    }

    public void registrarObservador(ObservadorSoporte observador) {
        observadores.add(observador);
    }

    public void procesarTicket(Ticket ticket) {

        int horas = estrategiaSla.calcularHorasEstimadas();
        System.out.println("SLA estimado: " + horas + " horas.");

        handler.manejar(ticket);

        notificarObservadores(ticket);
    }

    private void notificarObservadores(Ticket ticket) {
        observadores.forEach(o -> o.notificar(ticket));
    }
}