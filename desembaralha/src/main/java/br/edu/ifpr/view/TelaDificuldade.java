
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

public class TelaDificuldade extends JFrame {

    private JLabel lblTitulo;
    private JLabel lblInstrucao;

    private JButton btnFacil;
    private JButton btnMedio;
    private JButton btnDificil;

    public TelaDificuldade() {
        setTitle("Desembaralha - Dificuldade");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        criarComponentes();
        montarTela();
        configurarEventos();
    }

    // Criar os componentes da tela.
    private void criarComponentes() {
        lblTitulo = new JLabel(
            "Escolha a dificuldade",
            SwingConstants.CENTER
        );

        lblInstrucao = new JLabel(
            "Qual nível você deseja jogar?",
            SwingConstants.CENTER
        );

        btnFacil = new JButton("Fácil");
        btnMedio = new JButton("Médio");
        btnDificil = new JButton("Difícil");
    }

    // Organizar os componentes na tela.
    private void montarTela() {
        setLayout(new BorderLayout(10, 10));

        JPanel painelTitulo = new JPanel(
            new GridLayout(2, 1, 5, 5)
        );

        painelTitulo.add(lblTitulo);
        painelTitulo.add(lblInstrucao);

        JPanel painelBotoes = new JPanel(
            new GridLayout(3, 1, 10, 10)
        );

        painelBotoes.add(btnFacil);
        painelBotoes.add(btnMedio);
        painelBotoes.add(btnDificil);

        add(painelTitulo, BorderLayout.NORTH);
        add(painelBotoes, BorderLayout.CENTER);
    }

    // Configurar os eventos dos botões.
    private void configurarEventos() {

        btnFacil.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                abrirJogo('F');
            }
        });

        btnMedio.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                abrirJogo('M');
            }
        });

        btnDificil.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                abrirJogo('D');
            }
        });
    }

    // Abrir a tela do jogo com a dificuldade escolhida.
    private void abrirJogo(char dificuldade) {
        TelaJogo tela = new TelaJogo(dificuldade);
        tela.setVisible(true);

        dispose();
    }

    // Getters dos botões.
    public JButton getBtnFacil() {
        return btnFacil;
    }

    public JButton getBtnMedio() {
        return btnMedio;
    }

    public JButton getBtnDificil() {
        return btnDificil;
    }
}