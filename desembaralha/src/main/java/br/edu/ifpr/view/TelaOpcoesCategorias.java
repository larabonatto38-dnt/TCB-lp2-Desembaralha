
package br.edu.ifpr.view;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

public class TelaOpcoesCategorias extends JFrame {

    private JLabel lblTitulo;

    private JButton btnCadastrar;
    private JButton btnConsultar;

    public TelaOpcoesCategorias() {
        setTitle("Categorias");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        criarComponentes();
        montarTela();
        configurarEventos();
    }

    private void criarComponentes() {
        lblTitulo = new JLabel(
            "Gerenciar Categorias",
            SwingConstants.CENTER
        );

        btnCadastrar = new JButton("Cadastrar Categoria");
        btnConsultar = new JButton("Ver Categorias Cadastradas");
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
                TelaCategorias tela = new TelaCategorias();
                tela.setVisible(true);
            }
        });

        btnConsultar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                TelaConsultarCategorias tela =
                    new TelaConsultarCategorias();

                tela.setVisible(true);
            }
        });
    }
}