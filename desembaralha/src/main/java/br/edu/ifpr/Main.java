package br.edu.ifpr;

import java.sql.Connection;
import java.sql.SQLException;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

import br.edu.ifpr.dao.Conexao;
import br.edu.ifpr.view.TelaInicial;

public class Main {

    public static void main(String[] args) {

        try {
            // Testa a conexão com o banco de dados.
            Connection conexao = Conexao.conectar();

            conexao.close();

            // Cadastra as categorias e palavras iniciais.
            InicializadorDados.inicializar();

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    null,
                    "Erro ao conectar ou inicializar o banco de dados: "
                            + e.getMessage());

            return;
        }

        // Abre a tela inicial do jogo.
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                TelaInicial tela = new TelaInicial();
                tela.setVisible(true);
            }
        });
    }
}