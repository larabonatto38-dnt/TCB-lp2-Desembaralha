package br.edu.ifpr.controller;
import java.util.List;

import br.edu.ifpr.dao.PalavraDAO;
import br.edu.ifpr.dao.RespostaPartidaDAO;
import br.edu.ifpr.model.entities.Palavra;
import br.edu.ifpr.model.entities.RespostaPartida;

//Verificar respostas e registrar acertos e erros. 
public class RespostaPartidaController {

    // Instancia os DAOs
    private static RespostaPartidaDAO respostaDAO = new RespostaPartidaDAO();
    private static PalavraDAO palavraDAO = new PalavraDAO();

    // Compara a resposta digitada pelo jogador com a palavra correta.
    public static boolean verificarResposta(int idPalavra, String resposta) {
        try {
            // Consulta no banco a palavra correspondente ao ID informado.
            Palavra palavra = palavraDAO.consultarPorId(idPalavra);

            // ve se a palavra foi encontrada e se a resposta não está vazia.
            if (palavra == null || resposta == null) {
                return false;
            }

            // Compara as palavras ignorando diferenças entre letras maiúsculas e minúsculas.
            // trim() remove espaços desnecessários no início e no final da resposta.
            return palavra.getPalavraCorreta().equalsIgnoreCase(resposta.trim());

        } catch (Exception e) {
            System.out.println("Erro ao verificar resposta: " + e.getMessage());
            return false;
        }
    }

    // Processa a resposta digitada pelo jogador.
    public static boolean processarResposta(int idPartida, int idPalavra, String resposta) {
        // Chama o verificarResposta que compara a resposta com a palavra correta.
        boolean correta = verificarResposta(idPalavra, resposta);

        // Registra no banco a resposta digitada e se ela estava correta.
        registrarResultado(idPartida, resposta, correta);

        return correta;
    }

    // Registra a resposta do jogador no banco de dados.
    public static void registrarResultado(int idPartida, String resposta, boolean correta) {
        try {
            // objeto para armazenar os dados da resposta.
            RespostaPartida respostaPartida = new RespostaPartida();

            // Define a partida à qual a resposta pertence.
            respostaPartida.setIdPar(idPartida);

            // Armazena o texto digitado pelo jogador.
            respostaPartida.setRespostaDigitada(resposta);

            // Armazena se a resposta foi correta ou incorreta.
            respostaPartida.setCorreta(correta);

            // Chama o DAO para inserir a resposta no banco de dados.
            respostaDAO.inserir(respostaPartida);

        } catch (Exception e) {
            System.out.println("Erro ao registrar resposta: " + e.getMessage());
        }
    }

    // Conta quantas respostas corretas foram registradas em uma partida.
    public static int contabilizarAcertos(int idPartida) {
        try {
            // Consulta todas as respostas vinculadas à partida informada.
            List<RespostaPartida> respostas = respostaDAO.consultarPorPartida(idPartida);

            // cont de acertos.
            int acertos = 0;

            // Percorre a lista.
            for (RespostaPartida resposta : respostas) {
                // Verifica se a resposta atual está marcada como correta.
                if (resposta.isCorreta() == true) {
                    acertos++;
                }
            }

            // Retorna a quantidade total de acertos.
            return acertos;

        } catch (Exception e) {
            System.out.println("Erro ao contabilizar acertos: " + e.getMessage());
            return 0;
        }
    }

    // Conta quantas respostas incorretas foram registradas em uma partida.
    public static int contabilizarErros(int idPartida) {
        try {
            // Consulta todas as respostas vinculadas à partida informada.
            List<RespostaPartida> respostas = respostaDAO.consultarPorPartida(idPartida);

            // con de erros.
            int erros = 0;

            // Percorre a lista
            for (RespostaPartida resposta : respostas) {

                // Verifica se a resposta atual está marcada como incorreta.
                if (resposta.isCorreta()==false) {
                    erros++;
                }
            }

            // Retorna a quantidade total de erros.
            return erros;

        } catch (Exception e) {
            System.out.println("Erro ao contabilizar erros: " + e.getMessage());
            return 0;
        }
    }
}