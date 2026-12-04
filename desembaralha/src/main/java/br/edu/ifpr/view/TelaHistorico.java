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
import br.edu.ifpr.dao.LimpezaDAO;
import br.edu.ifpr.model.entities.Jogador;
import br.edu.ifpr.model.entities.Partida;

public class TelaHistorico extends JFrame {

    private JLabel lblTitulo;
    private JLabel lblIdJogador;

    private JTextField txtIdJogador;

    private JButton btnConsultar;
    private JButton btnLimparBanco;

    private JTextArea areaHistorico;

    private JogadorDAO jogadorDAO;
    private LimpezaDAO limpezaDAO;

    public TelaHistorico() {
        setTitle("Histórico de Partidas");
        setSize(600, 450);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        jogadorDAO = new JogadorDAO();
        limpezaDAO = new LimpezaDAO();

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
        btnLimparBanco = new JButton("Limpar Banco de Dados");

        areaHistorico = new JTextArea();
        areaHistorico.setEditable(false);

        // Ação do botão consultar.
        btnConsultar.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                consultarHistorico();
            }
        });

        // Ação do botão limpar banco de dados.
        btnLimparBanco.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                limparBancoDados();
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

        JPanel painelInferior = new JPanel();
        painelInferior.add(btnLimparBanco);

        painelPrincipal.add(painelSuperior, BorderLayout.NORTH);
        painelPrincipal.add(painelRolagem, BorderLayout.CENTER);
        painelPrincipal.add(painelInferior, BorderLayout.SOUTH);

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

            Jogador jogador = jogadorDAO.consultarPorId(idJogador);

            if (jogador == null) {
                JOptionPane.showMessageDialog(
                    this,
                    "Jogador não encontrado."
                );
                areaHistorico.setText("");
                return;
            }

            List<Partida> partidas =
                PartidaController.consultarHistorico(idJogador);

            areaHistorico.setText("");

            areaHistorico.append(
                "JOGADOR: " + jogador.getNome() + "\n"
            );

            areaHistorico.append(
                "ID: " + jogador.getIdJogador() + "\n\n"
            );

            if (partidas == null || partidas.isEmpty()) {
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

    // Limpar todos os registros do banco de dados.
    private void limparBancoDados() {

        int confirmacao = JOptionPane.showConfirmDialog(
            this,
            "ATENÇÃO!\n\n"
            + "Essa operação apagará TODOS os registros do banco de dados:\n"
            + "- Respostas das partidas\n"
            + "- Partidas\n"
            + "- Palavras\n"
            + "- Categorias\n"
            + "- Jogadores\n\n"
            + "Essa ação não poderá ser desfeita.\n"
            + "Deseja realmente continuar?",
            "Confirmar exclusão",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
        );

        if (confirmacao == JOptionPane.YES_OPTION) {

            try {
                limpezaDAO.limparBancoDados();

                areaHistorico.setText("");
                txtIdJogador.setText("");

                JOptionPane.showMessageDialog(
                    this,
                    "Todos os registros foram apagados com sucesso!"
                );

            } catch (Exception e) {

                JOptionPane.showMessageDialog(
                    this,
                    "Erro ao limpar o banco de dados: " + e.getMessage()
                );
            }
        }
    }

    public JTextArea getAreaHistorico() {
        return areaHistorico;
    }
}