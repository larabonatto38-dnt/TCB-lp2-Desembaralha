
# Desembaralha

Trabalho de Conclusão Bimestral (TCB) de Linguagem de Programação II — IFPR Campus Cascavel, Técnico em Informática.

O jogo foi desenvolvido por **Lara Regina Bonatto & Amanda Rayssa Zanotto Cunha**, estudantes do Técnico em Informática, para demonstrar conhecimentos de programação orientada a objetos, Java, banco de dados, SQL, JDBC, operações CRUD e desenvolvimento de interfaces gráficas.

**Desembaralha** é um jogo educativo de palavras desenvolvido em Java, no qual o jogador precisa descobrir palavras que aparecem com suas letras embaralhadas. O jogo permite escolher uma categoria e um nível de dificuldade, testar conhecimentos sobre diferentes assuntos e acompanhar o desempenho por meio de um histórico de partidas.

Além da experiência de jogo, o projeto possui funcionalidades administrativas para cadastrar, consultar, atualizar e excluir categorias e palavras, além de registrar jogadores, partidas e respostas no banco de dados MySQL.

O sistema foi desenvolvido utilizando **Java Swing** para a interface gráfica, **MySQL** para armazenamento dos dados e **JDBC** para comunicação entre a aplicação e o banco de dados. A organização do código segue o padrão MVC, separando entidades, acesso aos dados, regras de negócio e interface.

## Instalação e pré-requisitos

**Pré-requisitos:**

- **JDK 21 ou superior** — necessário para compilar e executar o projeto.
- **MySQL Server** — para criar e armazenar os dados do jogo.
- **Maven** — para gerenciar as dependências do projeto.
- **Visual Studio Code**, IntelliJ IDEA ou outra IDE Java.
- **MySQL Workbench** ou outro cliente MySQL — recomendado para visualizar e administrar o banco de dados.

> De preferência, utilize a IDE em que o projeto foi desenvolvido e testado.

**Instalação:**

1. Baixe ou clone o projeto:

   ```bash
   git clone https://github.com/larabonatto38-dnt/TCB-lp2-Desembaralha.git
   cd TCB-lp2-Desembaralha
   ```

2. Crie o banco de dados MySQL utilizando o script SQL disponibilizado no projeto:

   ```sql
   source caminho/do/script.sql;
   ```

   O banco de dados utilizado pelo sistema é chamado `desembaralha`.

3. Configure a conexão com o banco de dados no arquivo `Conexao.java`, informando o endereço do servidor, o nome do banco, o usuário e a senha do MySQL.

4. Compile e execute o projeto utilizando o Maven:

   ```bash
   mvn clean compile
   ```

   Para executar pela IDE, abra o projeto Maven e rode a classe `Main.java`.

> O servidor MySQL precisa estar ativo e o banco de dados configurado antes de iniciar o jogo. Na primeira execução, o sistema pode inserir automaticamente categorias e palavras iniciais para permitir que o jogador comece a jogar.

## Uso e exemplos

Após iniciar a aplicação, a tela inicial apresenta as opções principais do sistema:

1. **Jogadores** — permite cadastrar novos jogadores e consultar os jogadores existentes.
2. **Jogar** — inicia o processo de escolha da dificuldade e permite começar uma partida.
3. **Categorias** — permite cadastrar e consultar categorias de palavras.
4. **Palavras** — permite cadastrar e consultar palavras associadas às categorias.
5. **Histórico** — permite consultar as partidas registradas e limpar os registros do banco de dados.
6. **Tutorial** — apresenta as instruções para jogar.

### Como jogar

1. Acesse a opção **Jogar**.
2. Escolha a dificuldade: Fácil, Médio ou Difícil.
3. Selecione o jogador e a categoria desejada, conforme solicitado pelo sistema.
4. Uma palavra será apresentada com suas letras embaralhadas.
5. Digite a resposta tentando descobrir a palavra correta.
6. Utilize as dicas disponíveis de acordo com a dificuldade escolhida.
7. Ao acertar, a partida é finalizada e a pontuação é registrada no banco de dados.

As partidas ficam vinculadas ao jogador, permitindo consultar posteriormente o histórico, a dificuldade escolhida, a pontuação e o resultado.

## Estrutura do projeto

```text
TCB-lp2-Desembaralha/
├── README.md
├── pom.xml
├── desembaralha.sql
└── src/
    └── main/
        └── java/
            └── br/
                └── edu/
                    └── ifpr/
                        ├── Main.java
                        ├── InicializadorDados.java
                        ├── controller/
                        │   ├── CategoriaController.java
                        │   ├── JogadorController.java
                        │   ├── PalavraController.java
                        │   ├── PartidaController.java
                        │   └── RespostaPartidaController.java
                        ├── dao/
                        │   ├── Conexao.java
                        │   ├── CategoriaDAO.java
                        │   ├── JogadorDAO.java
                        │   ├── PalavraDAO.java
                        │   ├── PartidaDAO.java
                        │   ├── RespostaPartidaDAO.java
                        │   └── LimpezaDAO.java
                        ├── model/
                        │   └── entities/
                        │       ├── Categoria.java
                        │       ├── Jogador.java
                        │       ├── Palavra.java
                        │       ├── Partida.java
                        │       └── RespostaPartida.java
                        └── view/
                            ├── TelaCadastroJogador.java
                            ├── TelaCategorias.java
                            ├── TelaConsultarCategorias.java
                            ├── TelaConsultarJogadores.java
                            ├── TelaConsultarPalavras.java
                            ├── TelaDificuldade.java
                            ├── TelaHistorico.java
                            ├── TelaInicial.java
                            ├── TelaJogo.java
                            ├── TelaOpcoesCategorias.java
                            └── TelaOpcoesJogadores.java
                            └── TelaOpcoesPalavras.java
                            └── TelaPalavras.java
                            └── TelaTutorial.java
```

- **`Main.java`** — ponto de entrada da aplicação. Realiza a conexão com o banco de dados, inicializa os dados necessários e abre a tela inicial.
- **`InicializadorDados.java`** — insere categorias e palavras iniciais para que o jogo tenha conteúdo disponível na primeira execução.
- **`controller/`** — contém as classes responsáveis pelas regras de negócio, validações e comunicação entre as telas e os DAOs.
- **`dao/`** — contém as classes responsáveis pelo acesso ao banco de dados, utilizando JDBC e PreparedStatement para executar operações SQL.
- **`model/entities/`** — contém as entidades que representam os dados do sistema: Categoria, Jogador, Palavra, Partida e RespostaPartida.
- **`view/`** — contém as telas da aplicação desenvolvidas com Java Swing.
- **`script.sql`** — script SQL responsável pela criação do banco de dados, tabelas, chaves primárias e relacionamentos.

## Banco de dados

O banco de dados `desembaralha` utiliza cinco tabelas principais:

| Tabela | Descrição |
| --- | --- |
| `categoria` | Armazena as categorias de palavras. |
| `palavra` | Armazena as palavras e suas dicas, vinculadas a uma categoria. |
| `jogador` | Armazena os jogadores cadastrados. |
| `partida` | Registra as partidas, incluindo dificuldade, data, pontuação e status. |
| `resposta_partida` | Armazena as respostas digitadas durante as partidas e indica se foram corretas. |

O banco utiliza relacionamentos de chave estrangeira para manter a integridade dos dados. Uma categoria pode possuir várias palavras, um jogador pode participar de várias partidas e uma partida pode possuir várias respostas registradas.

## Tecnologias utilizadas

- Java
- Java Swing
- MySQL
- JDBC
- Maven
- Programação Orientada a Objetos
- Padrão MVC