package com.ticket.systemSLA.dto;

import com.ticket.systemSLA.model.HistoricoTicket;

import java.time.LocalDateTime;

public record HistoricoResponse(
        String campo,
        String valorAnterior,
        String valorNovo,
        LocalDateTime alteradoEm
) {
    public static HistoricoResponse from(HistoricoTicket h) {
        return new HistoricoResponse(h.getCampo(), h.getValorAnterior(),
                h.getValorNovo(), h.getAlteradoEm());
    }
}