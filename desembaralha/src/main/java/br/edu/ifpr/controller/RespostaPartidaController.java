
package br.edu.ifpr.controller;

import java.util.List;

import br.edu.ifpr.dao.PalavraDAO;
import br.edu.ifpr.dao.RespostaPartidaDAO;
import br.edu.ifpr.model.entities.Palavra;
import br.edu.ifpr.model.entities.RespostaPartida;

// Responsável por verificar respostas e registrar os resultados das partidas.
public class RespostaPartidaController {

    // Cria objetos DAO para acessar as respostas e palavras.
    private static RespostaPartidaDAO respostaDAO = new RespostaPartidaDAO();
    private static PalavraDAO palavraDAO = new PalavraDAO();

    // Compara a resposta digitada com a palavra correta.
    // Retorna true se estiver correta e false caso contrário.
    public static boolean verificarResposta(int idPartida, int idPalavra, String resposta) {

        try {

            // Verifica se a resposta foi informada.
            if (resposta == null || resposta.trim().isEmpty()) {
                return false;
            }

            // Verifica se os IDs informados são válidos.
            if (idPartida <= 0 || idPalavra <= 0) {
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

            // Exibe uma mensagem caso ocorra um erro na consulta.
            System.out.println("Erro ao verificar resposta: " + e.getMessage());
            return false;
        }
    }

    // Processa a resposta, verifica se está correta e registra a tentativa.
    // Retorna o resultado da verificação.
    public static boolean processarResposta(int idPartida, int idPalavra, String resposta) {

        // Verifica se a resposta digitada está correta.
        boolean correta = verificarResposta(idPartida, idPalavra, resposta);

        // Registra a resposta e seu resultado no banco de dados.
        registrarResultado(idPartida, resposta, correta);

        // Retorna true se a resposta estiver correta e false se estiver incorreta.
        return correta;
    }

    // Registra a resposta digitada pelo jogador no banco de dados.
    // Retorna o objeto registrado ou null caso ocorra algum erro.
    public static RespostaPartida registrarResultado(int idPartida, String resposta, boolean correta) {

        try {

            // Verifica se o ID da partida é válido.
            if (idPartida <= 0) {
                System.out.println("ID da partida inválido!");
                return null;
            }

            // Verifica se a resposta foi informada.
            if (resposta == null || resposta.trim().isEmpty()) {
                System.out.println("A resposta não pode estar vazia!");
                return null;
            }

            // Cria um objeto RespostaPartida para armazenar os dados.
            RespostaPartida respostaPartida = new RespostaPartida();

            // Define o ID da partida à qual a resposta pertence.
            respostaPartida.setIdPar(idPartida);

            // Armazena a resposta digitada pelo jogador.
            respostaPartida.setRespostaDigitada(resposta.trim());

            // Armazena se a resposta foi correta ou incorreta.
            respostaPartida.setCorreta(correta);

            // Solicita ao DAO que insira a resposta no banco de dados.
            respostaDAO.inserir(respostaPartida);

            // Retorna a resposta registrada.
            return respostaPartida;

        } catch (Exception e) {

            // Exibe uma mensagem caso ocorra um erro no registro.
            System.out.println("Erro ao registrar resposta: " + e.getMessage());
            return null;
        }
    }

    // Contabiliza a quantidade de respostas corretas de uma partida.
    public static int contabilizarAcertos(int idPartida) {

        try {

            // Verifica se o ID da partida é válido.
            if (idPartida <= 0) {
                return 0;
            }

            // Consulta todas as respostas registradas para a partida.
            List<RespostaPartida> respostas = respostaDAO.consultarPorPartida(idPartida);

            int acertos = 0;

            // Percorre todas as respostas encontradas.
            for (RespostaPartida resposta : respostas) {

                // Verifica se a tentativa atual foi correta.
                if (resposta.isCorreta()) {
                    acertos++;
                }
            }

            return acertos;

        } catch (Exception e) {

            // Exibe uma mensagem caso ocorra um erro na consulta.
            System.out.println("Erro ao contabilizar acertos: " + e.getMessage());
            return 0;
        }
    }

    // Contabiliza a quantidade de respostas incorretas de uma partida.
    public static int contabilizarErros(int idPartida) {

        try {

            // Verifica se o ID da partida é válido.
            if (idPartida <= 0) {
                return 0;
            }

            // Consulta todas as respostas registradas para a partida.
            List<RespostaPartida> respostas = respostaDAO.consultarPorPartida(idPartida);

            int erros = 0;

            // Percorre todas as respostas encontradas.
            for (RespostaPartida resposta : respostas) {

                // Verifica se a tentativa atual foi incorreta.
                if (!resposta.isCorreta()) {
                    erros++;
                }
            }

            return erros;

        } catch (Exception e) {

            // Exibe uma mensagem caso ocorra um erro na consulta.
            System.out.println("Erro ao contabilizar erros: " + e.getMessage());
            return 0;
        }
    }
}