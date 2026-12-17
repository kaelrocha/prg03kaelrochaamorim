package br.com.ifba.batalha.entity;

import br.com.ifba.infrastructure.entity.PersistenceEntity;
import br.com.ifba.personagem.entity.Personagem;
import br.com.ifba.personagem.entity.PersonagemService;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "batalha")
public class Batalha extends PersistenceEntity {

    @OneToMany(mappedBy = "batalha", cascade = CascadeType.ALL)
    @OrderBy("id ASC")
    private List<Participacao> participacoes = new ArrayList<>();

    @OneToMany(mappedBy = "batalha", cascade = CascadeType.ALL)
    @OrderBy("numero ASC")
    private List<Turno> turnos = new ArrayList<>();

    protected Batalha() {
    }

    public Batalha(Personagem primeiro, Personagem segundo, int vidaInicial) {
        Objects.requireNonNull(primeiro);
        Objects.requireNonNull(segundo);
        if (primeiro == segundo || (primeiro.getId() != null && primeiro.getId().equals(segundo.getId()))) {
            throw new IllegalArgumentException("A batalha precisa de dois personagens diferentes.");
        }
        if (vidaInicial <= 0) {
            throw new IllegalArgumentException("A vida inicial deve ser positiva.");
        }
        participacoes.add(new Participacao(this, primeiro, vidaInicial));
        participacoes.add(new Participacao(this, segundo, vidaInicial));
    }

    public boolean terminou() {
        return participacoes.stream().anyMatch(participacao -> participacao.getVida() == 0);
    }

    public Turno realizarTurno() {
        if (terminou()) {
            throw new IllegalStateException("A batalha já terminou.");
        }
        int indiceAtacante = turnos.size() % 2;
        Participacao atacante = participacoes.get(indiceAtacante);
        Participacao alvo = participacoes.get(1 - indiceAtacante);
        int dano = PersonagemService.processarDano(atacante.getPersonagem());
        alvo.receberDano(dano);
        var turno = new Turno(this, atacante, turnos.size() + 1, alvo.getVida());
        turnos.add(turno);
        return turno;
    }

    public List<Participacao> getParticipacoes() {
        return Collections.unmodifiableList(participacoes);
    }

    public List<Turno> getTurnos() {
        return Collections.unmodifiableList(turnos);
    }
}
