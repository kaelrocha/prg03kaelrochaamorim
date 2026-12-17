# Diagrama de classes do RPG

```mermaid
classDiagram
    direction LR
    Usuario "1" -- "0..*" Personagem : possui
    Personagem "1" -- "0..*" Item : guarda no inventário
    CategoriaItem "0..1" -- "0..*" Item : classifica
    Personagem "0..*" -- "0..*" Tecnica : aprende
    Batalha "1" -- "2" Participacao : reúne
    Personagem "1" -- "0..*" Participacao : luta
    Batalha "1" -- "0..*" Turno : registra
    Participacao "1" -- "0..*" Turno : ataca

    Personagem <|-- Guerreiro
    Personagem <|-- Mago
    Personagem <|-- Arqueiro
```

`Participacao` liga um personagem à batalha e guarda sua vida naquele duelo. `Turno` registra quem atacou, a ordem da jogada e a vida que sobrou ao adversário. Um item pode ficar sem categoria.

As oito associações têm mapeamento JPA. As três setas de herança ficam fora dessa contagem.
