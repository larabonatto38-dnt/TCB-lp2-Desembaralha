
package br.edu.ifpr.controller;

import java.util.List;

import br.edu.ifpr.dao.PalavraDAO;
import br.edu.ifpr.dao.CategoriaDAO;
import br.edu.ifpr.model.entities.Palavra;
import br.edu.ifpr.model.entities.Categoria;

// Responsável por validar os dados das palavras
// e chamar o PalavraDAO para realizar as operações no banco.
public class PalavraController {

    // Cria objetos DAO para acessar as palavras e categorias.
    private static PalavraDAO palavraDAO = new PalavraDAO();
    private static CategoriaDAO categoriaDAO = new CategoriaDAO();

    // Cadastra uma nova palavra.
    // Retorna a palavra cadastrada ou null caso ocorra algum erro.
    public static Palavra cadastrarPalavra(Palavra palavra) {

        try {

            // Verifica se os dados da palavra são válidos.
            if (!validarPalavra(palavra)) {
                System.out.println("Dados da palavra inválidos!");
                return null;
            }

            // Verifica se a categoria associada à palavra existe.
            if (!verificarCategoria(palavra.getIdCat())) {
                System.out.println("Categoria não encontrada!");
                return null;
            }

            // Remove os espaços antes e depois dos textos.
            palavra.setPalavraCorreta(palavra.getPalavraCorreta().trim());
            palavra.setDica1(palavra.getDica1().trim());
            palavra.setDica2(palavra.getDica2().trim());

            // Envia a palavra ao DAO para realizar a inserção no banco.
            palavraDAO.inserir(palavra);

            // Retorna a palavra cadastrada para a interface gráfica.
            return palavra;

        } catch (Exception e) {

            // Exibe uma mensagem caso ocorra um erro no cadastro.
            System.out.println("Erro ao cadastrar palavra: " + e.getMessage());
            return null;
        }
    }

    // Verifica se os dados da palavra e suas dicas são válidos.
    // Retorna true se todos os dados estiverem corretos.
    public static boolean validarPalavra(Palavra palavra) {

        // Verifica se o objeto foi informado.
        if (palavra == null) {
            return false;
        }

        // Verifica se a palavra foi preenchida.
        if (palavra.getPalavraCorreta() == null ||
            palavra.getPalavraCorreta().trim().isEmpty()) {
            return false;
        }

        // Verifica se as duas dicas foram preenchidas.
        if (palavra.getDica1() == null ||
            palavra.getDica1().trim().isEmpty()) {
            return false;
        }

        if (palavra.getDica2() == null ||
            palavra.getDica2().trim().isEmpty()) {
            return false;
        }

        // Verifica se o ID da categoria é positivo.
        if (palavra.getIdCat() <= 0) {
            return false;
        }

        return true;
    }

    // Verifica se a categoria associada à palavra existe.
    // Retorna true caso encontre a categoria.
    public static boolean verificarCategoria(int idCategoria) {

        try {

            // Consulta a categoria pelo ID informado.
            Categoria categoria = categoriaDAO.consultarPorId(idCategoria);

            // Retorna true se a categoria existir.
            return categoria != null;

        } catch (Exception e) {

            // Exibe uma mensagem caso ocorra um erro na consulta.
            System.out.println("Erro ao verificar categoria: " + e.getMessage());
            return false;
        }
    }

    // Seleciona as palavras que serão utilizadas na partida,
    // conforme a categoria escolhida.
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

            // Exibe uma mensagem caso ocorra um erro na consulta.
            System.out.println("Erro ao selecionar palavras: " + e.getMessage());
            return null;
        }
    }

    // Determina a quantidade máxima de dicas de acordo com a dificuldade.
    public static int consultarQuantidadeDicas(char dificuldade) {

        // Converte a dificuldade para letra maiúscula.
        switch (Character.toUpperCase(dificuldade)) {

            // Fácil permite duas dicas.
            case 'F':
                return 2;

            // Médio permite uma dica.
            case 'M':
                return 1;

            // Difícil não permite dicas.
            case 'D':
                return 0;

            // Retorna -1 caso a dificuldade seja inválida.
            default:
                return -1;
        }
    }

    // Consulta uma dica específica da palavra.
    // Retorna a dica solicitada ou null caso não seja encontrada.
    public static String consultarDica(int idPalavra, int numeroDica) {

        try {

            // Consulta a palavra pelo seu ID.
            Palavra palavra = palavraDAO.consultarPorId(idPalavra);

            // Verifica se a palavra existe.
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

            // Exibe uma mensagem caso o número seja inválido.
            System.out.println("Número de dica inválido!");
            return null;

        } catch (Exception e) {

            // Exibe uma mensagem caso ocorra um erro na consulta.
            System.out.println("Erro ao consultar dica: " + e.getMessage());
            return null;
        }
    }

    // Verifica se a dica solicitada é permitida pela dificuldade.
    // Retorna a dica caso esteja disponível.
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

        // Verifica se o número da dica está dentro do limite permitido.
        if (numeroDica > quantidadeDicas || numeroDica < 1) {
            System.out.println("Esta dica não está disponível nesta dificuldade!");
            return null;
        }

        // Consulta e retorna a dica solicitada.
        return consultarDica(idPalavra, numeroDica);
    }
}