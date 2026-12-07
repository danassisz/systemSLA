package com.ticket.systemSLA.service;

import com.ticket.systemSLA.dto.TicketRequest;
import com.ticket.systemSLA.exception.TransicaoInvalida;
import com.ticket.systemSLA.model.*;
import com.ticket.systemSLA.repository.HistoricoTicketRepository;
import com.ticket.systemSLA.repository.TicketRepository;
import com.ticket.systemSLA.exception.RecursoNaoEncontrado;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.time.LocalDateTime;
import java.util.List;

    @Service
public class TicketService {

    private final TicketRepository repository;
    private final HistoricoTicketRepository historicoRepository;


    private static final List<StatusTicket> STATUS_PENDENTES =
            List.of(StatusTicket.ABERTO, StatusTicket.EM_ANDAMENTO);

    public TicketService(TicketRepository repository,  HistoricoTicketRepository historicoRepository) {
        this.repository = repository;
        this.historicoRepository = historicoRepository;
    }

    @Transactional

    public Ticket criar(TicketRequest request) {
        LocalDateTime agora = LocalDateTime.now();

        Ticket ticket = new Ticket();
        ticket.setTitulo(request.titulo());
        ticket.setDescricao(request.descricao());
        ticket.setSolicitante(request.solicitante());
        ticket.setPrioridade(request.prioridade());
        ticket.setStatus(StatusTicket.ABERTO);
        ticket.setCriadoEm(agora);
        ticket.setPrazoSla(agora.plusHours(request.prioridade().getHorasSla()));

        Ticket salvo = repository.save(ticket);
        registrarHistorico(salvo, "status", null, StatusTicket.ABERTO.name());
        return salvo;
    }

    public Ticket buscarPorId(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new RecursoNaoEncontrado("Ticket " + id + " não encontrado"));
    }

    public List<Ticket> listar() {
        return repository.findAll();
    }

    @Transactional
    public Ticket atualizarStatus(Long id, StatusTicket novoStatus) {
        Ticket ticket = buscarPorId(id);
        StatusTicket anterior = ticket.getStatus();

        if (!ticket.getStatus().podeIrPara(novoStatus)) {
            throw new TransicaoInvalida (
                    "Não é possível mudar de " + ticket.getStatus() + " para " + novoStatus);
        }

        ticket.setStatus(novoStatus);
        if (novoStatus == StatusTicket.RESOLVIDO) {
            ticket.setResolvidoEm(LocalDateTime.now());
        }
        if (novoStatus == StatusTicket.EM_ANDAMENTO) {
            ticket.setResolvidoEm(null); // chamado reaberto
        }
        Ticket salvo = repository.save(ticket);
        registrarHistorico(salvo, "status", anterior.name(), novoStatus.name());
        return salvo;
    }
    public List<Ticket> listarAtrasados () {
        return repository.findByStatusInAndPrazoSlaBefore(STATUS_PENDENTES, LocalDateTime.now());
    }
        public List<HistoricoTicket> listarHistorico(Long ticketId) {
            buscarPorId(ticketId); // garante 404 se o ticket não existir
            return historicoRepository.findByTicketIdOrderByAlteradoEmAsc(ticketId);
        }
    private void registrarHistorico(Ticket ticket, String campo,
                                    String anterior, String novo) {
        HistoricoTicket h = new HistoricoTicket();
        h.setTicket(ticket);
        h.setCampo(campo);
        h.setValorAnterior(anterior);
        h.setValorNovo(novo);
        h.setAlteradoEm(LocalDateTime.now());
        historicoRepository.save(h);
    }

}