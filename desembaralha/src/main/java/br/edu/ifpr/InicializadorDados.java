
package br.edu.ifpr;

import java.util.List;

import br.edu.ifpr.controller.CategoriaController;
import br.edu.ifpr.controller.PalavraController;
import br.edu.ifpr.model.entities.Categoria;
import br.edu.ifpr.model.entities.Palavra;

public class InicializadorDados {

    public static void inicializar() {

        // Cadastra as categorias, caso ainda não existam.
        cadastrarCategoria(1, "Animais", "Nomes de animais.");
        cadastrarCategoria(2, "Paises", "Nomes de países.");
        cadastrarCategoria(3, "Frutos", "Nomes de frutos botânicos.");
        cadastrarCategoria(4, "Hardware", "Peças e componentes de computadores.");
        cadastrarCategoria(5, "Sistemas Operacionais", "Nomes de sistemas operacionais.");

        // Cadastra as palavras de cada categoria.
        cadastrarPalavrasAnimais();
        cadastrarPalavrasPaises();
        cadastrarPalavrasFrutos();
        cadastrarPalavrasHardware();
        cadastrarPalavrasSistemas();

    }

    // Cadastrar uma categoria caso ela ainda não exista.
    private static void cadastrarCategoria(int id, String nome, String descricao) {

        Categoria categoriaExistente =
                CategoriaController.consultarCategoriaPorId(id);

        if (categoriaExistente == null) {

            CategoriaController.cadastrarCategoria(
                    id,
                    nome,
                    descricao
            );
        }
    }

    // Verifica se a palavra já está cadastrada.
    private static boolean palavraExiste(List<Palavra> palavras, String nome) {

        if (palavras == null) {
            return false;
        }

        for (Palavra palavra : palavras) {

            if (palavra.getPalavraCorreta().equalsIgnoreCase(nome)) {
                return true;
            }
        }

        return false;
    }

    // Cadastra as palavras de uma categoria.
    private static void cadastrarPalavras(
            int idCategoria,
            String descricao,
            String[] palavras) {

        List<Palavra> palavrasCadastradas =
                PalavraController.selecionarPalavras(idCategoria);

        if (palavrasCadastradas == null) {
            System.out.println(
                    "Não foi possível consultar as palavras da categoria "
                    + idCategoria);
            return;
        }

        for (String nome : palavras) {

            if (!palavraExiste(palavrasCadastradas, nome)) {

                Palavra palavra = new Palavra();

                palavra.setPalavraCorreta(nome);
                palavra.setIdCat(idCategoria);

                palavra.setDica1(
                        "Pertence à categoria: " + descricao + "."
                );

                palavra.setDica2(
                        "A palavra possui " + nome.length() + " letras."
                );

                PalavraController.cadastrarPalavra(palavra);
            }
        }
    }

    // CATEGORIA 1: ANIMAIS
    private static void cadastrarPalavrasAnimais() {

        String[] palavras = {
            "abelha",
            "aguia",
            "anta",
            "arara",
            "baleia",
            "barata",
            "beijaflor",
            "borboleta",
            "cachorro",
            "camelo",
            "capivara",
            "cavalo",
            "cobra",
            "coelho",
            "coruja",
            "elefante",
            "formiga",
            "gato",
            "girafa",
            "jacare"
        };

        cadastrarPalavras(1, "Animais", palavras);
    }

    // CATEGORIA 2: PAÍSES
    private static void cadastrarPalavrasPaises() {

        String[] palavras = {
            "Alemanha",
            "Argentina",
            "Australia",
            "Brasil",
            "Canada",
            "Chile",
            "China",
            "Colombia",
            "Cuba",
            "Egito",
            "Espanha",
            "Franca",
            "Grecia",
            "India",
            "Indonesia",
            "Italia",
            "Japao",
            "Mexico",
            "Noruega",
            "Portugal"
        };

        cadastrarPalavras(2, "Países", palavras);
    }

    // CATEGORIA 3: FRUTOS
    private static void cadastrarPalavrasFrutos() {

        String[] palavras = {
            "abacate",
            "abacaxi",
            "acerola",
            "ameixa",
            "amora",
            "banana",
            "cacau",
            "caju",
            "caqui",
            "carambola",
            "cereja",
            "coco",
            "figo",
            "goiaba",
            "graviola",
            "kiwi",
            "laranja",
            "limao",
            "mamao",
            "manga"
        };

        cadastrarPalavras(3, "Frutos", palavras);
    }

    // CATEGORIA 4: HARDWARE
    private static void cadastrarPalavrasHardware() {

        String[] palavras = {
            "processador",
            "memoria",
            "ssd",
            "hd",
            "fonte",
            "gabinete",
            "cooler",
            "ventoinha",
            "monitor",
            "teclado",
            "mouse",
            "webcam",
            "microfone",
            "headset",
            "impressora",
            "roteador",
            "modem",
            "pendrive",
            "placadevideo",
            "placaderede"
        };

        cadastrarPalavras(4, "Hardware", palavras);
    }

    // CATEGORIA 5: SISTEMAS OPERACIONAIS
    private static void cadastrarPalavrasSistemas() {

        String[] palavras = {
            "Linux",
            "Windows",
            "macOS",
            "Android",
            "iOS",
            "Ubuntu",
            "Debian",
            "Fedora",
            "Mint",
            "Arch",
            "Manjaro",
            "PopOS",
            "FreeBSD",
            "OpenBSD",
            "Solaris",
            "ChromeOS",
            "Tizen",
            "HarmonyOS",
            "RedHat",
            "Gentoo"
        };

        cadastrarPalavras(5, "Sistemas Operacionais", palavras);
    }
}