package br.com.ifba.personagem.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("GUERREIRO")
public class Guerreiro extends Personagem {

    protected Guerreiro() {
    }

    public Guerreiro(String nome) {
        super(nome);
    }
    
public Guerreiro(String nome, int nivelInicial) {
    super(nome, nivelInicial);
}

    @Override
    public int calcularDano() {
        return getNivel() * 10; // guerreiro bate forte no corpo a corpo
    }
}
