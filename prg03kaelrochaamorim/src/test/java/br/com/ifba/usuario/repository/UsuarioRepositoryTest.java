package br.com.ifba.usuario.repository;

import br.com.ifba.ProjetoApplication;
import br.com.ifba.usuario.entity.Usuario;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.boot.builder.SpringApplicationBuilder;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class UsuarioRepositoryTest {

    @Test
    void buscarAtivosPorNome_filtraEOrdenaSemDiferenciarMaiusculas() {
        try (var contexto = new SpringApplicationBuilder(ProjetoApplication.class)
                .run("--spring.datasource.url=jdbc:h2:mem:atividade23;MODE=PostgreSQL",
                        "--spring.datasource.username=sa", "--spring.datasource.password=",
                        "--spring.jpa.show-sql=false")) {
            var repository = contexto.getBean(UsuarioRepository.class);
            var inativo = usuario("Aline Silva", "aline");
            inativo.setAtivo(false);
            repository.saveAll(List.of(usuario("Beatriz silva", "beatriz"),
                    usuario("ana Silva", "ana"), inativo, usuario("Bruno Lima", "bruno")));

            assertTrue(repository.existsByLogin("ana"));
            assertFalse(repository.existsByLogin("inexistente"));
            assertEquals(List.of("ana", "beatriz"), repository.buscarAtivosPorNome("SILVA")
                    .stream().map(Usuario::getLogin).toList());
        }
    }

    private Usuario usuario(String nome, String login) {
        return new Usuario(nome, null, login, "123456");
    }
}
