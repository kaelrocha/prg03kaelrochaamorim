package br.com.ifba.usuario.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;

import br.com.ifba.usuario.entity.Usuario;
import br.com.ifba.usuario.service.UsuarioIService;
import java.util.List;
import java.util.Optional;

@Controller
@RequiredArgsConstructor
public class UsuarioController implements UsuarioIController {

    private final UsuarioIService service;

    @Override
    public void save(Usuario usuario) {
        service.save(usuario);
    }

    @Override
    public void cadastrar(Usuario usuario, String confirmarSenha) {
        service.cadastrar(usuario, confirmarSenha);
    }

    @Override
    public boolean autenticar(String login, String senha) {
        return service.autenticar(login, senha);
    }

    @Override
    public Optional<String> nomeUsuarioAutenticado(String login, String senha) {
        return service.nomeUsuarioAutenticado(login, senha);
    }

    @Override
    public Usuario update(Usuario usuario) {
        return service.update(usuario);
    }

    @Override
    public void delete(Usuario usuario) {
        service.delete(usuario);
    }

    @Override
    public List<Usuario> findAll() {
        return service.findAll();
    }

    @Override
    public List<Usuario> findByNome(String texto) {
        return service.findByNome(texto);
    }
}
