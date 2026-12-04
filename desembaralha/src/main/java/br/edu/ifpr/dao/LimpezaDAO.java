package br.edu.ifpr.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class LimpezaDAO {

    // Excluir todos os registros do banco de dados.
    public void limparBancoDados() throws SQLException {

        Connection conexao = Conexao.conectar();

        try {
            conexao.setAutoCommit(false);

            try (PreparedStatement stmt = conexao.prepareStatement(
                    "DELETE FROM resposta_partida")) {
                stmt.executeUpdate();
            }

            try (PreparedStatement stmt = conexao.prepareStatement(
                    "DELETE FROM partida")) {
                stmt.executeUpdate();
            }

            try (PreparedStatement stmt = conexao.prepareStatement(
                    "DELETE FROM palavra")) {
                stmt.executeUpdate();
            }

            try (PreparedStatement stmt = conexao.prepareStatement(
                    "DELETE FROM categoria")) {
                stmt.executeUpdate();
            }

            try (PreparedStatement stmt = conexao.prepareStatement(
                    "DELETE FROM jogador")) {
                stmt.executeUpdate();
            }

            // Reinicia os contadores AUTO_INCREMENT.
            try (PreparedStatement stmt = conexao.prepareStatement(
                    "ALTER TABLE resposta_partida AUTO_INCREMENT = 1")) {
                stmt.executeUpdate();
            }

            try (PreparedStatement stmt = conexao.prepareStatement(
                    "ALTER TABLE partida AUTO_INCREMENT = 1")) {
                stmt.executeUpdate();
            }

            try (PreparedStatement stmt = conexao.prepareStatement(
                    "ALTER TABLE palavra AUTO_INCREMENT = 1")) {
                stmt.executeUpdate();
            }

            conexao.commit();

        } catch (SQLException e) {
            conexao.rollback();
            throw e;

        } finally {
            conexao.setAutoCommit(true);
            conexao.close();
        }
    }
}