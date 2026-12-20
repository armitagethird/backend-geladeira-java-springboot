/**
 * CAMADA DE PERSISTÊNCIA (Repository) — a fronteira com o banco de dados.
 *
 * Traduz objeto Java ↔ linha de tabela, e é a única camada autorizada a falar com o banco.
 *
 * 🏷️ NOME: Repository Pattern. A ideia é que o resto do sistema peça "me dá o Food de id 7"
 *    sem NUNCA saber se aquilo veio de PostgreSQL, de um arquivo CSV ou de um HashMap em
 *    memória. É por isso que a peça é uma INTERFACE: a interface é o contrato, e a
 *    implementação por trás é trocável sem que ninguém acima perceba.
 * 🏷️ NOME do princípio: "programar para a interface, não para a implementação".
 *
 * ⚠️ A PEGADINHA QUE MAIS PEGA INICIANTE NO SPRING: aqui você escreve SÓ a interface e NUNCA
 * escreve a implementação. Nenhuma classe `FoodRepositoryImpl`. O Spring Data JPA lê a
 * interface em tempo de execução e FABRICA a classe concreta sozinho, a partir do nome dos
 * métodos. `findByNome(String nome)` vira `SELECT * FROM food WHERE nome = ?` sem você
 * escrever uma linha de SQL.
 * 🏷️ NOME do truque: Proxy dinâmico. 🏷️ NOME da convenção de nomes: Query Methods / Derived Queries.
 *
 * 🦀 PONTE RUST: é o teu módulo de acesso a dados com `sqlx`. A diferença brutal é que no
 *    `sqlx` você escreve a query e o macro confere contra o banco em tempo de COMPILAÇÃO;
 *    aqui você escreve o NOME do método e o framework escreve a query em tempo de EXECUÇÃO.
 *    Menos código, e um erro que só aparece quando a aplicação sobe.
 */
package com.example.armitagethird.geladeira.repository;
