/**
 * CAMADA DE REGRA DE NEGÓCIO (Service) — o coração do sistema.
 *
 * É a única camada que responde "POR QUÊ". O controller responde "como entra e como sai";
 * o repository responde "onde fica guardado"; o service responde "o que o negócio manda fazer".
 *
 * ✅ PODE morar aqui: as decisões do domínio ("alimento vencido não pode ser consumido",
 *    "não dá pra tirar 3 unidades se só existem 2"), a orquestração de vários repositories
 *    numa operação só, e o controle de transação (@Transactional, Módulo 7).
 * ⛔ NÃO PODE morar aqui: @RequestMapping, ResponseEntity, códigos HTTP, nada de servlet.
 *    O service não sabe — e não pode saber — que existe uma web na frente dele.
 *
 * ⚠️ SINAL DE ALERTA: service que só repassa a chamada pro repository (`return repo.findAll()`
 * e nada mais) é o que chamam de "delegate puro". Não é errado em si, mas significa uma de duas
 * coisas: ou a regra ainda não foi escrita, ou ela vazou pro controller. Vale conferir qual.
 *
 * 🏷️ NOME do princípio: SRP — Single Responsibility Principle, o "S" do SOLID. Cada classe tem
 *    UM motivo pra mudar. O controller muda quando a API muda; o service muda quando a REGRA
 *    muda; o repository muda quando o BANCO muda. Três motivos, três classes.
 */
package com.example.armitagethird.geladeira.service;
