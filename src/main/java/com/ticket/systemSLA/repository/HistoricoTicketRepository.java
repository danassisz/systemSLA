package com.ticket.systemSLA.repository;

import com.ticket.systemSLA.model.HistoricoTicket;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HistoricoTicketRepository extends JpaRepository<HistoricoTicket, Long> {



    List<HistoricoTicket> findByTicketIdOrderByAlteradoEmAsc(Long ticketId);
}