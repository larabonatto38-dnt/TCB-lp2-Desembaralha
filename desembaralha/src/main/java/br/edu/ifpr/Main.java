
package br.edu.ifpr;

import java.sql.SQLException;
import java.util.List;

import br.edu.ifpr.dao.CategoriaDAO;
import br.edu.ifpr.dao.JogadorDAO;
import br.edu.ifpr.dao.PalavraDAO;

import br.edu.ifpr.model.entities.Categoria;
import br.edu.ifpr.model.entities.Jogador;
import br.edu.ifpr.model.entities.Palavra;
import br.edu.ifpr.view.TelaPalavras;

public class Main {

    public static void main(String[] args) throws SQLException {

        TelaPalavras tela = new TelaPalavras();

        tela.setVisible(true);
    


        /*//Cria os objetos DAO que serão utilizados nos testes.
        CategoriaDAO categoriaDAO = new CategoriaDAO();
        JogadorDAO jogadorDAO = new JogadorDAO();
        PalavraDAO palavraDAO = new PalavraDAO();

        System.out.println("======================================");
        System.out.println(" TESTE DE PERSISTÊNCIA - DESEMBARALHA");
        System.out.println("======================================");

        //==========================================
        // TESTANDO CATEGORIA
        //==========================================

        System.out.println("\n===== TESTANDO CATEGORIA =====");

        //Define os dados da categoria de teste.
        int idCategoriaTeste = 90001;

        //Consulta se a categoria já existe no banco.
        Categoria categoria = categoriaDAO.consultarPorId(idCategoriaTeste);

        //Caso a categoria não exista, realiza a inserção.
        if (categoria == null) {

            categoria = new Categoria();

            categoria.setIdCategoria(idCategoriaTeste);
            categoria.setNome("Categoria Teste");
            categoria.setDescricao("Categoria utilizada para testar a persistência.");

            //Insere a categoria no banco.
            categoriaDAO.inserir(categoria);

        } else {
            System.out.println("Categoria de teste já cadastrada.");
        }

        //Consulta novamente a categoria para verificar a persistência.
        categoria = categoriaDAO.consultarPorId(idCategoriaTeste);

        //Exibe os dados recuperados do banco.
        if (categoria != null) {
            System.out.println("\nCategoria consultada:");
            System.out.println("ID: " + categoria.getIdCategoria());
            System.out.println("Nome: " + categoria.getNome());
            System.out.println("Descrição: " + categoria.getDescricao());
        }

        //==========================================
        // TESTANDO JOGADOR
        //==========================================

        System.out.println("\n===== TESTANDO JOGADOR =====");

        //Define o ID do jogador de teste.
        int idJogadorTeste = 90001;

        //Consulta se o jogador já existe no banco.
        Jogador jogador = jogadorDAO.consultarPorId(idJogadorTeste);

        //Caso o jogador não exista, realiza a inserção.
        if (jogador == null) {

            jogador = new Jogador();

            jogador.setIdJogador(idJogadorTeste);
            jogador.setNome("Jogador Teste");

            //Insere o jogador no banco.
            jogadorDAO.inserir(jogador);

        } else {
            System.out.println("Jogador de teste já cadastrado.");
        }

        //Consulta novamente o jogador para verificar a persistência.
        jogador = jogadorDAO.consultarPorId(idJogadorTeste);

        //Exibe os dados recuperados do banco.
        if (jogador != null) {
            System.out.println("\nJogador consultado:");
            System.out.println("ID: " + jogador.getIdJogador());
            System.out.println("Nome: " + jogador.getNome());
        }

        //==========================================
        // TESTANDO PALAVRA
        //==========================================

        System.out.println("\n===== TESTANDO PALAVRA =====");

        //Define a palavra que será utilizada no teste.
        String palavraTeste = "PERSISTENCIA";

        //Consulta as palavras cadastradas na categoria de teste.
        List<Palavra> palavras = palavraDAO.consultarPorCategoria(idCategoriaTeste);

        //Verifica se a palavra de teste já está cadastrada.
        boolean palavraExistente = false;

        for (Palavra palavra : palavras) {

            //Compara o texto da palavra para evitar duplicações.
            if (palavra.getPalavraCorreta().equalsIgnoreCase(palavraTeste)) {
                palavraExistente = true;
                break;
            }
        }

        //Caso a palavra não exista, realiza a inserção.
        if (!palavraExistente) {

            Palavra palavra = new Palavra();

            //Vincula a palavra à categoria de teste.
            palavra.setIdCat(idCategoriaTeste);

            //Define a palavra correta e suas dicas.
            palavra.setPalavraCorreta(palavraTeste);
            palavra.setDica1("É o armazenamento de dados.");
            palavra.setDica2("Nesta entrega, vocês estão trabalhando com ela.");

            //Insere a palavra no banco.
            palavraDAO.inserir(palavra);

        } else {
            System.out.println("Palavra de teste já cadastrada.");
        }

        //Consulta novamente as palavras da categoria.
        palavras = palavraDAO.consultarPorCategoria(idCategoriaTeste);

        //Exibe todas as palavras encontradas na categoria.
        System.out.println("\nPalavras consultadas na categoria:");

        for (Palavra palavra : palavras) {

            System.out.println("------------------------------");
            System.out.println("ID: " + palavra.getIdPalavra());
            System.out.println("Categoria: " + palavra.getIdCat());
            System.out.println("Palavra: " + palavra.getPalavraCorreta());
            System.out.println("Dica 1: " + palavra.getDica1());
            System.out.println("Dica 2: " + palavra.getDica2());
        }

        //==========================================
        // FINALIZAÇÃO DOS TESTES
        //==========================================

        System.out.println("\n======================================");
        System.out.println(" TESTES DE INSERÇÃO E CONSULTA FINALIZADOS");
        System.out.println("======================================");*/

    }
}