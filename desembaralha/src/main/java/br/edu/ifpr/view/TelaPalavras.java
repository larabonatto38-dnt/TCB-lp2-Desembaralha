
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

import br.edu.ifpr.controller.PalavraController;
import br.edu.ifpr.model.entities.Palavra;

public class TelaPalavras extends JFrame {

    private JTextField txtPalavra;
    private JTextField txtDica1;
    private JTextField txtDica2;
    private JTextField txtIdCategoria;

    private JTextArea palavrasCadastradas;

    private JButton btnCadastrar;
    private JButton btnLimpar;

    public TelaPalavras() {

        setTitle("Cadastro de Palavras");
        setSize(650, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        criarComponentes();
        montarTela();
        configurarEventos();
    }

    // Instancia os componentes utilizados na tela.
    private void criarComponentes() {

        txtPalavra = new JTextField(20);
        txtDica1 = new JTextField(20);
        txtDica2 = new JTextField(20);
        txtIdCategoria = new JTextField(10);

        btnCadastrar = new JButton("Cadastrar");
        btnLimpar = new JButton("Limpar");

        palavrasCadastradas = new JTextArea();
        palavrasCadastradas.setEditable(false);

        // Define a fonte da área de listagem.
        palavrasCadastradas.setFont(
            new Font("Monospaced", Font.PLAIN, 14)
        );
    }

    // Organiza os componentes na janela.
    private void montarTela() {

        setLayout(new BorderLayout(10, 10));

        // Painel do formulário de cadastro.
        JPanel painelFormulario = new JPanel(new GridLayout(5, 1, 5, 5));

        painelFormulario.setBorder(
            BorderFactory.createTitledBorder("Cadastrar Palavra")
        );

        // Painel do campo palavra.
        JPanel painelPalavra = new JPanel();

        painelPalavra.add(new JLabel("Palavra correta:"));
        painelPalavra.add(txtPalavra);

        // Painel do campo da primeira dica.
        JPanel painelDica1 = new JPanel();

        painelDica1.add(new JLabel("Primeira dica:"));
        painelDica1.add(txtDica1);

        // Painel do campo da segunda dica.
        JPanel painelDica2 = new JPanel();

        painelDica2.add(new JLabel("Segunda dica:"));
        painelDica2.add(txtDica2);

        // Painel do campo ID da categoria.
        JPanel painelCategoria = new JPanel();

        painelCategoria.add(new JLabel("ID da categoria:"));
        painelCategoria.add(txtIdCategoria);

        // Painel dos botões.
        JPanel painelBotoes = new JPanel();

        painelBotoes.add(btnCadastrar);
        painelBotoes.add(btnLimpar);

        // Adiciona os painéis ao formulário.
        painelFormulario.add(painelPalavra);
        painelFormulario.add(painelDica1);
        painelFormulario.add(painelDica2);
        painelFormulario.add(painelCategoria);
        painelFormulario.add(painelBotoes);

        // Painel para exibir as palavras cadastradas.
        JPanel painelLista = new JPanel(new BorderLayout());

        painelLista.setBorder(
            BorderFactory.createTitledBorder("Palavras cadastradas")
        );

        JScrollPane scroll = new JScrollPane(palavrasCadastradas);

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
                cadastrarPalavra();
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

    // Recebe os dados informados e chama o PalavraController.
    private void cadastrarPalavra() {

        try {

            // Converte o ID da categoria para número inteiro.
            int idCategoria = Integer.parseInt(txtIdCategoria.getText());

            // Cria um objeto Palavra para armazenar os dados.
            Palavra palavra = new Palavra();

            // Define os dados da palavra.
            palavra.setPalavraCorreta(txtPalavra.getText());
            palavra.setDica1(txtDica1.getText());
            palavra.setDica2(txtDica2.getText());
            palavra.setIdCat(idCategoria);

            // Chama o controller para realizar o cadastro.
            Palavra palavraCadastrada = PalavraController.cadastrarPalavra(palavra);

            // Verifica se o cadastro foi realizado.
            if (palavraCadastrada != null) {

                JOptionPane.showMessageDialog(
                    this,
                    "Palavra cadastrada com sucesso!"
                );

                // Adiciona a palavra à área de listagem.
                palavrasCadastradas.append(
                    "Palavra: " + palavraCadastrada.getPalavraCorreta() +
                    " | Dica 1: " + palavraCadastrada.getDica1() +
                    " | Dica 2: " + palavraCadastrada.getDica2() +
                    " | ID Categoria: " + palavraCadastrada.getIdCat() + "\n"
                );

                limparCampos();

            } else {

                JOptionPane.showMessageDialog(
                    this,
                    "Não foi possível cadastrar a palavra. Verifique os dados ou o console."
                );
            }

        } catch (NumberFormatException e) {

            // Exibe uma mensagem caso o ID não seja um número inteiro.
            JOptionPane.showMessageDialog(
                this,
                "O ID da categoria deve ser um número inteiro!"
            );

        } catch (Exception e) {

            // Exibe uma mensagem caso ocorra outro erro.
            JOptionPane.showMessageDialog(
                this,
                "Erro ao cadastrar palavra: " + e.getMessage()
            );
        }
    }

    // Limpa os campos do formulário.
    private void limparCampos() {

        txtPalavra.setText("");
        txtDica1.setText("");
        txtDica2.setText("");
        txtIdCategoria.setText("");

        txtPalavra.requestFocus();
    }

    // GETTERS

    public JTextField getTxtPalavra() {
        return txtPalavra;
    }

    public JTextField getTxtDica1() {
        return txtDica1;
    }

    public JTextField getTxtDica2() {
        return txtDica2;
    }

    public JTextField getTxtIdCategoria() {
        return txtIdCategoria;
    }

    public JTextArea getPalavrasCadastradas() {
        return palavrasCadastradas;
    }

    public JButton getBtnCadastrar() {
        return btnCadastrar;
    }

    public JButton getBtnLimpar() {
        return btnLimpar;
    }
}