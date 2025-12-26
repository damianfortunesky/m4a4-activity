package com.activity.m4a4;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.activity.m4a4.chain.SoporteAvanzado;
import com.activity.m4a4.chain.SoporteBasico;
import com.activity.m4a4.chain.SoporteHandler;
import com.activity.m4a4.chain.SoporteManager;
import com.activity.m4a4.modelo.Severidad;
import com.activity.m4a4.modelo.Ticket;
import com.activity.m4a4.observer.BillingObserver;
import com.activity.m4a4.observer.EmailObserver;
import com.activity.m4a4.observer.SlackObserver;
import com.activity.m4a4.servicedesk.HelpDesk;
import com.activity.m4a4.strategy.EstrategiaSla;
import com.activity.m4a4.strategy.SlaPremium;

@SpringBootApplication
public class M4a4Application implements CommandLineRunner {

	@Override
    public void run(String... args) {

        Ticket ticket = new Ticket("No funciona el servidor", Severidad.ALTA);

        // Strategy
        EstrategiaSla estrategiaSla = new SlaPremium();

        // Chain of Responsibility
        SoporteHandler basico = new SoporteBasico();
        SoporteHandler avanzado = new SoporteAvanzado();
        SoporteHandler manager = new SoporteManager();

        basico.setSiguiente(avanzado);
        avanzado.setSiguiente(manager);

        // HelpDesk
        HelpDesk helpDesk = new HelpDesk(estrategiaSla, basico);

        // Observer
        helpDesk.registrarObservador(new EmailObserver());
        helpDesk.registrarObservador(new SlackObserver());
        helpDesk.registrarObservador(new BillingObserver());

        helpDesk.procesarTicket(ticket);
    }

	public static void main(String[] args) {
		SpringApplication.run(M4a4Application.class, args);
	}

}
