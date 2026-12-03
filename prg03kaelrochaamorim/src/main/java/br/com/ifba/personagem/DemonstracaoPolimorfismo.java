package br.com.ifba.personagem;

import br.com.ifba.personagem.entity.Guerreiro;
import br.com.ifba.personagem.entity.Mago;
import br.com.ifba.personagem.entity.PersonagemService;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class DemonstracaoPolimorfismo {

    public static void main(String[] args) {
        var guerreiro = new Guerreiro("Thalor", 2);
        var mago = new Mago("Elyria", 2);

        log.info("Dano do guerreiro: {}", PersonagemService.processarDano(guerreiro));
        log.info("Dano do mago: {}", PersonagemService.processarDano(mago));
    }
}
