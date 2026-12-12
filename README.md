# Tarefas API

API REST em Java para criar, consultar, atualizar e excluir tarefas. Projeto de portfólio com Spring Boot 4.2, Spring Data JPA, validação de entrada e banco H2 em memória.

## Requisitos

- JDK 17 ou superior
- Maven 3.6.3 ou superior

## Executar

No Windows deste computador, clique duas vezes em `iniciar-api.cmd`. Deixe a janela aberta enquanto usa a API.

Ou, com Java e Maven configurados no terminal:

```bash
mvn spring-boot:run
```

A API fica disponível em `http://localhost:8080`. Os dados são apagados quando a aplicação é encerrada.

## Endpoints

| Método | Rota | Ação |
| --- | --- | --- |
| GET | `/api/tarefas` | Lista tarefas |
| GET | `/api/tarefas/{id}` | Busca uma tarefa |
| POST | `/api/tarefas` | Cria uma tarefa |
| PUT | `/api/tarefas/{id}` | Atualiza uma tarefa |
| DELETE | `/api/tarefas/{id}` | Exclui uma tarefa |

### Criar tarefa

```bash
curl -X POST http://localhost:8080/api/tarefas -H "Content-Type: application/json" -d '{"titulo":"Estudar Java","descricao":"Praticar API REST","concluida":false}'
```

Resposta: status `201 Created`, cabeçalho `Location` e a tarefa criada em JSON. Um título vazio retorna `400`; um ID inexistente retorna `404`.

## Publicar no GitHub

Na pasta `tarefas-api`, execute:

```bash
git init
git add .
git commit -m "Cria API REST de tarefas"
```

Crie um repositório vazio no GitHub e siga os comandos mostrados por ele para adicionar o remoto e enviar a branch.
