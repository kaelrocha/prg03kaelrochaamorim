package br.com.ifba.personagem.view;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FlowLayout;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;

public class TelaPersonagens extends JFrame {

    public TelaPersonagens(String nomeConta) {
        super("RPG de Turnos - Meus personagens");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        var painel = new JPanel(new BorderLayout(0, 18));
        painel.setBorder(BorderFactory.createEmptyBorder(20, 28, 18, 28));

        var cabecalho = new JPanel();
        cabecalho.setLayout(new BoxLayout(cabecalho, BoxLayout.Y_AXIS));
        var logo = new JLabel(new ImageIcon(getClass().getResource(
                "/br/com/ifba/login/imagens/logo_rpg_80x80.png")));
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);
        var saudacao = new JLabel("Olá, " + nomeConta + "!");
        saudacao.putClientProperty("html.disable", true);
        saudacao.setAlignmentX(Component.CENTER_ALIGNMENT);
        saudacao.setFont(saudacao.getFont().deriveFont(Font.BOLD, 18f));
        cabecalho.add(logo);
        cabecalho.add(Box.createVerticalStrut(8));
        cabecalho.add(saudacao);
        painel.add(cabecalho, BorderLayout.NORTH);

        var lista = new JPanel(new BorderLayout());
        lista.setBorder(BorderFactory.createTitledBorder("Meus personagens"));
        var estadoVazio = new JLabel("Você ainda não tem personagens.", SwingConstants.CENTER);
        estadoVazio.setPreferredSize(new Dimension(300, 110));
        lista.add(estadoVazio, BorderLayout.CENTER);
        painel.add(lista, BorderLayout.CENTER);

        var acoes = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        var criar = new JButton("+ Criar personagem");
        criar.setEnabled(false);
        acoes.add(criar);
        painel.add(acoes, BorderLayout.SOUTH);

        var rolagem = new JScrollPane(painel);
        rolagem.setBorder(BorderFactory.createEmptyBorder());
        setContentPane(rolagem);
        setSize(540, 400);
    }
}
