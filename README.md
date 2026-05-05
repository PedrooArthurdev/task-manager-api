# task-manager-api

API REST para gerenciamento de tarefas desenvolvida em Java com Spring Boot.

## Tecnologias

- Java 19
- Spring Boot 4.0.6
- Spring Data JPA / Hibernate
- H2 Database (em memória)
- Maven

## Como rodar

Pré-requisitos: Java 17+ e Maven instalados.

```bash
git clone https://github.com/PedrooArthurdev/task-manager-api.git
cd task-manager-api
```

Windows:
```bash
mvnw.cmd spring-boot:run
```

Linux/Mac:
```bash
./mvnw spring-boot:run
```

A API sobe em `http://localhost:8080`.

## Endpoints

| Método | Rota | Descrição |
|--------|------|-----------|
| GET | `/api/tasks` | Lista todas as tarefas |
| GET | `/api/tasks?status=PENDENTE` | Filtra por status |
| GET | `/api/tasks/{id}` | Busca tarefa por ID |
| POST | `/api/tasks` | Cria nova tarefa |
| PUT | `/api/tasks/{id}` | Atualiza tarefa |
| DELETE | `/api/tasks/{id}` | Remove tarefa |

Status aceitos: `PENDENTE`, `EM_ANDAMENTO`, `CONCLUIDA`.

## Exemplos

Criar tarefa:
```http
POST /api/tasks
Content-Type: application/json

{
  "titulo": "Estudar Spring Boot",
  "descricao": "Assistir aulas da Alura"
}
```

Atualizar status:
```http
PUT /api/tasks/1
Content-Type: application/json

{
  "titulo": "Estudar Spring Boot",
  "descricao": "Assistir aulas da Alura",
  "status": "EM_ANDAMENTO"
}
```

## Console H2

Com a aplicação rodando, acesse `http://localhost:8080/h2-console`.

- JDBC URL: `jdbc:h2:mem:taskdb`
- User: `sa`
- Password: *(vazio)*

## Estrutura

```
controller   recebe e responde as requisições HTTP
service      contém as regras de negócio
repository   acessa o banco de dados
model        representa as entidades
```
