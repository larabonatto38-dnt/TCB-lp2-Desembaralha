package br.edu.ifpr.view;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

public class TelaOpcoesJogadores extends JFrame {

    private JLabel lblTitulo;
    private JButton btnCadastrar;
    private JButton btnConsultar;

    public TelaOpcoesJogadores() {
        setTitle("Jogadores");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        criarComponentes();
        montarTela();
        configurarEventos();
    }

    private void criarComponentes() {
        lblTitulo = new JLabel("Gerenciar Jogadores", SwingConstants.CENTER);
        btnCadastrar = new JButton("Cadastrar Jogador");
        btnConsultar = new JButton("Ver Jogadores Cadastrados");
    }

    private void montarTela() {
        setLayout(new GridLayout(3, 1, 10, 10));

        add(lblTitulo);
        add(btnCadastrar);
        add(btnConsultar);
    }

    private void configurarEventos() {

        btnCadastrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new TelaCadastroJogador().setVisible(true);
            }
        });

        btnConsultar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new TelaConsultarJogadores().setVisible(true);
            }
        });
    }
}