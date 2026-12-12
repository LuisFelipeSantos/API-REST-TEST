package com.exemplo.tarefas;

public class TarefaNaoEncontradaException extends RuntimeException {
    public TarefaNaoEncontradaException(Long id) { super("Tarefa " + id + " não encontrada"); }
}
