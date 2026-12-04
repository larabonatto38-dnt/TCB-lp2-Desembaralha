
package br.edu.ifpr.view;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import br.edu.ifpr.controller.CategoriaController;
import br.edu.ifpr.controller.PalavraController;
import br.edu.ifpr.model.entities.Categoria;
import br.edu.ifpr.model.entities.Palavra;

public class TelaConsultarPalavras extends JFrame {

    private JTextField txtIdCategoria;

    private JTextArea areaPalavras;

    private JButton btnConsultar;

    public TelaConsultarPalavras() {
        setTitle("Palavras Cadastradas");
        setSize(600, 450);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        criarComponentes();
        montarTela();
        configurarEventos();
    }

    private void criarComponentes() {
        txtIdCategoria = new JTextField(10);

        areaPalavras = new JTextArea();
        areaPalavras.setEditable(false);

        areaPalavras.setFont(
            new Font("Monospaced", Font.PLAIN, 14)
        );

        btnConsultar = new JButton("Consultar");
    }

    private void montarTela() {
        setLayout(new BorderLayout(10, 10));

        JPanel painelConsulta = new JPanel();

        painelConsulta.setBorder(
            BorderFactory.createTitledBorder("Selecionar Categoria")
        );

        painelConsulta.add(new JLabel("ID da categoria:"));
        painelConsulta.add(txtIdCategoria);
        painelConsulta.add(btnConsultar);

        JPanel painelLista = new JPanel(new BorderLayout());

        painelLista.setBorder(
            BorderFactory.createTitledBorder("Palavras da Categoria")
        );

        JScrollPane scroll = new JScrollPane(areaPalavras);

        painelLista.add(scroll, BorderLayout.CENTER);

        add(painelConsulta, BorderLayout.NORTH);
        add(painelLista, BorderLayout.CENTER);
    }

    private void configurarEventos() {

        btnConsultar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                consultarPalavras();
            }
        });
    }

    private void consultarPalavras() {

        try {
            int idCategoria = Integer.parseInt(
                txtIdCategoria.getText()
            );

            if (idCategoria <= 0) {
                JOptionPane.showMessageDialog(
                    this,
                    "Informe um ID válido."
                );
                return;
            }

            // Verifica se a categoria existe.
            Categoria categoria =
                CategoriaController.consultarCategoriaPorId(idCategoria);

            if (categoria == null) {
                JOptionPane.showMessageDialog(
                    this,
                    "Categoria não encontrada."
                );

                areaPalavras.setText("");
                return;
            }

            // Consulta as palavras da categoria.
            List<Palavra> palavras =
                PalavraController.selecionarPalavras(idCategoria);

            areaPalavras.setText("");

            if (palavras == null) {
                JOptionPane.showMessageDialog(
                    this,
                    "Erro ao consultar as palavras."
                );
                return;
            }

            areaPalavras.append(
                "CATEGORIA: " + categoria.getNome() + "\n"
            );

            areaPalavras.append(
                "ID: " + categoria.getIdCategoria() + "\n\n"
            );

            if (palavras.isEmpty()) {
                areaPalavras.append(
                    "Nenhuma palavra cadastrada nesta categoria."
                );
                return;
            }

            for (Palavra palavra : palavras) {

                areaPalavras.append(
                    "Palavra: " + palavra.getPalavraCorreta() + "\n"
                );

                areaPalavras.append(
                    "Dica 1: " + palavra.getDica1() + "\n"
                );

                areaPalavras.append(
                    "Dica 2: " + palavra.getDica2() + "\n"
                );

                areaPalavras.append(
                    "------------------------------\n"
                );
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                this,
                "O ID da categoria deve ser um número inteiro."
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Erro ao consultar palavras: " + e.getMessage()
            );
        }
    }
}