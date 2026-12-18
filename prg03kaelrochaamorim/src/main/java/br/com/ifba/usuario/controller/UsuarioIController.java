package br.com.ifba.usuario.controller;

import br.com.ifba.usuario.entity.Usuario;
import java.util.List;
import java.util.Optional;

public interface UsuarioIController {

    void save(Usuario usuario);

    void cadastrar(Usuario usuario, String confirmarSenha);

    boolean autenticar(String login, String senha);
    Optional<String> nomeUsuarioAutenticado(String login, String senha);

    Usuario update(Usuario usuario);

    void delete(Usuario usuario);

    List<Usuario> findAll();

    List<Usuario> findByNome(String texto);
}
