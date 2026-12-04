
package br.edu.ifpr.view;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class TelaInicial extends JFrame {

    private JLabel lblTitulo;

    private JButton btnCriarJogador;
    private JButton btnJogar;
    private JButton btnCategorias;
    private JButton btnHistorico;
    private JButton btnTutorial;

    public TelaInicial() {
        setTitle("Desembaralha");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        criarComponentes();
        montarTela();
        configurarEventos();
    }

    // Criar os componentes da tela.
    private void criarComponentes() {
        lblTitulo = new JLabel(
            "DESEMBARALHA",
            SwingConstants.CENTER
        );

        btnCriarJogador = new JButton("Criar Jogador");
        btnJogar = new JButton("Jogar");
        btnCategorias = new JButton("Categorias");
        btnHistorico = new JButton("Histórico");
        btnTutorial = new JButton("Tutorial");
    }

    // Organizar os componentes na tela.
    private void montarTela() {
        setLayout(new BorderLayout());

        JPanel painelTitulo = new JPanel();
        painelTitulo.add(lblTitulo);

        JPanel painelBotoes = new JPanel();
        painelBotoes.setLayout(new GridLayout(5, 1, 10, 10));

        painelBotoes.add(btnCriarJogador);
        painelBotoes.add(btnJogar);
        painelBotoes.add(btnCategorias);
        painelBotoes.add(btnHistorico);
        painelBotoes.add(btnTutorial);

        add(painelTitulo, BorderLayout.NORTH);
        add(painelBotoes, BorderLayout.CENTER);
    }

    // Configurar os eventos dos botões.
    private void configurarEventos() {

        btnCriarJogador.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                TelaCadastroJogador tela =
                    new TelaCadastroJogador();

                tela.setVisible(true);
            }
        });

        btnJogar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                TelaDificuldade tela =
                    new TelaDificuldade();

                tela.setVisible(true);
            }
        });

        btnCategorias.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                TelaCategorias tela =
                    new TelaCategorias();

                tela.setVisible(true);
            }
        });

        btnHistorico.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                TelaHistorico tela =
                    new TelaHistorico();

                tela.setVisible(true);
            }
        });

        btnTutorial.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                TelaTutorial tela =
                    new TelaTutorial();

                tela.setVisible(true);
            }
        });
    }

    // Getters dos botões.
    public JButton getBtnCriarJogador() {
        return btnCriarJogador;
    }

    public JButton getBtnJogar() {
        return btnJogar;
    }

    public JButton getBtnCategorias() {
        return btnCategorias;
    }

    public JButton getBtnHistorico() {
        return btnHistorico;
    }

    public JButton getBtnTutorial() {
        return btnTutorial;
    }
}