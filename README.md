# prg03kaelrochaamorim

Projeto para a conclusão da matéria de POO do Curso de ADS do IFBA

[Diagrama de classes do RPG](DIAGRAMA.md)

## Executar no NetBeans

Abra o módulo `prg03kaelrochaamorim` e use **Run Project**. O NetBeans executa `ProjetoApplication` e abre o login. Para abrir a listagem de usuários diretamente, execute `Main.java` com **Run File**.

Para usar o PostgreSQL, crie `application-local.properties` ao lado do `pom.xml`. Preencha `spring.datasource.username` e `spring.datasource.password` com os dados da sua conexão. Se usar outro endereço, defina também `spring.datasource.url`. O endereço padrão é `jdbc:postgresql://localhost:5432/prg03`. O arquivo local fica fora do Git.



31/08/2026 - Fazendo alterações e confirmando com Pull Request.

28/09/2026 - Sobrecarga de construtores em Personagem:
"Personagem(String nome)" cria um personagem novo, sempre no nível 1, padrão
para quem está começando. "Personagem(String nome, int nivelInicial)" existe
para quando um personagem precisa nascer já em um nível diferente de 1, como ao importar
uma save antiga ou criar um personagem de teste em nível avançado.

06/10/2026 - Busca por List vs Map:
Com dez usuários, buscar com um "for" na "List" ou consultar o "Map" são praticamente
instantâneos, a diferença é imperceptível. Com dez mil usuários, o "for" precisa
percorrer em média metade da lista a cada busca (fica cada vez mais lento conforme
a lista cresce), enquanto o "Map" continua respondendo na mesma velocidade, porque
acessa direto pela chave (hash), sem precisar varrer nada.

