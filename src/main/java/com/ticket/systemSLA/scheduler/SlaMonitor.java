package com.ticket.systemSLA.scheduler;

import com.ticket.systemSLA.model.Ticket;
import com.ticket.systemSLA.service.TicketService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

@Slf4j
@Component


public class SlaMonitor {

    private final TicketService service;

    public SlaMonitor(TicketService service) {
        this.service = service;
    }

    @Scheduled(fixedRate = 60_000) // a cada 1 minuto
    public void verificarAtrasos() {
        List<Ticket> atrasados = service.listarAtrasados();
        if (atrasados.isEmpty()) {
            return;
        }
        log.warn("{} chamado(s) com SLA vencido", atrasados.size());
        atrasados.forEach(t -> log.warn("Ticket #{} ({}) venceu em {}",
                t.getId(), t.getPrioridade(), t.getPrazoSla()));
    }
}
