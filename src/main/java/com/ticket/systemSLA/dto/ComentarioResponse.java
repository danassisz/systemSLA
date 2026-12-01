package com.ticket.systemSLA.dto;

import com.ticket.systemSLA.model.Comentario;

import java.time.LocalDateTime;

public record ComentarioResponse(
        Long id,
        Long ticketId,
        String autor,
        String texto,
        LocalDateTime criadoEm
) {
    public static ComentarioResponse from(Comentario c) {
        return new ComentarioResponse(c.getId(), c.getTicket().getId(),
                c.getAutor(), c.getTexto(), c.getCriadoEm());
    }
}