package com.exemplo.tarefas;

import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/tarefas")
public class TarefaController {
    private final TarefaRepository repository;

    public TarefaController(TarefaRepository repository) { this.repository = repository; }

    @GetMapping
    public List<Tarefa> listar() { return repository.findAll(); }

    @GetMapping("/{id}")
    public Tarefa buscar(@PathVariable Long id) { return encontrar(id); }

    @PostMapping
    public ResponseEntity<Tarefa> criar(@Valid @RequestBody TarefaRequest request) {
        Tarefa tarefa = repository.save(new Tarefa(request.titulo(), request.descricao(), Boolean.TRUE.equals(request.concluida())));
        return ResponseEntity.created(URI.create("/api/tarefas/" + tarefa.getId())).body(tarefa);
    }

    @PutMapping("/{id}")
    public Tarefa atualizar(@PathVariable Long id, @Valid @RequestBody TarefaRequest request) {
        Tarefa tarefa = encontrar(id);
        tarefa.setTitulo(request.titulo());
        tarefa.setDescricao(request.descricao());
        tarefa.setConcluida(Boolean.TRUE.equals(request.concluida()));
        return repository.save(tarefa);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        repository.delete(encontrar(id));
        return ResponseEntity.noContent().build();
    }

    private Tarefa encontrar(Long id) {
        return repository.findById(id).orElseThrow(() -> new TarefaNaoEncontradaException(id));
    }
}
