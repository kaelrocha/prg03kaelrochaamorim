/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.personagem.entity;

import br.com.ifba.infrastructure.entity.PersistenceEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "item")
public class Item extends PersistenceEntity {

    @Column(nullable = false, length = 100)
    private String nome;
    private int valor;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "personagem_id", nullable = false)
    private Personagem personagem;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "categoria_id")
    private CategoriaItem categoria;

    public Item() {
    }

    public Item(String nome, int valor) {
        this(nome, valor, null);
    }

    public Item(String nome, int valor, CategoriaItem categoria) {
        this.nome = nome;
        this.valor = valor;
        this.categoria = categoria;
    }

    void vincularAoPersonagem(Personagem personagem) {
        if (this.personagem != null && this.personagem != personagem) {
            throw new IllegalStateException("O item já pertence a um personagem.");
        }
        this.personagem = personagem;
    }

    public CategoriaItem getCategoria() {
        return categoria;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getValor() {
        return valor;
    }

    public void setValor(int valor) {
        this.valor = valor;
    }
}
