package br.com.ifba.personagem.entity;

import br.com.ifba.infrastructure.entity.PersistenceEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;

@Entity
@Table(name = "tecnica")
public class Tecnica extends PersistenceEntity {

    @Getter
    @Column(nullable = false, length = 100)
    private String nome;

    protected Tecnica() {
    }

    public Tecnica(String nome) {
        this.nome = nome;
    }
}
