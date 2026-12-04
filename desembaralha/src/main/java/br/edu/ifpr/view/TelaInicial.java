package br.edu.ifpr.view;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

public class TelaInicial extends JFrame {

    private JLabel lblTitulo;

    private JButton btnJogadores;
    private JButton btnJogar;
    private JButton btnCategorias;
    private JButton btnPalavras;
    private JButton btnHistorico;
    private JButton btnTutorial;

    public TelaInicial() {
        setTitle("Desembaralha");
        setSize(500, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        criarComponentes();
        montarTela();
        configurarEventos();
    }

    private void criarComponentes() {
        lblTitulo = new JLabel("DESEMBARALHA", SwingConstants.CENTER);

        btnJogadores = new JButton("Jogadores");
        btnJogar = new JButton("Jogar");
        btnCategorias = new JButton("Categorias");
        btnPalavras = new JButton("Palavras");
        btnHistorico = new JButton("Histórico");
        btnTutorial = new JButton("Tutorial");
    }

    private void montarTela() {
        setLayout(new GridLayout(7, 1, 10, 10));

        add(lblTitulo);
        add(btnJogadores);
        add(btnJogar);
        add(btnCategorias);
        add(btnPalavras);
        add(btnHistorico);
        add(btnTutorial);
    }

    private void configurarEventos() {

        btnJogadores.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new TelaOpcoesJogadores().setVisible(true);
            }
        });

        btnJogar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new TelaDificuldade().setVisible(true);
            }
        });

        btnCategorias.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new TelaOpcoesCategorias().setVisible(true);
            }
        });

        btnPalavras.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new TelaOpcoesPalavras().setVisible(true);
            }
        });

        btnHistorico.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new TelaHistorico().setVisible(true);
            }
        });

        btnTutorial.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new TelaTutorial().setVisible(true);
            }
        });
    }

    public JButton getBtnJogadores() {
        return btnJogadores;
    }

    public JButton getBtnJogar() {
        return btnJogar;
    }

    public JButton getBtnCategorias() {
        return btnCategorias;
    }

    public JButton getBtnPalavras() {
        return btnPalavras;
    }

    public JButton getBtnHistorico() {
        return btnHistorico;
    }

    public JButton getBtnTutorial() {
        return btnTutorial;
    }
}