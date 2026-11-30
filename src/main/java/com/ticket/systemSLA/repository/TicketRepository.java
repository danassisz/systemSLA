package com.ticket.systemSLA.repository;

import com.ticket.systemSLA.model.StatusTicket;
import com.ticket.systemSLA.model.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

public interface TicketRepository extends JpaRepository<Ticket, Long> {

    List<Ticket> findByStatusInAndPrazoSlaBefore(Collection<StatusTicket> status,
                                                 LocalDateTime data);
}