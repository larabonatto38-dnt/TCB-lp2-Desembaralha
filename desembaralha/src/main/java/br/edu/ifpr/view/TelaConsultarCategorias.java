
package br.edu.ifpr.view;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JPanel;
import javax.swing.JOptionPane;

import br.edu.ifpr.controller.CategoriaController;
import br.edu.ifpr.model.entities.Categoria;

public class TelaConsultarCategorias extends JFrame {

    private JTextArea areaCategorias;
    private JButton btnAtualizar;

    public TelaConsultarCategorias() {
        setTitle("Categorias Cadastradas");
        setSize(550, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        criarComponentes();
        montarTela();
        configurarEventos();

        consultarCategorias();
    }

    private void criarComponentes() {
        areaCategorias = new JTextArea();
        areaCategorias.setEditable(false);
        areaCategorias.setFont(
            new Font("Monospaced", Font.PLAIN, 14)
        );

        btnAtualizar = new JButton("Atualizar Lista");
    }

    private void montarTela() {
        setLayout(new BorderLayout(10, 10));

        JPanel painelLista = new JPanel(new BorderLayout());

        painelLista.setBorder(
            BorderFactory.createTitledBorder("Categorias cadastradas")
        );

        JScrollPane scroll = new JScrollPane(areaCategorias);

        painelLista.add(scroll, BorderLayout.CENTER);

        JPanel painelBotoes = new JPanel();
        painelBotoes.add(btnAtualizar);

        add(painelLista, BorderLayout.CENTER);
        add(painelBotoes, BorderLayout.SOUTH);
    }

    private void configurarEventos() {
        btnAtualizar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                consultarCategorias();
            }
        });
    }

    private void consultarCategorias() {

        List<Categoria> categorias =
            CategoriaController.consultarCategorias();

        areaCategorias.setText("");

        if (categorias == null) {
            JOptionPane.showMessageDialog(
                this,
                "Erro ao consultar as categorias."
            );
            return;
        }

        if (categorias.isEmpty()) {
            areaCategorias.setText(
                "Nenhuma categoria cadastrada."
            );
            return;
        }

        for (Categoria categoria : categorias) {

            areaCategorias.append(
                "ID: " + categoria.getIdCategoria() + "\n"
            );

            areaCategorias.append(
                "Nome: " + categoria.getNome() + "\n"
            );

            areaCategorias.append(
                "Descrição: " + categoria.getDescricao() + "\n"
            );

            areaCategorias.append(
                "------------------------------\n"
            );
        }
    }
}