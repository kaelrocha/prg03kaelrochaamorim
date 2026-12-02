# Atividade 24 — Lombok e Log

Usei Lombok em `Usuario` para gerar os acessores e os construtores. A igualdade continua baseada no login. A senha fica fora de `toString()` e da igualdade. Mantive o setter do ID em `PersistenceEntity` porque o DAO em memória dos testes usa esse método para simular o ID do banco.

O Spring continua injetando as dependências pelo construtor. Agora o Lombok gera os construtores de `UsuarioService` e `UsuarioController` a partir dos campos `final`.

## Resultado do diff

A saída de `git diff --stat fb0b221^ fb0b221` mostra **119 linhas removidas** e **83 adicionadas**, com redução de 36 linhas. Nenhum arquivo de `src/test/` aparece no diff.

```text
 prg03kaelrochaamorim/.gitignore                    |   1 +
 prg03kaelrochaamorim/pom.xml                       |  22 ++++
 .../infrastructure/entity/PersistenceEntity.java   |   7 +-
 .../com/ifba/login/view/TelaCadastroUsuario.java   |   5 +-
 .../java/br/com/ifba/login/view/TelaLogin.java     |   9 +-
 .../ifba/usuario/controller/UsuarioController.java |   7 +-
 .../java/br/com/ifba/usuario/entity/Usuario.java   | 130 +++++----------------
 .../repository/UsuarioRepositoryAdapter.java       |   3 +
 .../com/ifba/usuario/service/UsuarioService.java   |  12 +-
 .../src/main/resources/application.properties      |   6 +-
 10 files changed, 83 insertions(+), 119 deletions(-)
```

## Testes e logs

A suíte passou com 54 testes, zero falhas e zero erros. Também verifiquei que o login abre pelo Spring e que o getter gerado funciona. O arquivo `log-verificacao.txt` registra a execução com dados de teste em H2. Ele mostra o cadastro concluído, o login duplicado e uma falha de persistência nos níveis DEBUG, INFO, WARN e ERROR, sem senhas.
