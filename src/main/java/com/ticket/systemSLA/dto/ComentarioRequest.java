package com.ticket.systemSLA.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ComentarioRequest(
        @NotBlank(message = "O autor é obrigatório") String autor,
        @NotBlank(message = "O texto é obrigatório")
        @Size(max = 2000, message = "O texto deve ter no máximo 2000 caracteres") String texto
) {}