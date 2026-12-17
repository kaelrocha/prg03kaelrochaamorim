package br.com.ifba.personagem.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("MAGO")
public class Mago extends Personagem {

    protected Mago() {
    }

    public Mago(String nome) {
        super(nome);
    }
    
public Mago(String nome, int nivelInicial) {
    super(nome, nivelInicial);
}

    @Override
    public int calcularDano() {
        return getNivel() * 15; // mago tem o maior dano mágico
    }
}
