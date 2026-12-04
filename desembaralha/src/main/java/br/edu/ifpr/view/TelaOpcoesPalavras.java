
package br.edu.ifpr.view;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

public class TelaOpcoesPalavras extends JFrame {

    private JLabel lblTitulo;

    private JButton btnCadastrar;
    private JButton btnConsultar;

    public TelaOpcoesPalavras() {
        setTitle("Palavras");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        criarComponentes();
        montarTela();
        configurarEventos();
    }

    private void criarComponentes() {
        lblTitulo = new JLabel(
            "Gerenciar Palavras",
            SwingConstants.CENTER
        );

        btnCadastrar = new JButton("Cadastrar Palavra");
        btnConsultar = new JButton("Ver Palavras Cadastradas");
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
                TelaPalavras tela = new TelaPalavras();
                tela.setVisible(true);
            }
        });

        btnConsultar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                TelaConsultarPalavras tela =
                    new TelaConsultarPalavras();

                tela.setVisible(true);
            }
        });
    }
}