
package br.edu.ifpr.controller;

import java.sql.SQLException;

import br.edu.ifpr.dao.JogadorDAO;
import br.edu.ifpr.model.entities.Jogador;

//Receber o nome e chamar `JogadorDAO`.
public class JogadorController {

    private static JogadorDAO jogadorDAO = new JogadorDAO();

    //Realiza o cadastro de um novo jogador após validar os dados informados.
    public static void cadastrarJogador(int id, String nome) {

        //Verifica se o nome informado é válido.
        if (!validarNome(nome)) {
            System.out.println("Nome inválido!");
            return;
        }

        //Verifica se o ID é um número positivo.
        if (id <= 0) {
            System.out.println("ID inválido! Informe um número positivo.");
            return;
        }

        try {
            //Consulta o banco para verificar se o ID já pertence a outro jogador.
            if (jogadorDAO.consultarPorId(id) != null) {
                System.out.println("Esse ID já está cadastrado!");
                return;
            }

            //Verifica se já existe um jogador cadastrado com o mesmo nome.
            if (jogadorDAO.consultarPorNome(nome.trim()) != null) {
                System.out.println("Esse nome já está cadastrado!");
                return;
            }

            //Cria um novo objeto Jogador para armazenar os dados do cadastro.
            Jogador jogador = new Jogador();

            //Define o ID escolhido pelo jogador.
            jogador.setIdJogador(id);

            //Define o nome, removendo espaços desnecessários no início e no final.
            jogador.setNome(nome.trim());

            //Envia o objeto para o DAO realizar a inserção no banco de dados.
            jogadorDAO.inserir(jogador);

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar jogador: " + e.getMessage());
        }
    }

    //Consulta se o jogador já está cadastrado pelo nome.
    public static void consultarJogadorPorNome(String nome) {

        //Verifica se o nome informado é válido antes de realizar a consulta.
        if (!validarNome(nome)) {
            System.out.println("Nome inválido!");
            return;
        }

        try {
            //Busca no banco de dados um jogador com o nome informado.
            Jogador jogador = jogadorDAO.consultarPorNome(nome.trim());

            //Verifica se a consulta encontrou algum jogador.
            if (jogador != null) {

                //Exibe os dados do jogador encontrado.
                System.out.println("Jogador encontrado!");
                System.out.println("Nome: " + jogador.getNome());
                System.out.println("ID: " + jogador.getIdJogador());

            } else {
                //Informa que não existe um jogador com esse nome cadastrado.
                System.out.println("Jogador não encontrado!");
            }

        } catch (SQLException e) {
            System.out.println("Erro ao consultar jogador: " + e.getMessage());
        }
    }

    //Verifica se o nome informado é válido.
    public static boolean validarNome(String nome) {
        boolean eValido = false;
        //Retorna true se o nome não for nulo nem estiver vazio.
        if (nome != null && !nome.trim().isEmpty()) {
            eValido = true;
        }
        return eValido;
    }
}