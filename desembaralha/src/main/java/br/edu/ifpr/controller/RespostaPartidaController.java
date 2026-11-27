
package br.edu.ifpr.controller;

import java.util.List;

import br.edu.ifpr.dao.PalavraDAO;
import br.edu.ifpr.dao.RespostaPartidaDAO;
import br.edu.ifpr.model.entities.Palavra;
import br.edu.ifpr.model.entities.RespostaPartida;

// Controller responsável por verificar respostas e registrar os resultados.
public class RespostaPartidaController {

    private static RespostaPartidaDAO respostaDAO = new RespostaPartidaDAO();
    private static PalavraDAO palavraDAO = new PalavraDAO();


    // Compara a resposta digitada com a palavra correta.
    public static boolean verificarResposta(int idPartida, int idPalavra, String resposta) {
        try {

            // Verifica se a resposta foi informada.
            if (resposta == null || resposta.trim().isEmpty()) {
                return false;
            }

            // Consulta a palavra pelo seu identificador.
            Palavra palavra = palavraDAO.consultarPorId(idPalavra);

            // Verifica se a palavra foi encontrada no banco.
            if (palavra == null) {
                System.out.println("Palavra não encontrada.");
                return false;
            }

            // Compara a resposta digitada com a palavra correta.
            // equalsIgnoreCase ignora diferenças entre maiúsculas e minúsculas.
            // trim remove espaços desnecessários no início e no final.
            return palavra.getPalavraCorreta().equalsIgnoreCase(resposta.trim());

        } catch (Exception e) {
            System.out.println("Erro ao verificar resposta: " + e.getMessage());
            return false;
        }
    }


    // Processa a resposta, verifica se está correta e registra a tentativa.
    public static boolean processarResposta(int idPartida, int idPalavra, String resposta) {
        // Verifica se a resposta digitada está correta.
        boolean correta = verificarResposta(idPartida, idPalavra, resposta);
        // Registra a resposta e seu resultado no banco de dados.
        registrarResultado(idPartida, resposta, correta);
        // Retorna true se a resposta estiver correta e false se estiver incorreta.
        return correta;
    }


    // Registra a resposta digitada pelo jogador no banco de dados.
    public static void registrarResultado(int idPartida, String resposta, boolean correta) {
        try {
            // Cria um objeto RespostaPartida para armazenar os dados da tentativa.
            RespostaPartida respostaPartida = new RespostaPartida();
            // Define o ID da partida à qual a resposta pertence.
            respostaPartida.setIdPar(idPartida);
            // Armazena a resposta digitada pelo jogador.
            respostaPartida.setRespostaDigitada(resposta);
            // Armazena se a resposta foi correta ou incorreta.
            respostaPartida.setCorreta(correta);
            // Solicita ao DAO que insira a resposta no banco de dados.
            respostaDAO.inserir(respostaPartida);

        } catch (Exception e) {
            System.out.println("Erro ao registrar resposta: " + e.getMessage());
        }
    }


    // Contabiliza a quantidade de respostas corretas de uma partida.
    public static int contabilizarAcertos(int idPartida) {
        try {
            // Consulta todas as respostas registradas para a partida.
            List<RespostaPartida> respostas = respostaDAO.consultarPorPartida(idPartida);

            int acertos = 0;

            for (RespostaPartida resposta : respostas) {

                // Verifica se a tentativa atual foi correta.
                if (resposta.isCorreta() == true) {
                    acertos++;
                }
            }
            return acertos;

        } catch (Exception e) {
            System.out.println("Erro ao contabilizar acertos: " + e.getMessage());
            return 0;
        }
    }


    // Contabiliza a quantidade de respostas incorretas de uma partida.
    public static int contabilizarErros(int idPartida) {
        try {
            // Consulta todas as respostas registradas para a partida.
            List<RespostaPartida> respostas = respostaDAO.consultarPorPartida(idPartida);

            int erros = 0;
            for (RespostaPartida resposta : respostas) {

                // Verifica se a tentativa atual foi incorreta.
                if (resposta.isCorreta()==false) {

                    erros++;
                }
            }
            return erros;

        } catch (Exception e) {
            System.out.println("Erro ao contabilizar erros: " + e.getMessage());
            return 0;
        }
    }
}