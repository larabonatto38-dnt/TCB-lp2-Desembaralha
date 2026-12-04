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

import br.edu.ifpr.controller.JogadorController;
import br.edu.ifpr.model.entities.Jogador;

public class TelaConsultarJogadores extends JFrame {

    private JTextArea areaJogadores;
    private JButton btnAtualizar;

    public TelaConsultarJogadores() {
        setTitle("Jogadores Cadastrados");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        criarComponentes();
        montarTela();
        configurarEventos();

        consultarJogadores();
    }

    private void criarComponentes() {
        areaJogadores = new JTextArea();
        areaJogadores.setEditable(false);
        areaJogadores.setFont(new Font("Monospaced", Font.PLAIN, 14));

        btnAtualizar = new JButton("Atualizar Lista");
    }

    private void montarTela() {
        setLayout(new BorderLayout(10, 10));

        areaJogadores.setBorder(
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );

        add(new JScrollPane(areaJogadores), BorderLayout.CENTER);

        JPanel painelBotoes = new JPanel();
        painelBotoes.add(btnAtualizar);

        add(painelBotoes, BorderLayout.SOUTH);
    }

    private void configurarEventos() {
        btnAtualizar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                consultarJogadores();
            }
        });
    }

    private void consultarJogadores() {
        areaJogadores.setText("");

        List<Jogador> jogadores = JogadorController.consultarJogadores();

        if (jogadores == null) {
            areaJogadores.setText("Erro ao consultar os jogadores.");
            return;
        }

        if (jogadores.isEmpty()) {
            areaJogadores.setText("Nenhum jogador cadastrado.");
            return;
        }

        areaJogadores.append("JOGADORES CADASTRADOS\n");
        areaJogadores.append("============================\n\n");

        for (Jogador jogador : jogadores) {
            areaJogadores.append("ID: " + jogador.getIdJogador() + "\n");
            areaJogadores.append("Nome: " + jogador.getNome() + "\n");
            areaJogadores.append("----------------------------\n");
        }
    }
}