package br.edu.ifpr.controller;

import java.util.List;

import br.edu.ifpr.dao.PalavraDAO;
import br.edu.ifpr.dao.CategoriaDAO;
import br.edu.ifpr.model.entities.Palavra;
import br.edu.ifpr.model.entities.Categoria;

// Validar palavras e chamar PalavraDAO.
public class PalavraController {

    private static PalavraDAO palavraDAO = new PalavraDAO();
    private static CategoriaDAO categoriaDAO = new CategoriaDAO();

    // Cadastra uma palavra após validar os dados e verificar se a categoria existe.
    public static void cadastrarPalavra(Palavra palavra) {
        try {
            // Verifica se os dados da palavra são válidos.
            if (!validarPalavra(palavra)) {
                System.out.println("Dados da palavra inválidos!");
                return;
            }

            // Verifica se a categoria associada existe.
            if (!verificarCategoria(palavra.getIdCat())) {
                System.out.println("Categoria não encontrada!");
                return;
            }

            // Cadastra a palavra no banco de dados.
            palavraDAO.inserir(palavra);

        } catch (Exception e) {
            System.out.println("Erro ao cadastrar palavra: " + e.getMessage());
        }
    }

    // Verifica se os dados da palavra e suas dicas são válidos.
    public static boolean validarPalavra(Palavra palavra) {

        // Verifica se a palavra foi informada.
        if (palavra == null || palavra.getPalavraCorreta() == null) {
            return false;
        }

        // Verifica se as duas dicas foram informadas.
        if (palavra.getDica1() == null ||  palavra.getDica2() == null) {
            return false;
        }

        return true;
    }

    // Verifica se a categoria associada à palavra existe.
    public static boolean verificarCategoria(int idCategoria) {
        try {
            Categoria categoria = categoriaDAO.consultarPorId(idCategoria);

            // Retorna verdadeiro caso a categoria exista.
            return categoria != null;

        } catch (Exception e) {
            System.out.println("Erro ao verificar categoria: " + e.getMessage());
            return false;
        }
    }

    // Seleciona as palavras que serão utilizadas na partida,conforme a categoria escolhida.
    public static List<Palavra> selecionarPalavras(int idCategoria) {
        try {
            // Verifica se a categoria existe.
            if (!verificarCategoria(idCategoria)) {
                System.out.println("Categoria não encontrada!");
                return null;
            }

            // Consulta as palavras pertencentes à categoria.
            return palavraDAO.consultarPorCategoria(idCategoria);

        } catch (Exception e) {
            System.out.println("Erro ao selecionar palavras: " + e.getMessage());
            return null;
        }
    }

    // Determina a quantidade máxima de dicas de acordo com a dificuldade.
    public static int consultarQuantidadeDicas(char dificuldade) {

        switch (Character.toUpperCase(dificuldade)) {

            case 'F':
                return 2;

            case 'M':
                return 1;

            case 'D':
                return 0;

            default:
                return -1;
        }
    }

    // Consulta uma dica específica da palavra.
    public static String consultarDica(int idPalavra, int numeroDica) {
        try {

            // Consulta a palavra pelo seu ID.
            Palavra palavra = palavraDAO.consultarPorId(idPalavra);

            if (palavra == null) {
                System.out.println("Palavra não encontrada!");
                return null;
            }

            // Retorna a primeira dica.
            if (numeroDica == 1) {
                return palavra.getDica1();
            }

            // Retorna a segunda dica.
            if (numeroDica == 2) {
                return palavra.getDica2();
            }

             //senao
            System.out.println("Número de dica inválido!");
            return null;

        } catch (Exception e) {
            System.out.println("Erro ao consultar dica: " + e.getMessage());
            return null;
        }
    }

    // Verifica se a dica solicitada é permitida pela dificuldade.
    public static String solicitarDica(int idPalavra, char dificuldade, int numeroDica) {

        // Consulta a quantidade de dicas permitidas.
        int quantidadeDicas = consultarQuantidadeDicas(dificuldade);

        // Verifica se a dificuldade é válida.
        if (quantidadeDicas == -1) {
            System.out.println("Dificuldade inválida!");
            return null;
        }

        // Verifica se a dificuldade permite dicas.
        if (quantidadeDicas == 0) {
            System.out.println("Esta dificuldade não permite dicas!");
            return null;
        }

        // Verifica se a dica solicitada está dentro do limite.
        if (numeroDica > quantidadeDicas || numeroDica < 1) {
            System.out.println("Esta dica não está disponível nesta dificuldade!");
            return null;
        }

        // Retorna a dica.
        return consultarDica(idPalavra, numeroDica);
    }

}