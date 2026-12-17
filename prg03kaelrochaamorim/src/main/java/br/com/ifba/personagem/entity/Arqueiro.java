package br.com.ifba.personagem.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("ARQUEIRO")
public class Arqueiro extends Personagem {

    protected Arqueiro() {
    }

    public Arqueiro(String nome) {
        super(nome);
    }
    
public Arqueiro(String nome, int nivelInicial) {
    super(nome, nivelInicial);
}

    @Override
    public int calcularDano() {
        return getNivel() * 12; // arqueiro fica no meio termo
    }
}
