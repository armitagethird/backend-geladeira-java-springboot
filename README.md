# Geladeira API

API REST para controlar os alimentos de uma geladeira, feita com Java e Spring Boot.

Cadastrar um alimento que já existe não cria duplicata: a quantidade é somada e fica valendo
a validade que vence primeiro.

## Stack

Java 17 · Spring Boot 4 · Spring Data JPA · PostgreSQL 18 · Flyway · Bean Validation ·
JUnit 5 · Mockito · Testcontainers

## Endpoints

| Método | Rota | Descrição |
|---|---|---|
| `GET` | `/food` | lista os alimentos |
| `GET` | `/food/{id}` | busca um alimento |
| `POST` | `/food` | cadastra ou soma a um alimento existente |
| `PUT` | `/food/{id}` | atualiza nome, validade e quantidade |
| `DELETE` | `/food/{id}` | remove um alimento |

Os erros voltam no formato ProblemDetail (`400`, `404` e `409`). Exemplos prontos de
requisição em [`geladeira.http`](geladeira.http).

## Como rodar

Pré-requisitos: JDK 17+ e um PostgreSQL com o banco `geladeira`.

1. Crie um arquivo `.env` na raiz:

   ```properties
   GELADEIRA_DB_USER=geladeira_app
   GELADEIRA_DB_PASSWORD=sua_senha
   ```

2. Suba a aplicação:

   ```bash
   ./mvnw spring-boot:run
   ```

O Flyway cria as tabelas na primeira execução, e a API sobe em `http://localhost:8080`.

## Testes

```bash
./mvnw test
```

Precisa do Docker aberto: os testes de banco sobem um PostgreSQL temporário com Testcontainers.

---

**Romero Saraiva** · [github.com/armitagethird](https://github.com/armitagethird)
