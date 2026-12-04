
package br.edu.ifpr.view;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class TelaTutorial extends JFrame {

    private JLabel lblTitulo;
    private JTextArea areaTutorial;

    public TelaTutorial() {
        setTitle("Tutorial - Desembaralha");
        setSize(600, 450);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        criarComponentes();
        montarTela();
    }

    private void criarComponentes() {
        lblTitulo = new JLabel(
            "Como jogar Desembaralha",
            JLabel.CENTER
        );

        areaTutorial = new JTextArea();

        areaTutorial.setEditable(false);
        areaTutorial.setLineWrap(true);
        areaTutorial.setWrapStyleWord(true);

        areaTutorial.setText(
            "BEM-VINDO AO DESEMBARALHA!\n\n" +

            "O Desembaralha é um jogo educativo de palavras. " +
            "Seu objetivo é descobrir qual palavra está escondida " +
            "nas letras embaralhadas.\n\n" +

            "COMO JOGAR:\n\n" +

            "1. Cadastre um jogador na tela inicial.\n\n" +

            "2. Clique em Jogar e escolha a dificuldade.\n\n" +

            "3. Informe o ID do jogador e o ID da categoria desejada.\n\n" +

            "4. Uma palavra será escolhida aleatoriamente e suas " +
            "letras serão embaralhadas.\n\n" +

            "5. Digite sua resposta e clique em Responder.\n\n" +

            "6. Se precisar de ajuda, utilize o botão Dica, " +
            "quando estiver disponível.\n\n" +

            "DIFICULDADES:\n\n" +

            "Fácil: permite utilizar até 2 dicas.\n" +
            "Médio: permite utilizar até 1 dica.\n" +
            "Difícil: não permite utilizar dicas.\n\n" +

            "PONTUAÇÃO:\n\n" +

            "Cada resposta correta vale pontos. " +
            "A pontuação varia de acordo com a dificuldade:\n\n" +

            "Fácil: 10 pontos.\n" +
            "Médio: 20 pontos.\n" +
            "Difícil: 30 pontos.\n\n" +

            "HISTÓRICO:\n\n" +

            "Após jogar, você pode consultar seu histórico " +
            "na tela inicial. Basta informar o ID do jogador " +
            "para visualizar suas partidas e pontuações.\n\n" +

            "BOM JOGO!"
        );
    }

    private void montarTela() {
        JPanel painelPrincipal = new JPanel(new BorderLayout(10, 10));

        painelPrincipal.setBorder(
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        JPanel painelTitulo = new JPanel(new GridLayout(1, 1));
        painelTitulo.add(lblTitulo);

        JScrollPane painelRolagem = new JScrollPane(areaTutorial);

        painelRolagem.setBorder(
            BorderFactory.createTitledBorder("Instruções")
        );

        painelPrincipal.add(painelTitulo, BorderLayout.NORTH);
        painelPrincipal.add(painelRolagem, BorderLayout.CENTER);

        add(painelPrincipal);
    }

    public JTextArea getAreaTutorial() {
        return areaTutorial;
    }
}