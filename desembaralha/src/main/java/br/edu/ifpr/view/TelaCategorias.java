
package br.edu.ifpr.view;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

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
import br.edu.ifpr.model.entities.Categoria;

public class TelaCategorias extends JFrame {

    private JTextField txtId;
    private JTextField txtNome;
    private JTextField txtDescricao;

    private JTextArea categoriasCadastradas;

    private JButton btnCadastrar;
    private JButton btnLimpar;

    public TelaCategorias() {

        setTitle("Cadastro de Categorias");
        setSize(600, 450);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        criarComponentes();
        montarTela();
        configurarEventos();
    }

    // Instancia os componentes utilizados na tela.
    private void criarComponentes() {

        txtId = new JTextField(10);
        txtNome = new JTextField(20);
        txtDescricao = new JTextField(20);

        btnCadastrar = new JButton("Cadastrar");
        btnLimpar = new JButton("Limpar");

        categoriasCadastradas = new JTextArea();
        categoriasCadastradas.setEditable(false);

        // Define a fonte da área de listagem.
        categoriasCadastradas.setFont(
            new Font("Monospaced", Font.PLAIN, 14)
        );
    }

    // Organiza os componentes na janela.
    private void montarTela() {

        setLayout(new BorderLayout(10, 10));

        // Painel do formulário de cadastro.
        JPanel painelFormulario = new JPanel(new GridLayout(4, 1, 5, 5));

        painelFormulario.setBorder(
            BorderFactory.createTitledBorder("Cadastrar Categoria")
        );

        // Painel do campo ID.
        JPanel painelId = new JPanel();

        painelId.add(new JLabel("ID:"));
        painelId.add(txtId);

        // Painel do campo nome.
        JPanel painelNome = new JPanel();

        painelNome.add(new JLabel("Nome:"));
        painelNome.add(txtNome);

        // Painel do campo descrição.
        JPanel painelDescricao = new JPanel();

        painelDescricao.add(new JLabel("Descrição:"));
        painelDescricao.add(txtDescricao);

        // Painel dos botões.
        JPanel painelBotoes = new JPanel();

        painelBotoes.add(btnCadastrar);
        painelBotoes.add(btnLimpar);

        // Adiciona os painéis ao formulário.
        painelFormulario.add(painelId);
        painelFormulario.add(painelNome);
        painelFormulario.add(painelDescricao);
        painelFormulario.add(painelBotoes);

        // Painel para exibir as categorias cadastradas.
        JPanel painelLista = new JPanel(new BorderLayout());

        painelLista.setBorder(
            BorderFactory.createTitledBorder("Categorias cadastradas")
        );

        JScrollPane scroll = new JScrollPane(categoriasCadastradas);

        painelLista.add(scroll, BorderLayout.CENTER);

        // Adiciona os painéis à janela.
        add(painelFormulario, BorderLayout.NORTH);
        add(painelLista, BorderLayout.CENTER);
    }

    // Configura as ações dos botões.
    private void configurarEventos() {

        // Evento do botão cadastrar.
        btnCadastrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cadastrarCategoria();
            }
        });

        // Evento do botão limpar.
        btnLimpar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                limparCampos();
            }
        });
    }

    // Recebe os dados informados e chama o CategoriaController.
    private void cadastrarCategoria() {

        try {

            // Converte o ID informado para número inteiro.
            int id = Integer.parseInt(txtId.getText());

            // Recebe os textos dos campos.
            String nome = txtNome.getText();
            String descricao = txtDescricao.getText();

            // Chama o controller para realizar o cadastro.
            Categoria categoria = CategoriaController.cadastrarCategoria(
                id, nome, descricao
            );

            // Verifica se o cadastro foi realizado.
            if (categoria != null) {

                JOptionPane.showMessageDialog(
                    this,
                    "Categoria cadastrada com sucesso!"
                );

                // Adiciona a categoria à área de listagem.
                categoriasCadastradas.append(
                    "ID: " + categoria.getIdCategoria() +
                    " | Nome: " + categoria.getNome() +
                    " | Descrição: " + categoria.getDescricao() + "\n"
                );

                limparCampos();

            } else {

                JOptionPane.showMessageDialog(
                    this,
                    "Não foi possível cadastrar a categoria. Verifique os dados ou o console."
                );
            }

        } catch (NumberFormatException e) {

            // Exibe uma mensagem caso o ID não seja um número inteiro.
            JOptionPane.showMessageDialog(
                this,
                "O ID deve ser um número inteiro!"
            );

        } catch (Exception e) {

            // Exibe uma mensagem caso ocorra outro erro.
            JOptionPane.showMessageDialog(
                this,
                "Erro ao cadastrar categoria: " + e.getMessage()
            );
        }
    }

    // Limpa os campos do formulário.
    private void limparCampos() {

        txtId.setText("");
        txtNome.setText("");
        txtDescricao.setText("");

        txtId.requestFocus();
    }

    // GETTERS

    public JTextField getTxtId() {
        return txtId;
    }

    public JTextField getTxtNome() {
        return txtNome;
    }

    public JTextField getTxtDescricao() {
        return txtDescricao;
    }

    public JTextArea getCategoriasCadastradas() {
        return categoriasCadastradas;
    }

    public JButton getBtnCadastrar() {
        return btnCadastrar;
    }

    public JButton getBtnLimpar() {
        return btnLimpar;
    }
}