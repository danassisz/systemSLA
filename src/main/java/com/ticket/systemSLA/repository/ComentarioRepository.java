package com.ticket.systemSLA.repository;

import com.ticket.systemSLA.model.Comentario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ComentarioRepository extends JpaRepository<Comentario, Long> {



    List<Comentario> findByTicketIdOrderByCriadoEmAsc(Long ticketId);
}