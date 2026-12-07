package com.ticket.systemSLA.service;

import com.ticket.systemSLA.dto.TicketRequest;
import com.ticket.systemSLA.model.HistoricoTicket;
import com.ticket.systemSLA.model.PrioridadeTicket;
import com.ticket.systemSLA.model.StatusTicket;
import com.ticket.systemSLA.model.Ticket;
import com.ticket.systemSLA.repository.HistoricoTicketRepository;
import com.ticket.systemSLA.repository.TicketRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@SpringBootTest
class TicketServiceTransacaoTest {

    @Autowired
    private TicketService service;

    @Autowired
    private TicketRepository ticketRepository;

    @MockitoBean
    private HistoricoTicketRepository historicoRepository;

    @Test
    void naoAlteraStatusQuandoFalhaAoGravarHistorico() {
        Ticket ticket = service.criar(new TicketRequest(
                "Sem acesso ao e-mail", null, "Maria", PrioridadeTicket.ALTA));

        when(historicoRepository.save(any(HistoricoTicket.class)))
                .thenThrow(new RuntimeException("falha simulada no banco"));

        assertThatThrownBy(() -> service.atualizarStatus(ticket.getId(), StatusTicket.EM_ANDAMENTO))
                .hasMessage("falha simulada no banco");

        Ticket noBanco = ticketRepository.findById(ticket.getId()).orElseThrow();
        assertThat(noBanco.getStatus()).isEqualTo(StatusTicket.ABERTO);
    }
}
