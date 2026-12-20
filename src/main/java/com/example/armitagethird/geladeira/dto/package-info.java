/**
 * CONTRATO DA API (DTO — Data Transfer Object) — o formato do JSON que entra e sai.
 *
 * A entidade {@code Food} é o espelho da tabela; estes records são o espelho da API. Separar os
 * dois impede que o cliente mande campos que não deveria (como o {@code id}) e que uma mudança
 * no banco quebre quem consome a API.
 *
 * ✅ PODE morar aqui: records de entrada (com Bean Validation) e de saída.
 * ⛔ NÃO PODE morar aqui: regra de negócio ou acesso ao banco.
 */
package com.example.armitagethird.geladeira.dto;
