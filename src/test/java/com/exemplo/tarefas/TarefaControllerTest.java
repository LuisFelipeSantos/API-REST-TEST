package com.exemplo.tarefas;

import java.lang.reflect.Proxy;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TarefaControllerTest {
    @Test
    void atualizaTarefaExistente() {
        Tarefa tarefa = new Tarefa("Antes", null, false);
        AtomicReference<Tarefa> salva = new AtomicReference<>();
        TarefaRepository repository = repository(tarefa, salva);

        Tarefa atualizada = new TarefaController(repository)
            .atualizar(1L, new TarefaRequest("Depois", "Descrição", true));

        assertEquals("Depois", atualizada.getTitulo());
        assertEquals("Descrição", atualizada.getDescricao());
        assertTrue(atualizada.isConcluida());
        assertSame(tarefa, salva.get());
    }

    @Test
    void sinalizaTarefaInexistente() {
        TarefaRepository repository = repository(null, new AtomicReference<>());
        assertThrows(TarefaNaoEncontradaException.class,
            () -> new TarefaController(repository).buscar(99L));
    }

    private TarefaRepository repository(Tarefa tarefa, AtomicReference<Tarefa> salva) {
        return (TarefaRepository) Proxy.newProxyInstance(
            TarefaRepository.class.getClassLoader(), new Class<?>[] { TarefaRepository.class },
            (proxy, method, args) -> switch (method.getName()) {
                case "findById" -> Optional.ofNullable(tarefa);
                case "save" -> { salva.set((Tarefa) args[0]); yield args[0]; }
                default -> throw new UnsupportedOperationException(method.getName());
            });
    }
}
