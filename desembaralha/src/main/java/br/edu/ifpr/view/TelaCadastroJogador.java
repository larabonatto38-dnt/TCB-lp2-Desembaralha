
package br.edu.ifpr.view;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import br.edu.ifpr.controller.JogadorController;
import br.edu.ifpr.model.entities.Jogador;

public class TelaCadastroJogador extends JFrame {

    private JTextField txtNome;
    private JTextArea jogadoresCadastrados;
    private JButton btnCadastrar;
    private JButton btnLimpar;

    public TelaCadastroJogador() {

        setTitle("Cadastro de Jogadores");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        criarComponentes();
        montarTela();
        configurarEventos();
    }

    // Instancia os componentes utilizados na tela.
    private void criarComponentes() {

        txtNome = new JTextField(20);

        btnCadastrar = new JButton("Cadastrar");
        btnLimpar = new JButton("Limpar");

        jogadoresCadastrados = new JTextArea();
        jogadoresCadastrados.setEditable(false);

        // Define a fonte da área de listagem.
        jogadoresCadastrados.setFont(
                new Font("Monospaced", Font.PLAIN, 14));
    }

    // Organiza os componentes na janela.
    private void montarTela() {

        setLayout(new BorderLayout(10, 10));

        // Painel do formulário de cadastro.
        JPanel painelFormulario = new JPanel(new GridLayout(2, 1, 5, 5));

        painelFormulario.setBorder(
                BorderFactory.createTitledBorder("Cadastrar Jogador"));

        // Painel para o campo do nome.
        JPanel painelNome = new JPanel();

        painelNome.add(new JLabel("Nome do jogador:"));
        painelNome.add(txtNome);

        painelFormulario.add(painelNome);

        // Painel dos botões.
        JPanel painelBotoes = new JPanel();

        painelBotoes.add(btnCadastrar);
        painelBotoes.add(btnLimpar);

        painelFormulario.add(painelBotoes);

        // Painel para exibir os jogadores cadastrados.
        JPanel painelLista = new JPanel(new BorderLayout());

        painelLista.setBorder(
                BorderFactory.createTitledBorder("Jogadores cadastrados"));

        JScrollPane scroll = new JScrollPane(jogadoresCadastrados);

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
                cadastrarJogador();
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

    // Recebe o nome informado e chama o JogadorController.
    private void cadastrarJogador() {

        try {

            Jogador jogador = JogadorController.cadastrarJogador(
                    txtNome.getText());

            // Verifica se o cadastro foi realizado.
            if (jogador != null) {

                JOptionPane.showMessageDialog(
                        this, //O this é uma palavra-chave do Java que faz referência ao próprio objeto atual.
                        "Jogador cadastrado com sucesso!");

                // Adiciona o jogador à área de listagem.
                jogadoresCadastrados.append(
                        "ID: " + jogador.getIdJogador() +
                                " | Nome: " + jogador.getNome() + "\n");

                limparCampos();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Não foi possível cadastrar o jogador. Verifique o nome ou o console.");
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao cadastrar jogador: " + e.getMessage());
        }
    }

    // Limpa o campo de nome.
    private void limparCampos() {

        txtNome.setText("");
        txtNome.requestFocus();
    }

    // GETTERS

    public JTextField getTxtNome() {
        return txtNome;
    }

    public JTextArea getJogadoresCadastrados() {
        return jogadoresCadastrados;
    }

    public JButton getBtnCadastrar() {
        return btnCadastrar;
    }

    public JButton getBtnLimpar() {
        return btnLimpar;
    }
}