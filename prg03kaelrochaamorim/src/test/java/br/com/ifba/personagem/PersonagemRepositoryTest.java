package br.com.ifba.personagem;

import br.com.ifba.ProjetoApplication;
import br.com.ifba.batalha.entity.Batalha;
import br.com.ifba.batalha.entity.Participacao;
import br.com.ifba.batalha.entity.Turno;
import br.com.ifba.personagem.entity.Arqueiro;
import br.com.ifba.personagem.entity.CategoriaItem;
import br.com.ifba.personagem.entity.Guerreiro;
import br.com.ifba.personagem.entity.Item;
import br.com.ifba.personagem.entity.Mago;
import br.com.ifba.personagem.entity.Personagem;
import br.com.ifba.personagem.entity.Tecnica;
import br.com.ifba.personagem.repository.PersonagemRepository;
import br.com.ifba.usuario.entity.Usuario;
import br.com.ifba.usuario.repository.UsuarioRepository;
import jakarta.persistence.EntityManagerFactory;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.boot.builder.SpringApplicationBuilder;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PersonagemRepositoryTest {

    @Test
    void usuarioPodeRecuperarSeusPersonagensSemMisturarComOutraConta() {
        try (var contexto = new SpringApplicationBuilder(ProjetoApplication.class)
                .run("--spring.datasource.url=jdbc:h2:mem:personagens;MODE=PostgreSQL",
                        "--spring.datasource.username=sa", "--spring.datasource.password=")) {
            var usuarios = contexto.getBean(UsuarioRepository.class);
            var personagens = contexto.getBean(PersonagemRepository.class);
            var jogador = usuarios.save(new Usuario("Jogador", null, "jogador", "exemplo"));
            var outroJogador = usuarios.save(new Usuario("Outro jogador", null, "outro", "exemplo"));

            var guerreiro = new Guerreiro("Thalor", 2);
            guerreiro.vincularAoUsuario(jogador);
            var maga = new Mago("Elyria", 1);
            maga.vincularAoUsuario(jogador);
            var arqueiro = new Arqueiro("Kael", 1);
            arqueiro.vincularAoUsuario(outroJogador);
            personagens.saveAll(List.of(guerreiro, maga, arqueiro));

            var personagensDoJogador = personagens.findByUsuario_IdOrderByIdAsc(jogador.getId());
            assertEquals(List.of("Thalor", "Elyria"),
                    personagensDoJogador.stream().map(Personagem::getNome).toList());
            assertEquals(List.of(20, 15),
                    personagensDoJogador.stream().map(Personagem::calcularDano).toList());
            assertEquals(List.of("Kael"), personagens.findByUsuario_IdOrderByIdAsc(outroJogador.getId())
                    .stream().map(Personagem::getNome).toList());

            var entidade = contexto.getBean(EntityManagerFactory.class);
            verificarInventarioTecnicasEBatalha(entidade, guerreiro.getId(), maga.getId());
        }
    }

    private void verificarInventarioTecnicasEBatalha(EntityManagerFactory entidade,
            Long guerreiroId, Long magaId) {
        Long batalhaId = entidade.callInTransaction(banco -> {
            var guerreiro = banco.find(Personagem.class, guerreiroId);
            var maga = banco.find(Personagem.class, magaId);
            var arma = new CategoriaItem("Arma");
            var tecnica = new Tecnica("Concentração");
            banco.persist(arma);
            banco.persist(tecnica);
            guerreiro.adicionarItem(new Item("Espada", 150, arma));
            guerreiro.adicionarItem(new Item("Machado", 200, arma));
            guerreiro.aprenderTecnica(tecnica);
            maga.aprenderTecnica(tecnica);

            var batalha = new Batalha(guerreiro, maga, 30);
            batalha.realizarTurno();
            banco.persist(batalha);
            return batalha.getId();
        });

        entidade.runInTransaction(banco -> {
            var batalha = banco.find(Batalha.class, batalhaId);
            assertEquals(1, batalha.getTurnos().size());
            while (!batalha.terminou()) {
                batalha.realizarTurno();
            }
        });

        entidade.runInTransaction(banco -> {
            var guerreiro = banco.find(Personagem.class, guerreiroId);
            var maga = banco.find(Personagem.class, magaId);
            assertEquals(List.of("Espada", "Machado"),
                    guerreiro.getInventario().stream().map(Item::getNome).toList());
            assertEquals(List.of("Arma", "Arma"), guerreiro.getInventario().stream()
                    .map(item -> item.getCategoria().getNome()).toList());
            assertEquals(guerreiro.getInventario().getFirst().getCategoria().getId(),
                    guerreiro.getInventario().getLast().getCategoria().getId());
            assertEquals(0, maga.quantidadeItens());
            assertEquals(List.of("Concentração"),
                    guerreiro.getTecnicas().stream().map(Tecnica::getNome).toList());
            assertEquals(guerreiro.getTecnicas().iterator().next().getId(),
                    maga.getTecnicas().iterator().next().getId());

            var batalha = banco.find(Batalha.class, batalhaId);
            assertTrue(batalha.terminou());
            assertEquals(List.of(guerreiroId, magaId), batalha.getParticipacoes().stream()
                    .map(participacao -> participacao.getPersonagem().getId()).toList());
            assertEquals(List.of(15, 0), batalha.getParticipacoes().stream()
                    .map(Participacao::getVida).toList());
            assertEquals(List.of(1, 2, 3), batalha.getTurnos().stream().map(Turno::getNumero).toList());
            assertEquals(List.of(guerreiroId, magaId, guerreiroId), batalha.getTurnos().stream()
                    .map(turno -> turno.getAtacante().getPersonagem().getId()).toList());
            assertEquals(List.of(10, 15, 0),
                    batalha.getTurnos().stream().map(Turno::getVidaAlvo).toList());
        });
    }
}
