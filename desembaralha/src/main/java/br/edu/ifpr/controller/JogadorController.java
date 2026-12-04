
package br.edu.ifpr.controller;

import java.sql.SQLException;
import java.util.List;

import br.edu.ifpr.dao.JogadorDAO;
import br.edu.ifpr.model.entities.Jogador;

// Responsável por validar os dados do jogador e chamar o JogadorDAO para realizar as operações no banco.
public class JogadorController {

    // Cria um objeto DAO para acessar os dados dos jogadores.
    private static JogadorDAO jogadorDAO = new JogadorDAO();

    // Cadastra um novo jogador recebendo seu nome.
    // Retorna o objeto Jogador cadastrado para a interface gráfica.
    // Retorna null caso os dados sejam inválidos ou ocorra um erro.
    public static Jogador cadastrarJogador(String nome) {

        try {

            // Verifica se o nome foi informado corretamente.
            if (!validarNome(nome)) {
                System.out.println("O nome do jogador não pode estar vazio.");
                return null;
            }

            // Remove os espaços antes e depois do nome.
            nome = nome.trim();

            // Verifica se já existe um jogador cadastrado com esse nome.
            // Caso exista, impede o cadastro duplicado.
            if (jogadorDAO.consultarPorNome(nome) != null) {
                System.out.println("Já existe um jogador cadastrado com esse nome.");
                return null;
            }

            // Consulta todos os jogadores cadastrados no banco.
            // Essa consulta será utilizada para definir o próximo ID.
            List<Jogador> jogadores = jogadorDAO.consultarTodos();

            // Define o primeiro ID como 1.
            int proximoId = 1;

            // Percorre os jogadores cadastrados para encontrar o maior ID.
            for (Jogador jogadorExistente : jogadores) {

                // Se encontrar um ID maior ou igual ao próximo ID,
                // atualiza o valor para o ID seguinte.
                if (jogadorExistente.getIdJogador() >= proximoId) {
                    proximoId = jogadorExistente.getIdJogador() + 1;
                }
            }

            // Cria um novo objeto Jogador para armazenar os dados.
            Jogador jogador = new Jogador();

            // Define o ID e o nome do jogador.
            jogador.setIdJogador(proximoId);
            jogador.setNome(nome);

            // Envia o objeto para o DAO realizar a inserção no banco.
            jogadorDAO.inserir(jogador);

            // Retorna o jogador cadastrado para a interface gráfica.
            return jogador;

        } catch (SQLException e) {

            // Exibe uma mensagem caso ocorra um erro no banco de dados.
            System.out.println("Erro ao cadastrar jogador: " + e.getMessage());
            return null;
        }
    }

    // Consulta um jogador pelo nome informado.
    // Retorna o jogador encontrado ou null caso não exista.
    public static Jogador consultarJogadorPorNome(String nome) {

        try {

            // Verifica se o nome informado é válido.
            if (!validarNome(nome)) {
                System.out.println("Informe um nome válido para consulta.");
                return null;
            }

            // Remove espaços desnecessários e realiza a consulta no DAO.
            return jogadorDAO.consultarPorNome(nome.trim());

        } catch (SQLException e) {

            // Exibe uma mensagem caso ocorra um erro na consulta.
            System.out.println("Erro ao consultar jogador: " + e.getMessage());
            return null;
        }
    }

    // Verifica se o nome do jogador foi preenchido.
    // Retorna true se for válido e false caso esteja vazio ou seja null.
    public static boolean validarNome(String nome) {

        return nome != null && !nome.trim().isEmpty();
    }

    public static List<Jogador> consultarJogadores() {
    try {
        return jogadorDAO.consultarTodos();
    } catch (SQLException e) {
        System.out.println("Erro ao consultar jogadores: " + e.getMessage());
        return null;
    }
}

public static Jogador consultarJogadorPorId(int id) {
    try {
        return jogadorDAO.consultarPorId(id);
    } catch (SQLException e) {
        System.out.println("Erro ao consultar jogador: " + e.getMessage());
        return null;
    }
}
}