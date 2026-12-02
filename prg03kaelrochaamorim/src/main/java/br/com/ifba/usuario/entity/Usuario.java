package br.com.ifba.usuario.entity;

import br.com.ifba.infrastructure.entity.PersistenceEntity;
import br.com.ifba.personagem.entity.Personagem;
import br.com.ifba.usuario.interfaces.Autenticavel;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

// Classe de dominio que representa um Usuario do sistema
@Entity
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = "senha")
@EqualsAndHashCode(onlyExplicitlyIncluded = true, callSuper = false)
@Table(name = "usuario")
public class Usuario extends PersistenceEntity implements Autenticavel {

    @Getter
    @Setter
    private String nome;

    @Column(unique = true)
    @Getter
    @Setter
    private String cpf;

    @Getter
    @Setter
    private String genero;

    @Column(name = "data_nascimento")
    @Getter
    @Setter
    private String dataNascimento;

    @Getter
    @Setter
    private String telefone;

    // UNIQUE criado na migration V3
    @Column(unique = true)
    @Getter
    @Setter
    private String email;

    @Column(unique = true, nullable = false)
    @Getter
    @Setter
    @EqualsAndHashCode.Include
    private String login;

    @Column(nullable = false)
    @Getter
    @Setter
    private String senha;

    // Coluna criada na migration V2
    @Column(nullable = false)
    @Getter
    @Setter
    private boolean ativo = true;

    @Transient
    @Getter
    @Setter
    private Personagem personagem;

    // Construtor com atributos
    public Usuario(String nome, String cpf, String login, String senha) {
        this.nome = nome;
        this.cpf = cpf;
        this.login = login;
        this.senha = senha;
    }

    @Override
    public boolean autenticar(String login, String senha) {
        return this.login.equals(login) && this.senha.equals(senha);
    }
}
