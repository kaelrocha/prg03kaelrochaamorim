package br.com.ifba.usuario.repository;

import br.com.ifba.usuario.entity.Usuario;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    Optional<Usuario> findByLogin(String login);

    boolean existsByLogin(String login);

    List<Usuario> findByNomeLikeIgnoreCase(String padrao);

    @Query("""
            select u from Usuario u
            where u.ativo = true
              and lower(u.nome) like lower(concat('%', :trecho, '%'))
            order by lower(u.nome), u.id
            """)
    List<Usuario> buscarAtivosPorNome(@Param("trecho") String trecho);
}
