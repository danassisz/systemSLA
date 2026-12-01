package com.ticket.systemSLA.controller;

import com.ticket.systemSLA.dto.ComentarioRequest;
import com.ticket.systemSLA.dto.ComentarioResponse;
import com.ticket.systemSLA.model.Comentario;
import com.ticket.systemSLA.service.ComentarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tickets/{ticketId}/comentarios")
public class ComentarioController {

    private final ComentarioService service;

    public ComentarioController(ComentarioService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ComentarioResponse adicionar(@PathVariable Long ticketId,
                                        @Valid @RequestBody ComentarioRequest request) {
        Comentario comentario = service.adicionar(ticketId, request);
        return ComentarioResponse.from(comentario);
    }

    @GetMapping
    public List<ComentarioResponse> listar(@PathVariable Long ticketId) {
        return service.listar(ticketId).stream().map(ComentarioResponse::from).toList();
    }
}