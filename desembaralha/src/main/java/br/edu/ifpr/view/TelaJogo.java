package br.edu.ifpr.view;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JOptionPane;

import br.edu.ifpr.controller.PartidaController;
import br.edu.ifpr.controller.PalavraController;
import br.edu.ifpr.model.entities.Partida;

public class TelaJogo extends JFrame {

    private char dificuldade;

    private Partida partida;
    private int quantidadeDicasUsadas;

    private JLabel lblDificuldade;
    private JLabel lblPalavra;
    private JLabel lblResultado;
    private JLabel lblPontuacao;

    private JTextField txtIdJogador;
    private JTextField txtIdCategoria;
    private JTextField txtResposta;

    private JButton btnIniciar;
    private JButton btnResponder;
    private JButton btnDica;

    public TelaJogo(char dificuldade) {
        this.dificuldade = dificuldade;
        this.quantidadeDicasUsadas = 0;

        setTitle("Desembaralha - Jogo");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        criarComponentes();
        montarTela();
        configurarEventos();
    }

    // Criar os componentes da tela.
    private void criarComponentes() {
        lblDificuldade = new JLabel(
                "Dificuldade: " + dificuldade);

        lblPalavra = new JLabel(
                "A palavra aparecerá aqui",
                JLabel.CENTER);

        lblResultado = new JLabel(
                "Digite sua resposta",
                JLabel.CENTER);

        lblPontuacao = new JLabel(
                "Pontuação: 0",
                JLabel.CENTER);

        txtIdJogador = new JTextField();
        txtIdCategoria = new JTextField();
        txtResposta = new JTextField();

        btnIniciar = new JButton("Iniciar partida");
        btnResponder = new JButton("Responder");
        btnDica = new JButton("Pedir dica");

        btnResponder.setEnabled(false);
        btnDica.setEnabled(false);
        txtResposta.setEnabled(false);
    }

    // Organizar os componentes na tela.
    private void montarTela() {
        setLayout(new BorderLayout(10, 10));

        JPanel painelIdentificacao = new JPanel(
                new GridLayout(3, 2, 5, 5));

        painelIdentificacao.setBorder(
                BorderFactory.createTitledBorder(
                        "Dados da partida"));

        painelIdentificacao.add(new JLabel("ID do jogador:"));
        painelIdentificacao.add(txtIdJogador);

        painelIdentificacao.add(new JLabel("ID da categoria:"));
        painelIdentificacao.add(txtIdCategoria);

        painelIdentificacao.add(lblDificuldade);
        painelIdentificacao.add(btnIniciar);

        JPanel painelPalavra = new JPanel(
                new GridLayout(3, 1, 10, 10));

        painelPalavra.setBorder(
                BorderFactory.createTitledBorder(
                        "Desembaralhe a palavra"));

        painelPalavra.add(lblPalavra);
        painelPalavra.add(txtResposta);
        painelPalavra.add(lblResultado);

        JPanel painelBotoes = new JPanel(
                new GridLayout(1, 2, 10, 10));

        painelBotoes.add(btnResponder);
        painelBotoes.add(btnDica);

        JPanel painelInferior = new JPanel(
                new GridLayout(2, 1, 5, 5));

        painelInferior.add(painelBotoes);
        painelInferior.add(lblPontuacao);

        add(painelIdentificacao, BorderLayout.NORTH);
        add(painelPalavra, BorderLayout.CENTER);
        add(painelInferior, BorderLayout.SOUTH);
    }

    // Configurar os eventos dos botões.
    private void configurarEventos() {

        btnIniciar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                iniciarPartida();
            }
        });

        btnResponder.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                responder();
            }
        });

        btnDica.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                solicitarDica();
            }
        });
    }

    // Iniciar uma nova partida.
    private void iniciarPartida() {
        try {
            int idJogador = Integer.parseInt(txtIdJogador.getText());
            int idCategoria = Integer.parseInt(txtIdCategoria.getText());

            // Inicia a partida.
            partida = PartidaController.iniciarPartida(
                    idJogador,
                    idCategoria,
                    dificuldade);

            if (partida != null) {

                // Reinicia o contador de dicas.
                quantidadeDicasUsadas = 0;

                // Embaralha a palavra selecionada para a partida.
                String palavraEmbaralhada = PartidaController.embaralharPalavra(partida.getIdPal());

                if (palavraEmbaralhada == null) {
                    JOptionPane.showMessageDialog(
                            this,
                            "Não foi possível carregar a palavra.");
                    return;
                }

                // Mostra a palavra embaralhada na tela.
                lblPalavra.setText(palavraEmbaralhada);

                lblResultado.setText("Digite a palavra correta!");
                lblPontuacao.setText("Pontuação: 0");

                txtResposta.setText("");

                // Habilita os controles da partida.
                txtResposta.setEnabled(true);
                btnResponder.setEnabled(true);
                btnDica.setEnabled(true);

                JOptionPane.showMessageDialog(
                        this,
                        "Partida iniciada com sucesso!");

            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "Não foi possível iniciar a partida. Verifique o jogador e a categoria.");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Digite IDs válidos para jogador e categoria.");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao iniciar partida: " + e.getMessage());
        }
    }

    // Enviar a resposta do jogador.
    private void responder() {
        if (partida == null) {
            return;
        }

        String resposta = txtResposta.getText();

        if (resposta == null || resposta.trim().isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Digite uma resposta.");

            return;
        }

        boolean acertou = PartidaController.gerenciarPartida(
                partida.getIdPartida(),
                resposta);

        if (acertou) {
            lblResultado.setText("Resposta correta!");

            int pontuacao = PartidaController.calcularPontuacao(
                    partida.getIdPartida());

            lblPontuacao.setText(
                    "Pontuação: " + pontuacao);

            JOptionPane.showMessageDialog(
                    this,
                    "Parabéns! Você acertou!");

            // Fecha a tela depois que a partida termina.
            dispose();

        } else {
            lblResultado.setText(
                    "Resposta incorreta. Tente novamente!");
        }

        txtResposta.setText("");
    }

    // Solicitar uma dica.
    private void solicitarDica() {
        if (partida == null) {
            return;
        }

        int quantidadeDicas = PalavraController.consultarQuantidadeDicas(
                dificuldade);

        if (quantidadeDicasUsadas >= quantidadeDicas) {
            JOptionPane.showMessageDialog(
                    this,
                    "Você não possui mais dicas disponíveis.");

            return;
        }

        int numeroDica = quantidadeDicasUsadas + 1;

        String dica = PalavraController.solicitarDica(
                partida.getIdPal(),
                dificuldade,
                numeroDica);

        if (dica != null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Dica: " + dica);

            quantidadeDicasUsadas++;
        }
    }

    // Getters dos componentes.
    public JButton getBtnIniciar() {
        return btnIniciar;
    }

    public JButton getBtnResponder() {
        return btnResponder;
    }

    public JButton getBtnDica() {
        return btnDica;
    }

    public JTextField getTxtResposta() {
        return txtResposta;
    }
}