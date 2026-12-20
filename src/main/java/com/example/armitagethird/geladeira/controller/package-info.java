/**
 * CAMADA DE BORDA (Controller) — o único lugar do projeto que sabe que HTTP existe.
 *
 * A função dela é TRADUÇÃO, não decisão: pega o que chegou pela rede (URL, cabeçalho, JSON no
 * corpo), transforma em objeto Java, entrega pro service, pega a resposta e transforma de volta
 * em JSON + código de status. Só isso.
 *
 * ✅ PODE morar aqui: mapeamento de rota, leitura de path/query/body, código HTTP de resposta,
 *    validação de FORMATO da entrada ("veio número onde eu esperava número?").
 * ⛔ NÃO PODE morar aqui: regra de negócio, SQL, chamada direta ao repository pulando o service.
 *
 * ⚠️ TESTE DE CHEIRO (usa esse quando estiver na dúvida de onde põe o código): se amanhã o
 * sistema deixasse de ser web e virasse um app de linha de comando, o que teria que ser jogado
 * fora? Só o que está NESTE pacote. Se o service também quebrasse, é porque HTTP vazou pra
 * dentro da regra — e aí a regra deixou de ser testável sem subir um servidor.
 *
 * 🏷️ NOME do papel: Adapter (adaptador) — a camada que converte o mundo de fora no vocabulário
 *    de dentro. Em arquitetura hexagonal chamam de "porta de entrada".
 */
package com.example.armitagethird.geladeira.controller;
