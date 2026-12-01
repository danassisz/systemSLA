package com.ticket.systemSLA.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "historico_tickets")
public class HistoricoTicket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "ticket_id", nullable = false)
    private Ticket ticket;

    @Column(nullable = false)
    private String campo;

    private String valorAnterior;

    @Column(nullable = false)
    private String valorNovo;

    @Column(nullable = false)
    private LocalDateTime alteradoEm;
}