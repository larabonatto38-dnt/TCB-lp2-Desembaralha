
package br.edu.ifpr.view;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.format.DateTimeFormatter;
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

import br.edu.ifpr.controller.PartidaController;
import br.edu.ifpr.dao.JogadorDAO;
import br.edu.ifpr.model.entities.Jogador;
import br.edu.ifpr.model.entities.Partida;

public class TelaHistorico extends JFrame {

    private JLabel lblTitulo;
    private JLabel lblIdJogador;

    private JTextField txtIdJogador;

    private JButton btnConsultar;

    private JTextArea areaHistorico;

    private JogadorDAO jogadorDAO;

    public TelaHistorico() {
        setTitle("Histórico de Partidas");
        setSize(600, 450);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        jogadorDAO = new JogadorDAO();

        criarComponentes();
        montarTela();
    }

    private void criarComponentes() {
        lblTitulo = new JLabel(
            "Histórico de Partidas",
            JLabel.CENTER
        );

        lblIdJogador = new JLabel("ID do jogador:");

        txtIdJogador = new JTextField();

        btnConsultar = new JButton("Consultar");

        areaHistorico = new JTextArea();
        areaHistorico.setEditable(false);

        // Ação do botão consultar.
        btnConsultar.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                consultarHistorico();
            }
        });
    }

    private void montarTela() {
        JPanel painelPrincipal = new JPanel(new BorderLayout(10, 10));

        painelPrincipal.setBorder(
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        JPanel painelTitulo = new JPanel(new GridLayout(1, 1));
        painelTitulo.add(lblTitulo);

        JPanel painelConsulta = new JPanel(new GridLayout(2, 2, 5, 5));

        painelConsulta.add(lblIdJogador);
        painelConsulta.add(txtIdJogador);
        painelConsulta.add(new JLabel());
        painelConsulta.add(btnConsultar);

        JScrollPane painelRolagem = new JScrollPane(areaHistorico);

        painelRolagem.setBorder(
            BorderFactory.createTitledBorder("Partidas realizadas")
        );

        JPanel painelSuperior = new JPanel(new BorderLayout(5, 10));

        painelSuperior.add(painelTitulo, BorderLayout.NORTH);
        painelSuperior.add(painelConsulta, BorderLayout.CENTER);

        painelPrincipal.add(painelSuperior, BorderLayout.NORTH);
        painelPrincipal.add(painelRolagem, BorderLayout.CENTER);

        add(painelPrincipal);
    }

    // Consulta e exibe o histórico do jogador.
    private void consultarHistorico() {

        try {
            int idJogador = Integer.parseInt(
                txtIdJogador.getText()
            );

            if (idJogador <= 0) {
                JOptionPane.showMessageDialog(
                    this,
                    "Informe um ID válido."
                );
                return;
            }

            // Consulta o jogador pelo ID.
            Jogador jogador = jogadorDAO.consultarPorId(idJogador);

            if (jogador == null) {
                JOptionPane.showMessageDialog(
                    this,
                    "Jogador não encontrado."
                );
                areaHistorico.setText("");
                return;
            }

            // Consulta as partidas do jogador.
            List<Partida> partidas =
                PartidaController.consultarHistorico(idJogador);

            areaHistorico.setText("");

            areaHistorico.append(
                "JOGADOR: " + jogador.getNome() + "\n"
            );

            areaHistorico.append(
                "ID: " + jogador.getIdJogador() + "\n\n"
            );

            if (partidas.isEmpty()) {
                areaHistorico.append(
                    "Nenhuma partida encontrada para este jogador."
                );
                return;
            }

            DateTimeFormatter formatoData =
                DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

            for (Partida partida : partidas) {

                String dificuldade;

                switch (Character.toUpperCase(
                    partida.getDificuldade()
                )) {

                    case 'F':
                        dificuldade = "Fácil";
                        break;

                    case 'M':
                        dificuldade = "Médio";
                        break;

                    case 'D':
                        dificuldade = "Difícil";
                        break;

                    default:
                        dificuldade = "Desconhecida";
                        break;
                }

                String status;

                if (partida.isEstatus()) {
                    status = "Em andamento";
                } else {
                    status = "Encerrada";
                }

                areaHistorico.append(
                    "------------------------------\n"
                );

                areaHistorico.append(
                    "Partida: " + partida.getIdPartida() + "\n"
                );

                areaHistorico.append(
                    "Palavra ID: " + partida.getIdPal() + "\n"
                );

                areaHistorico.append(
                    "Dificuldade: " + dificuldade + "\n"
                );

                areaHistorico.append(
                    "Data: " + partida.getDataHora().format(formatoData) + "\n"
                );

                areaHistorico.append(
                    "Pontuação: " + partida.getPontuacao() + "\n"
                );

                areaHistorico.append(
                    "Situação: " + status + "\n\n"
                );
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                this,
                "Digite um ID numérico válido."
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Erro ao consultar histórico: " + e.getMessage()
            );
        }
    }

    public JTextArea getAreaHistorico() {
        return areaHistorico;
    }
}