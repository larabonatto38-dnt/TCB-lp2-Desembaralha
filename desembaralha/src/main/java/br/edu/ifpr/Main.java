
package br.edu.ifpr;

import java.sql.Connection;
import java.sql.SQLException;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

import br.edu.ifpr.dao.Conexao;
import br.edu.ifpr.view.TelaInicial;

public class Main {

    public static void main(String[] args) {

        // Testa a conexão com o banco de dados.
        try {
            Connection conexao = Conexao.conectar();

            if (conexao != null) {
                System.out.println("Conexão com o banco realizada com sucesso!");
                conexao.close();
            }

        } catch (SQLException e) {

            System.out.println("Erro ao conectar com o banco de dados:");
            System.out.println(e.getMessage());

            JOptionPane.showMessageDialog(
                null,
                "Não foi possível conectar ao banco de dados.\n"
                + e.getMessage(),
                "Erro de conexão",
                JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        // Abre a tela inicial do sistema.
        SwingUtilities.invokeLater(new Runnable() {

            @Override
            public void run() {
                TelaInicial tela = new TelaInicial();
                tela.setVisible(true);
            }
        });
    }
}