package br.com.ifba.personagem.entity;

import br.com.ifba.infrastructure.entity.PersistenceEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;

@Entity
@Table(name = "categoria_item")
public class CategoriaItem extends PersistenceEntity {

    @Getter
    @Column(nullable = false, length = 80)
    private String nome;

    protected CategoriaItem() {
    }

    public CategoriaItem(String nome) {
        this.nome = nome;
    }
}
