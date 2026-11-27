
package br.edu.ifpr.controller;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import br.edu.ifpr.dao.PartidaDAO;
import br.edu.ifpr.dao.PalavraDAO;
import br.edu.ifpr.model.entities.Partida;
import br.edu.ifpr.model.entities.Palavra;

// Controller responsável por iniciar, gerenciar e finalizar partidas.
public class PartidaController {

    private static PartidaDAO partidaDAO = new PartidaDAO();
    private static PalavraDAO palavraDAO = new PalavraDAO();


    // Cria e inicializa uma nova partida.
    public static Partida iniciarPartida(int idJogador, int idCategoria, char dificuldade) {
        try {
            // Verifica se a dificuldade informada é válida.
            if (dificuldade != 'F' && dificuldade != 'M' && dificuldade != 'D') {
                System.out.println("Dificuldade inválida.");
                return null;
            }

            // Consulta as palavras cadastradas na categoria escolhida.
            List<Palavra> palavras = palavraDAO.consultarPorCategoria(idCategoria);

            // Verifica se existem palavras disponíveis na categoria.
            if (palavras == null || palavras.isEmpty()) {
                System.out.println("Não existem palavras nesta categoria.");
                return null;
            }

            // objeto Random para realizar a seleção aleatória.
            Random random = new Random();

            // pega uma palavra aleatória da lista.
            Palavra palavraSelecionada = palavras.get(random.nextInt(palavras.size()));

            // Cria um objeto Partida para armazenar os dados da partida.
            Partida partida = new Partida();

            // Define o jogador que participará da partida.
            partida.setIdJog(idJogador);

            // Define a palavra selecionada para a partida.
            partida.setIdPal(palavraSelecionada.getIdPalavra());

            // Armazena a dificuldade escolhida pelo jogador.
            partida.setDificuldade(dificuldade);

            // Registra a data e o horário em que a partida foi iniciada.
            partida.setDataHora(LocalDateTime.now());

            // Inicializa a pontuação da partida em zero.
            partida.setPontuacao(0);

            // Define o status como true, indicando que a partida está ativa.
            partida.setEstatus(true);

            // Solicita ao DAO que registre a partida no banco de dados.
            partidaDAO.inserir(partida);

            // Retorna o objeto da partida para ser utilizado durante o jogo.
            return partida;

        } catch (Exception e) {
            System.out.println("Erro ao iniciar partida: " + e.getMessage());
            return null;
        }
    }


    // Gerencia uma tentativa do jogador durante a partida.
    public static boolean gerenciarPartida(int idPartida, String resposta) {
        try {
            // Consulta a partida pelo identificador.
            Partida partida = partidaDAO.consultarPorId(idPartida);

            // Verifica se a partida foi encontrada.
            if (partida == null) {
                System.out.println("Partida não encontrada.");
                return false;
            }

            // Verifica se a partida já foi encerrada.
            if (!partida.isEstatus()) {
                System.out.println("Esta partida já foi encerrada.");
                return false;
            }

            // Envia a resposta para o RespostaPartidaController.
            // Ele verifica a resposta e registra a tentativa no banco.
            boolean correta = RespostaPartidaController.processarResposta(idPartida,partida.getIdPal(),resposta);

            // Verifica se o jogador acertou a palavra.
            if (correta == true) {

                // Calcula a pontuação da partida considerando a dificuldade.
                int pontuacao = calcularPontuacao(idPartida);

                // Solicita ao DAO a atualização da pontuação.
                atualizarPontuacao(idPartida, pontuacao);

                // Encerra a partida após o acerto.
                encerrarPartida(idPartida);

                // Informa que o jogador acertou e encerrou a partida.
                System.out.println("Resposta correta!");
                System.out.println("Pontuação obtida: " + pontuacao);
                System.out.println("Partida encerrada.");

            } else {
                // Se o jogador errar, a partida continua ativa.
                System.out.println("Resposta incorreta! Tente novamente.");
            }

            // Retorna true se acertou e false se errou.
            return correta;

        } catch (Exception e) {
            System.out.println("Erro ao gerenciar partida: " + e.getMessage());
            return false;
        }
    }


    // Calcula a pontuação da partida de acordo com os acertos e a dificuldade.
    public static int calcularPontuacao(int idPartida) {
        try {

            // Consulta a partida para descobrir sua dificuldade.
            Partida partida = partidaDAO.consultarPorId(idPartida);

            // Verifica se a partida foi encontrada.
            if (partida == null) {
                System.out.println("Partida não encontrada.");
                return 0;
            }

            // Consulta o RespostaPartidaController para contabilizar os acertos.
            int acertos = RespostaPartidaController.contabilizarAcertos(idPartida);

            // Define o multiplicador de acordo com a dificuldade.
            int multiplicador;

            // Verifica a dificuldade armazenada na partida.
            switch (partida.getDificuldade()) {

                //fácil.
                case 'F':
                    multiplicador = 1;
                    break;

                // média.
                case 'M':
                    multiplicador = 2;
                    break;

                // difícil.
                case 'D':
                    multiplicador = 3;
                    break;

                // se a dificuldade for inválida.
                default:
                    System.out.println("Dificuldade inválida.");
                    return 0;
            }

            // Cada acerto vale 10 pontos multiplicados pela dificuldade.
            return acertos * 10 * multiplicador;

        } catch (Exception e) {
            System.out.println("Erro ao calcular pontuação: " + e.getMessage());
            return 0;
        }
    }


    // Solicita ao DAO a atualização da pontuação da partida.
    public static void atualizarPontuacao(int idPartida, int pontuacao) {
        try {

            // Verifica se a pontuação informada não é negativa.
            if (pontuacao < 0) {
                System.out.println("Pontuação inválida.");
                return;
            }
            // Solicita ao DAO a atualização da pontuação no banco.
            partidaDAO.atualizarPontuacao(idPartida, pontuacao);

        } catch (Exception e) {
            System.out.println("Erro ao atualizar pontuação: " + e.getMessage());
        }
    }


    // Encerra uma partida e atualiza seu status no banco.
    public static void encerrarPartida(int idPartida) {
        try {
            // Consulta a partida pelo seu identificador.
            Partida partida = partidaDAO.consultarPorId(idPartida);

            // Verifica se a partida foi encontrada.
            if (partida == null) {
                System.out.println("Partida não encontrada.");
                return;
            }

            // Verifica se a partida já está encerrada.
            if (!partida.isEstatus()) {
                System.out.println("A partida já está encerrada.");
                return;
            }

            // Atualiza o status da partida para false.
            partidaDAO.atualizarStatus(idPartida, false);

            // Informa que a partida foi encerrada.
            System.out.println("Partida encerrada com sucesso.");

        } catch (Exception e) {
            System.out.println("Erro ao encerrar partida: " + e.getMessage());
        }
    }


    // Consulta o histórico de partidas de determinado jogador.
    public static List<Partida> consultarHistorico(int idJogador) {
        try {
            // Consulta no DAO todas as partidas vinculadas ao jogador.
            List<Partida> partidas = partidaDAO.consultarPorJogador(idJogador);

            // Verifica se o jogador possui partidas registradas.
            if (partidas == null || partidas.isEmpty()) {
                System.out.println("Nenhuma partida encontrada para este jogador.");
                return new ArrayList<>();
            }

            // Retorna a lista de partidas encontradas.
            return partidas;

        } catch (Exception e) {
            System.out.println("Erro ao consultar histórico: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}