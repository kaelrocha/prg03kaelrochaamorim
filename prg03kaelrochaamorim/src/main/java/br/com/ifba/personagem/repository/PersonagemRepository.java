package br.com.ifba.personagem.repository;

import br.com.ifba.personagem.entity.Personagem;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonagemRepository extends JpaRepository<Personagem, Long> {

    List<Personagem> findByUsuario_IdOrderByIdAsc(Long usuarioId);
}
