# Atividade 23 — Spring Data JPA

Troquei o DAO manual por um repositório Spring Data. O serviço continua usando `UsuarioIDao`. Como o contrato antigo tem assinaturas diferentes das do `JpaRepository`, um adaptador encaminha as chamadas e preserva o funcionamento dos testes em memória.

O `existsByLogin` impede um novo cadastro com um login que já existe. A consulta com `@Query` busca usuários ativos por trecho do nome, ignora maiúsculas e minúsculas e devolve o resultado em ordem de nome.

O Flyway continua aplicando as migrations e o Hibernate confere a estrutura do banco com `ddl-auto=validate`.

## Linhas removidas

A saída abaixo é de `git diff --stat e39ba09^ e39ba09`. Foram **358 linhas removidas** no commit da migração.

```text
 README.md                                          |   2 +-
 prg03kaelrochaamorim/pom.xml                       |  36 +++++--
 .../br/com/ifba/infrastructure/dao/GenericDao.java | 104 -------------------
 .../com/ifba/infrastructure/dao/GenericIDao.java   |  21 ----
 .../br/com/ifba/infrastructure/util/JPAUtil.java   |  53 ----------
 .../java/br/com/ifba/usuario/dao/UsuarioDao.java   |  51 ----------
 .../java/br/com/ifba/usuario/dao/UsuarioIDao.java  |  24 ++++-
 .../ifba/usuario/repository/UsuarioRepository.java |  25 +++++
 .../repository/UsuarioRepositoryAdapter.java       |  73 ++++++++++++++
 .../com/ifba/usuario/service/UsuarioService.java   |   3 +
 .../src/main/resources/application.properties      |  11 +--
 .../ifba/infrastructure/dao/GenericDaoTest.java    | 110 ---------------------
 .../usuario/repository/UsuarioRepositoryTest.java  |  36 +++++++
 .../usuario/service/UsuarioLoginDuplicadoTest.java |  24 +++++
 14 files changed, 215 insertions(+), 358 deletions(-)
```

## Testes

Passaram **54 testes**. Os 52 testes anteriores que continuam aplicáveis foram preservados. Retirei os cinco casos do `GenericDaoTest`, que exercitavam o controle manual do `EntityManager` na classe removida, e acrescentei os testes de login duplicado e da consulta JPQL.
