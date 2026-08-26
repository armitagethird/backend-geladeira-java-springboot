/**
 * PACOTE RAIZ da aplicação — e isto não é detalhe de organização, é regra de funcionamento.
 *
 * ⚠️ A classe anotada com {@code @SpringBootApplication} (GeladeiraApplication) TEM que morar
 * aqui, no pacote mais alto, porque o Spring varre a partir do pacote dela PARA BAIXO atrás das
 * classes que ele deve gerenciar. Se ela estivesse dentro de .../controller, o Spring nunca
 * enxergaria .../service nem .../repository, e a aplicação subiria vazia — sem erro nenhum.
 * 🏷️ NOME do mecanismo: Component Scan (varredura de componentes).
 *
 * ══════ O FLUXO DE UMA REQUISIÇÃO ══════
 * (decorar estas duas linhas vale mais do que decorar anotação)
 *
 *   HTTP  →  controller  →  service  →  repository  →  banco
 *              (borda)      (regra)     (persistência)
 *   HTTP  ←  controller  ←  service  ←  repository  ←  banco
 *
 * A seta só aponta pra DIREITA. O controller conhece o service; o service conhece o repository;
 * o repository não conhece ninguém. Nunca o contrário — repository chamando controller é
 * dependência circular, e é sempre sintoma de regra que foi parar na camada errada.
 *
 * 🏷️ NOME da organização: Arquitetura em Camadas (Layered Architecture).
 * 🏷️ NOME do princípio por trás: Separation of Concerns — cada camada tem UM motivo pra mudar.
 * 🏷️ NOME do jeito que você dividiu as pastas: "package by layer" (pasta por camada). Existe a
 *    alternativa "package by feature" (uma pasta `food` com as 4 classes dentro). As duas são
 *    defensáveis; package by layer é o que a maior parte dos projetos Spring do mercado usa, e
 *    é o que o entrevistador espera ver. Você escolheu certo pro momento.
 *
 * ⚠️ O `model` fica FORA dessa fila de propósito: ele não é um degrau da escada, ele é o dado
 * que ATRAVESSA os quatro degraus. Controller recebe, service decide, repository grava — e o
 * que passa de mão em mão é um objeto do model.
 */
package com.example.armitagethird.geladeira;
