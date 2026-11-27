
package br.edu.ifpr.controller;

import java.sql.SQLException;

import br.edu.ifpr.dao.CategoriaDAO;
import br.edu.ifpr.model.entities.Categoria;

//Validar dados e chamar `CategoriaDAO`.
public class CategoriaController {
    private static CategoriaDAO categoriaDAO = new CategoriaDAO();

    //Valida os dados antes de solicitar o cadastro ao DAO.
    public static void cadastrarCategoria(int id, String nome, String descricao) {

        //Verifica se os dados informados são válidos.
        if (!validarCategoria(id, nome, descricao)) {
            System.out.println("Dados da categoria inválidos!");
            return;
        }

        try {
            //Verifica se já existe uma categoria com o mesmo ID.
            if (categoriaDAO.consultarPorId(id) != null) {
                System.out.println("Já existe uma categoria com esse ID!");
                return;
            }

            //Verifica se já existe uma categoria com o mesmo nome.
            if (verificarCategoriaExistente(nome)) {
                System.out.println("Já existe uma categoria com esse nome!");
                return;
            }

            //Cria um objeto Categoria para armazenar os dados informados.
            Categoria categoria = new Categoria();

            //Define o ID, o nome e a descrição da categoria.
            categoria.setIdCategoria(id);
            categoria.setNome(nome.trim());
            categoria.setDescricao(descricao.trim());

            //Envia a categoria ao DAO para realizar a inserção no banco.
            categoriaDAO.inserir(categoria);

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar categoria: " + e.getMessage());
        }
    }

    //Verifica se os dados da categoria são válidos.
    public static boolean validarCategoria(int id, String nome, String descricao) {

        //O ID deve ser positivo.
        if (id <= 0) {
            return false;
        }

        //O nome não pode ser nulo ou vazio.
        if (nome == null || nome.trim().isEmpty()) {
            return false;
        }

        //A descrição não pode ser nula ou vazia.
        if (descricao == null || descricao.trim().isEmpty()) {
            return false;
        }

        return true;
    }

    //Verifica se já existe uma categoria com o mesmo nome.
    public static boolean verificarCategoriaExistente(String nome) {

        //Verifica se o nome informado é válido.
        if (nome == null || nome.trim().isEmpty()) {
            return false;
        }

        try {
            //Consulta todas as categorias cadastradas no banco.
            for (Categoria categoria : categoriaDAO.consultarTodos()) {

                //Compara os nomes ignorando diferenças entre letras maiúsculas e minúsculas.
                if (categoria.getNome().equalsIgnoreCase(nome.trim())) {
                    return true;
                }
            }

        } catch (SQLException e) {
            System.out.println("Erro ao verificar categoria: " + e.getMessage());
        }
        return false;
    }

}