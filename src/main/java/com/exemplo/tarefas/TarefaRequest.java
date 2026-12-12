package com.exemplo.tarefas;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TarefaRequest(
    @NotBlank @Size(max = 120) String titulo,
    @Size(max = 1000) String descricao,
    Boolean concluida
) {}
