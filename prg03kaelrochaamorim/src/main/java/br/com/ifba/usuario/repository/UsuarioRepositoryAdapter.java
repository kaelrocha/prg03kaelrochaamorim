package br.com.ifba.usuario.repository;

import br.com.ifba.infrastructure.exception.PersistenciaException;
import br.com.ifba.usuario.dao.UsuarioIDao;
import br.com.ifba.usuario.entity.Usuario;
import br.com.ifba.usuario.exception.UsuarioNaoEncontradoException;
import java.util.List;
import java.util.function.Supplier;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class UsuarioRepositoryAdapter implements UsuarioIDao {

    private final UsuarioRepository repository;

    public UsuarioRepositoryAdapter(UsuarioRepository repository) {
        this.repository = repository;
    }

    @Override
    public void save(Usuario usuario) {
        acessar("salvar usuário", () -> repository.save(usuario));
    }

    @Override
    public Usuario update(Usuario usuario) {
        return acessar("atualizar usuário", () -> repository.save(usuario));
    }

    @Override
    public void delete(Usuario usuario) {
        acessar("excluir usuário", () -> {
            repository.delete(usuario);
            return null;
        });
    }

    @Override
    public Usuario findById(Long id) {
        return acessar("buscar usuário por id", () -> repository.findById(id)).orElse(null);
    }

    @Override
    public List<Usuario> findAll() {
        return acessar("listar usuários", repository::findAll);
    }

    @Override
    public Usuario findByLogin(String login) {
        return acessar("buscar usuário por login", () -> repository.findByLogin(login))
                .orElseThrow(() -> new UsuarioNaoEncontradoException(login));
    }

    @Override
    public List<Usuario> findByNome(String texto) {
        return acessar("buscar usuários por nome",
                () -> repository.findByNomeLikeIgnoreCase("%" + texto + "%"));
    }

    @Override
    public boolean existsByLogin(String login) {
        return acessar("verificar login", () -> repository.existsByLogin(login));
    }

    private <T> T acessar(String operacao, Supplier<T> acao) {
        try {
            return acao.get();
        } catch (DataAccessException ex) {
            log.error("Falha ao {} ({}).", operacao, ex.getClass().getSimpleName());
            throw new PersistenciaException(operacao, ex);
        }
    }
}
