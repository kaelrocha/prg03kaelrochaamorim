package br.com.ifba.batalha.entity;

import br.com.ifba.infrastructure.entity.PersistenceEntity;
import br.com.ifba.personagem.entity.Personagem;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;

@Entity
@Table(name = "participacao")
public class Participacao extends PersistenceEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "batalha_id", nullable = false)
    private Batalha batalha;

    @Getter
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "personagem_id", nullable = false)
    private Personagem personagem;

    @Getter
    private int vida;

    protected Participacao() {
    }

    Participacao(Batalha batalha, Personagem personagem, int vidaInicial) {
        this.batalha = batalha;
        this.personagem = personagem;
        this.vida = vidaInicial;
    }

    void receberDano(int dano) {
        vida = Math.max(0, vida - dano);
    }
}
