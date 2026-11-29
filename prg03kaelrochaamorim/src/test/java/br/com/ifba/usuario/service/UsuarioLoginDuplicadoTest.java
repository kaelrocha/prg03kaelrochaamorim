package br.com.ifba.usuario.service;

import br.com.ifba.usuario.entity.Usuario;
import br.com.ifba.usuario.exception.UsuarioInvalidoException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class UsuarioLoginDuplicadoTest {

    @Test
    void save_rejeitaSegundoUsuarioComMesmoLogin() {
        var dao = new FakeUsuarioDao();
        var service = new UsuarioService(dao);
        service.save(new Usuario("Ana Souza", null, "ana", "123456"));

        var erro = assertThrows(UsuarioInvalidoException.class,
                () -> service.save(new Usuario("Outra Ana", null, "ana", "abcdef")));

        assertEquals("O login já está em uso.", erro.getMessage());
        assertEquals(1, dao.findAll().size());
        assertEquals("Ana Souza", dao.findByLogin("ana").getNome());
    }
}
