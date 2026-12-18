package br.com.ifba.usuario.repository;

import br.com.ifba.ProjetoApplication;
import br.com.ifba.usuario.controller.UsuarioIController;
import br.com.ifba.usuario.entity.Usuario;
import br.com.ifba.usuario.exception.UsuarioInvalidoException;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.springframework.boot.builder.SpringApplicationBuilder;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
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

    @Test
    void cadastrarEAutenticar_consultaOUsuarioGravado() {
        try (var contexto = new SpringApplicationBuilder(ProjetoApplication.class)
                .run("--spring.datasource.url=jdbc:h2:mem:revisaoLogin;MODE=PostgreSQL",
                        "--spring.datasource.username=sa", "--spring.datasource.password=")) {
            var controller = contexto.getBean(UsuarioIController.class);
            var usuario = new Usuario("Ana Souza", "12345678901", "ana", "123456");
            usuario.setDataNascimento("01/01/2000");
            usuario.setTelefone("77999999999");
            usuario.setEmail("ana@example.com");

            assertThrows(UsuarioInvalidoException.class, () -> controller.cadastrar(usuario, "654321"));
            assertFalse(controller.autenticar("ana", "123456"));

            controller.cadastrar(usuario, "123456");

            assertTrue(controller.autenticar("ana", "123456"));
            assertFalse(controller.autenticar("ana", "654321"));
            assertFalse(controller.autenticar("outro", "123456"));
            assertEquals(Optional.of("Ana Souza"), controller.nomeUsuarioAutenticado("ana", "123456"));
            assertTrue(controller.nomeUsuarioAutenticado("ana", "654321").isEmpty());
        }
    }

    private Usuario usuario(String nome, String login) {
        return new Usuario(nome, null, login, "123456");
    }
}
