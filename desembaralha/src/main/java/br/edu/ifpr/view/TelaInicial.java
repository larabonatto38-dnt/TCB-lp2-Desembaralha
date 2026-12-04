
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

    // Referências das telas abertas
    private TelaOpcoesJogadores telaJogadores;
    private TelaDificuldade telaDificuldade;
    private TelaOpcoesCategorias telaCategorias;
    private TelaOpcoesPalavras telaPalavras;
    private TelaHistorico telaHistorico;
    private TelaTutorial telaTutorial;

    public TelaInicial() {
        setTitle("Desembaralha");
        setSize(500, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        criarComponentes();
        montarTela();
        configurarEventos();

        // Recalcula a organização dos componentes
        revalidate();
        // Solicita que a interface seja redesenhada
        repaint();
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

                if (telaJogadores == null
                        || !telaJogadores.isDisplayable()) {
                    telaJogadores = new TelaOpcoesJogadores();
                }

                telaJogadores.setVisible(true);
                telaJogadores.toFront();
                telaJogadores.requestFocus();
            }
        });

        btnJogar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                if (telaDificuldade == null
                        || !telaDificuldade.isDisplayable()) {
                    telaDificuldade = new TelaDificuldade();
                }

                telaDificuldade.setVisible(true);
                telaDificuldade.toFront();
                telaDificuldade.requestFocus();
            }
        });

        btnCategorias.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                if (telaCategorias == null
                        || !telaCategorias.isDisplayable()) {
                    telaCategorias = new TelaOpcoesCategorias();
                }

                telaCategorias.setVisible(true);
                telaCategorias.toFront();
                telaCategorias.requestFocus();
            }
        });

        btnPalavras.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                if (telaPalavras == null
                        || !telaPalavras.isDisplayable()) {
                    telaPalavras = new TelaOpcoesPalavras();
                }

                telaPalavras.setVisible(true);
                telaPalavras.toFront();
                telaPalavras.requestFocus();
            }
        });

        btnHistorico.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                if (telaHistorico == null
                        || !telaHistorico.isDisplayable()) {
                    telaHistorico = new TelaHistorico();
                }

                telaHistorico.setVisible(true);
                telaHistorico.toFront();
                telaHistorico.requestFocus();
            }
        });

        btnTutorial.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                if (telaTutorial == null
                        || !telaTutorial.isDisplayable()) {
                    telaTutorial = new TelaTutorial();
                }

                telaTutorial.setVisible(true);
                telaTutorial.toFront();
                telaTutorial.requestFocus();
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