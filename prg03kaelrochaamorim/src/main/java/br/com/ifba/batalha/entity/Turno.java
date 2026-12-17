package br.com.ifba.batalha.entity;

import br.com.ifba.infrastructure.entity.PersistenceEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;

@Entity
@Table(name = "turno")
public class Turno extends PersistenceEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "batalha_id", nullable = false)
    private Batalha batalha;

    @Getter
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "participacao_id", nullable = false)
    private Participacao atacante;

    @Getter
    private int numero;

    @Getter
    @Column(name = "vida_alvo", nullable = false)
    private int vidaAlvo;

    protected Turno() {
    }

    Turno(Batalha batalha, Participacao atacante, int numero, int vidaAlvo) {
        this.batalha = batalha;
        this.atacante = atacante;
        this.numero = numero;
        this.vidaAlvo = vidaAlvo;
    }
}
