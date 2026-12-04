package br.edu.ifpr.controller;

import java.sql.SQLException;

import br.edu.ifpr.dao.CategoriaDAO;
import br.edu.ifpr.model.entities.Categoria;
import java.util.List;

// Responsável por validar os dados da categoria
// e chamar o CategoriaDAO para realizar as operações no banco.
public class CategoriaController {

    // Cria um objeto DAO para acessar os dados das categorias.
    private static CategoriaDAO categoriaDAO = new CategoriaDAO();

    // Cadastra uma nova categoria recebendo ID, nome e descrição.
    // Retorna a categoria cadastrada ou null caso ocorra algum erro.
    public static Categoria cadastrarCategoria(int id, String nome, String descricao) {

        try {

            // Verifica se os dados informados são válidos.
            if (!validarCategoria(id, nome, descricao)) {
                System.out.println("Dados da categoria inválidos!");
                return null;
            }

            // Remove os espaços antes e depois dos textos.
            nome = nome.trim();
            descricao = descricao.trim();

            // Verifica se já existe uma categoria com o mesmo ID.
            if (categoriaDAO.consultarPorId(id) != null) {
                System.out.println("Já existe uma categoria com esse ID!");
                return null;
            }

            // Verifica se já existe uma categoria com o mesmo nome.
            if (verificarCategoriaExistente(nome)) {
                System.out.println("Já existe uma categoria com esse nome!");
                return null;
            }

            // Cria um objeto Categoria para armazenar os dados.
            Categoria categoria = new Categoria();

            // Define o ID, o nome e a descrição da categoria.
            categoria.setIdCategoria(id);
            categoria.setNome(nome);
            categoria.setDescricao(descricao);

            // Envia a categoria ao DAO para realizar a inserção no banco.
            categoriaDAO.inserir(categoria);

            // Retorna a categoria cadastrada para a interface gráfica.
            return categoria;

        } catch (SQLException e) {

            // Exibe uma mensagem caso ocorra um erro no banco de dados.
            System.out.println("Erro ao cadastrar categoria: " + e.getMessage());
            return null;
        }
    }

    // Verifica se os dados da categoria são válidos.
    // Retorna true se todos os dados estiverem corretos.
    public static boolean validarCategoria(int id, String nome, String descricao) {

        // O ID deve ser positivo.
        if (id <= 0) {
            return false;
        }

        // O nome não pode ser nulo ou vazio.
        if (nome == null || nome.trim().isEmpty()) {
            return false;
        }

        // A descrição não pode ser nula ou vazia.
        if (descricao == null || descricao.trim().isEmpty()) {
            return false;
        }

        return true;
    }

    // Verifica se já existe uma categoria com o mesmo nome.
    // Retorna true se encontrar uma categoria com esse nome.
    public static boolean verificarCategoriaExistente(String nome) {

        // Verifica se o nome informado é válido.
        if (nome == null || nome.trim().isEmpty()) {
            return false;
        }

        try {

            // Consulta todas as categorias cadastradas no banco.
            for (Categoria categoria : categoriaDAO.consultarTodos()) {

                // Compara os nomes ignorando diferenças entre maiúsculas e minúsculas.
                if (categoria.getNome().equalsIgnoreCase(nome.trim())) {
                    return true;
                }
            }

        } catch (SQLException e) {

            // Exibe uma mensagem caso ocorra um erro na consulta.
            System.out.println("Erro ao verificar categoria: " + e.getMessage());
        }

        return false;
    }


    // Consulta todas as categorias cadastradas.
    public static List<Categoria> consultarCategorias() {

        try {
            return categoriaDAO.consultarTodos();

        } catch (SQLException e) {
            System.out.println(
                "Erro ao consultar categorias: " + e.getMessage()
            );
            return null;
        }
    }

    // Consulta uma categoria pelo ID.
    public static Categoria consultarCategoriaPorId(int id) {

        try {
            return categoriaDAO.consultarPorId(id);

        } catch (SQLException e) {
            System.out.println(
                "Erro ao consultar categoria: " + e.getMessage()
            );
            return null;
        }
    }

}