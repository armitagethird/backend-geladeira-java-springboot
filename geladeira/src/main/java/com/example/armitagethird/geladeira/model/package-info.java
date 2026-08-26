/**
 * MODELO DE DOMÍNIO (Model / Entity) — os SUBSTANTIVOS do sistema: as coisas que existem.
 *
 * Numa geladeira existem alimentos; então existe um `Food`. Se amanhã existirem prateleiras,
 * nasce um `Prateleira`. A pergunta que define esta pasta é: "que coisas o meu sistema
 * precisa lembrar que existem?".
 *
 * ⚠️ Diferente das outras três, esta NÃO é uma camada da fila — é o dado que atravessa todas
 * elas. Por isso ninguém "depende do model": todo mundo usa o model.
 *
 * ⚠️ No Módulo 7 as classes daqui ganham {@code @Entity} e passam a ser o espelho de uma
 * TABELA do banco. A regra de tradução é literal:
 *      1 classe = 1 tabela · 1 objeto = 1 linha · 1 campo = 1 coluna
 * 🏷️ NOME do mapeamento: ORM (Object-Relational Mapping).
 * 🏷️ ⚠️ E aqui moram três nomes que iniciante confunde e entrevistador cobra:
 *      • JPA      = a ESPECIFICAÇÃO (a interface oficial do Java pra ORM). Só define o contrato.
 *      • Hibernate= a IMPLEMENTAÇÃO da JPA que o Spring Boot usa por padrão. Faz o trabalho.
 *      • Spring Data JPA = a camada do Spring que fica EM CIMA da JPA pra você escrever menos.
 *    Os três aparecem no mesmo projeto e não são sinônimos.
 *
 * 📌 NOTA DE FUTURO: quando o controller começar a devolver JSON, o objeto que sai NÃO deve ser
 *    esta entidade — deve ser um DTO (Data Transfer Object), uma classe espelho só com os
 *    campos que podem ser expostos. Devolver a entidade direto vaza estrutura de banco pra
 *    fora e, no dia em que houver senha ou dado sensível, vaza o dado junto.
 */
package com.example.armitagethird.geladeira.model;
