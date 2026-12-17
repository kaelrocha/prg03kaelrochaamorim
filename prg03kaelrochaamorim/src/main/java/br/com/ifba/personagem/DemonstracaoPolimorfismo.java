package br.com.ifba.personagem;

import br.com.ifba.batalha.entity.Batalha;
import br.com.ifba.personagem.entity.Guerreiro;
import br.com.ifba.personagem.entity.Mago;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class DemonstracaoPolimorfismo {

    public static void main(String[] args) {
        var guerreiro = new Guerreiro("Thalor", 1);
        var maga = new Mago("Elyria", 1);
        int vidaInicial = 30;
        var batalha = new Batalha(guerreiro, maga, vidaInicial);

        log.info("{} (Guerreiro) vs. {} (Mago)", guerreiro.getNome(), maga.getNome());
        log.info("Vida inicial: {} {} | {} {}", guerreiro.getNome(), vidaInicial,
                maga.getNome(), vidaInicial);

        while (!batalha.terminou()) {
            var turno = batalha.realizarTurno();
            var atacante = turno.getAtacante().getPersonagem();
            var alvo = atacante == guerreiro ? maga : guerreiro;
            log.info("Turno {} — {} ataca. {} fica com {} de vida.",
                    turno.getNumero(), atacante.getNome(), alvo.getNome(), turno.getVidaAlvo());
        }

        var vencedor = batalha.getTurnos().getLast().getAtacante().getPersonagem();
        log.info("Vitória de {}!", vencedor.getNome());
    }
}
