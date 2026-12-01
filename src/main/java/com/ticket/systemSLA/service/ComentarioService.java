package com.ticket.systemSLA.service;

import com.ticket.systemSLA.dto.ComentarioRequest;
import com.ticket.systemSLA.model.Comentario;
import com.ticket.systemSLA.model.Ticket;
import com.ticket.systemSLA.repository.ComentarioRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ComentarioService {

    private final ComentarioRepository repository;
    private final TicketService ticketService;

    public ComentarioService(ComentarioRepository repository, TicketService ticketService) {
        this.repository = repository;
        this.ticketService = ticketService;
    }

    public Comentario adicionar(Long ticketId, ComentarioRequest request) {
        Ticket ticket = ticketService.buscarPorId(ticketId);

        Comentario comentario = new Comentario();
        comentario.setTicket(ticket);
        comentario.setAutor(request.autor());
        comentario.setTexto(request.texto());
        comentario.setCriadoEm(LocalDateTime.now());

        return repository.save(comentario);
    }

    public List<Comentario> listar(Long ticketId) {
        ticketService.buscarPorId(ticketId); // garante 404
        return repository.findByTicketIdOrderByCriadoEmAsc(ticketId);
    }
}