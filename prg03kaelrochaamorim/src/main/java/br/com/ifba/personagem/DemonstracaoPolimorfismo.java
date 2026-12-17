package br.com.ifba.personagem;

import br.com.ifba.personagem.entity.Guerreiro;
import br.com.ifba.personagem.entity.Mago;
import br.com.ifba.personagem.entity.Personagem;
import br.com.ifba.personagem.entity.PersonagemService;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class DemonstracaoPolimorfismo {

    public static void main(String[] args) {
        var guerreiro = new Guerreiro("Thalor", 1);
        var maga = new Mago("Elyria", 1);
        int vidaGuerreiro = 30;
        int vidaMaga = 30;
        int turno = 1;

        log.info("{} (Guerreiro) vs. {} (Mago)", guerreiro.getNome(), maga.getNome());
        log.info("Vida inicial: {} {} | {} {}", guerreiro.getNome(), vidaGuerreiro,
                maga.getNome(), vidaMaga);

        while (vidaGuerreiro > 0 && vidaMaga > 0) {
            vidaMaga = atacar(guerreiro, maga, vidaMaga, turno++);
            if (vidaMaga > 0) {
                vidaGuerreiro = atacar(maga, guerreiro, vidaGuerreiro, turno++);
            }
        }

        Personagem vencedor = vidaGuerreiro > 0 ? guerreiro : maga;
        log.info("Vitória de {}!", vencedor.getNome());
    }

    private static int atacar(Personagem atacante, Personagem alvo, int vidaAlvo, int turno) {
        int dano = PersonagemService.processarDano(atacante);
        int vidaRestante = Math.max(0, vidaAlvo - dano);
        log.info("Turno {} — {} ataca. {} fica com {} de vida.",
                turno, atacante.getNome(), alvo.getNome(), vidaRestante);
        return vidaRestante;
    }
}
