package br.com.ifba.personagem.entity;

import br.com.ifba.infrastructure.entity.PersistenceEntity;
import br.com.ifba.usuario.entity.Usuario;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

@Entity
@Table(name = "personagem")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipo", length = 20)
public abstract class Personagem extends PersistenceEntity {

    @Column(nullable = false, length = 100)
    private String nome;

    @Column(nullable = false)
    private int nivel;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @OneToMany(mappedBy = "personagem", cascade = CascadeType.ALL)
    @OrderBy("id ASC")
    private List<Item> inventario = new ArrayList<>();

    @ManyToMany
    @JoinTable(name = "personagem_tecnica",
            joinColumns = @JoinColumn(name = "personagem_id"),
            inverseJoinColumns = @JoinColumn(name = "tecnica_id"))
    private Set<Tecnica> tecnicas = new HashSet<>();

    protected Personagem() {
    }

    public Personagem(String nome) {
        this(nome, 1);
    }
    
// sobrecarga: permite definir o nível inicial
    public Personagem(String nome, int nivelInicial) {
        this.nome = nome;
        this.nivel = nivelInicial;
    }

    public void vincularAoUsuario(Usuario usuario) {
        this.usuario = Objects.requireNonNull(usuario, "O usuário do personagem é obrigatório.");
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public void adicionarItem(Item item) {
        item.vincularAoPersonagem(this);
        if (!inventario.contains(item)) {
            inventario.add(item);
        }
    }

    public List<Item> getInventario() {
        return Collections.unmodifiableList(inventario);
    }

    public int quantidadeItens() {
        return inventario.size();
    }

    public void aprenderTecnica(Tecnica tecnica) {
        tecnicas.add(Objects.requireNonNull(tecnica));
    }

    public Set<Tecnica> getTecnicas() {
        return Collections.unmodifiableSet(tecnicas);
    }

    // método abstrato: cada filha decide sua própria fórmula de dano
    public abstract int calcularDano();
}
