# 🧊 Geladeira API

> API REST para controle de alimentos em uma geladeira — construída para exercitar, ponta a ponta, os idiomas do Spring Boot com PostgreSQL: arquitetura em camadas, migrations versionadas e regra de negócio no lugar certo.

![Java](https://img.shields.io/badge/Java-17-ED8B00)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.1.1-6DB33F)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-18-4169E1)
![Flyway](https://img.shields.io/badge/Flyway-migrations-CC0200)
![Maven](https://img.shields.io/badge/Maven-wrapper-C71A36)

---

## Sobre

Projeto de estudo com escopo pequeno de propósito: em vez de um CRUD gerado, a ideia foi
**fazer cada decisão conscientemente** e ser capaz de defender todas elas.

O domínio é simples — alimentos numa geladeira — mas ele carrega uma regra de negócio real:
cadastrar um alimento que **já existe** não cria uma duplicata, e sim **soma a quantidade**
ao registro existente, preservando a validade mais próxima de vencer.

## Stack

| Camada | Tecnologia |
|---|---|
| Linguagem | Java 17 |
| Framework | Spring Boot 4.1.1 (Spring MVC + Spring Data JPA) |
| Persistência | PostgreSQL 18 · Hibernate |
| Versionamento de schema | Flyway |
| Build | Maven (via wrapper) |

## Arquitetura

Organização **package by layer**, com dependências fluindo em uma única direção.

```mermaid
flowchart LR
    CLI[Cliente HTTP] --> CT[FoodController<br/><i>borda / tradução</i>]
    CT --> SV[FoodService<br/><i>regra de negócio</i>]
    SV --> RP[FoodRepository<br/><i>persistência</i>]
    RP --> DB[(PostgreSQL)]
```

| Camada | Responsabilidade | O que **não** entra |
|---|---|---|
| `controller` | traduzir HTTP ↔ objeto Java | regra de negócio, SQL |
| `service` | as decisões do domínio | nada de HTTP ou servlet |
| `repository` | fronteira com o banco | lógica de negócio |
| `model` | a entidade `Food` — atravessa todas as camadas | — |

## Regra de negócio

O `POST /food` **não é um insert cego**:

1. procura um alimento com o mesmo nome, **ignorando maiúsculas e minúsculas**;
2. **não existe** → cria o registro;
3. **já existe** → soma a quantidade recebida à existente e, se a validade que chegou vencer
   **antes** da atual, adota a nova.

O passo 3 é uma decisão de domínio: numa geladeira, o dado existe para avisar antes de estragar —
mostrar a data mais distante esconderia o item que vai vencer primeiro.

## Endpoints

| Método | Rota | Descrição | Resposta |
|---|---|---|---|
| `GET` | `/food` | lista todos os alimentos | `200` · `Food[]` |
| `POST` | `/food` | cria **ou** soma ao existente | `200` · `Food` |
| `DELETE` | `/food/{id}` | remove pelo id | `200` |

```http
POST /food
Content-Type: application/json

{
  "name": "Leite integral",
  "expirationDate": "2026-09-10T00:00:00",
  "quantity": 2
}
```

As requisições prontas estão versionadas em [`geladeira/geladeira.http`](geladeira/geladeira.http) —
executáveis direto pela IDE, sem depender de collection externa.

## Como rodar

**Pré-requisitos:** JDK 17+ e PostgreSQL 18 no ar.

**1. Banco e usuário dedicado** (a aplicação nunca conecta como superusuário):

```sql
CREATE USER geladeira_app WITH PASSWORD 'sua_senha';
CREATE DATABASE geladeira OWNER geladeira_app;
```

**2. Credenciais**, num arquivo `.env` na raiz do módulo (fora do versionamento):

```properties
GELADEIRA_DB_USER=geladeira_app
GELADEIRA_DB_PASSWORD=sua_senha
```

**3. Subir:**

```bash
cd geladeira
./mvnw spring-boot:run        # Windows: .\mvnw.cmd spring-boot:run
```

O Flyway cria o schema na primeira execução. A API sobe em `http://localhost:8080`.

## Decisões técnicas

**Flyway como dono do schema, Hibernate como conferente.**
`spring.jpa.hibernate.ddl-auto=validate` — o schema nasce de migrations versionadas em SQL,
e a aplicação **se recusa a subir** se as entidades divergirem do banco. `ddl-auto=update`
altera o schema sem histórico e sem revisão; não é aceitável fora de um sandbox.

**Configuração externalizada, segredo nunca no repositório.**
O `application.yml` declara `${GELADEIRA_DB_PASSWORD}` e o valor vem de `.env` local ou de
variável de ambiente real em produção — o mesmo arquivo funciona nos dois lugares, sem perfil
condicional.

**A invariante também vive no banco.**
`CHECK (quantity >= 0)` na migration. A validação na aplicação protege contra bugs do próprio
código; a do banco protege contra qualquer outro caminho de escrita.

**Injeção por construtor, campos `final`.**
Sem `@Autowired` em atributo: a dependência fica explícita, imutável e testável sem container.

**`Optional` como tipo de retorno do repository.**
`Optional<Food> findByNameIgnoreCase(String)` coloca a possível ausência **na assinatura**,
em vez de deixá-la como surpresa em tempo de execução.

## Próximos passos

Reconhecidos como ausentes — e por quê:

- [ ] **Bean Validation** (`@Valid`, `@Positive`) — hoje uma entrada inválida chega ao banco e
      volta como `500`; o correto é `400` na borda, antes da persistência
- [ ] **DTOs de entrada e saída** — a entidade é exposta direto na API, o que acopla o contrato
      REST ao schema do banco
- [ ] **Índice `UNIQUE (lower(name))`** — a unicidade por nome hoje é garantida só pela
      aplicação, não pelo banco
- [ ] **Testes** — JUnit para a regra de merge, `@DataJpaTest` para o repository
- [ ] **Docker Compose** — subir banco e aplicação em um comando

---

**Romero Saraiva** · [github.com/armitagethird](https://github.com/armitagethird)
