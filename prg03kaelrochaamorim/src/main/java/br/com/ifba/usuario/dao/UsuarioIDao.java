package br.com.ifba.usuario.dao;

import br.com.ifba.usuario.entity.Usuario;
import br.com.ifba.usuario.exception.UsuarioNaoEncontradoException;
import java.util.List;

public interface UsuarioIDao {

    void save(Usuario usuario);

    Usuario update(Usuario usuario);

    void delete(Usuario usuario);

    Usuario findById(Long id);

    List<Usuario> findAll();

    Usuario findByLogin(String login);

    List<Usuario> findByNome(String texto);

    default boolean existsByLogin(String login) {
        try {
            return findByLogin(login) != null;
        } catch (UsuarioNaoEncontradoException ex) {
            return false;
        }
    }
}
