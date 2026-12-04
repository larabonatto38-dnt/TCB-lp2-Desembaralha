# TCB-lp2-Desembaralha
Trabalho de Conclusão Bimestral(TCB) de Linguagem de Programação 2 - 2026 - IFPR Campus Cascavel 

DAO: comunicação com o banco de dados (INSERT, SELECT, UPDATE e DELETE).
Controller: regras de negócio, validações e coordenação das operações.
View: interface com o usuário, recebe entradas e exibe informações

src/main/java/
│
├──dao/
│  ├── Conexao.java #OK
│  ├── CategoriaDAO.java #OK
│  ├── PalavraDAO.java #OK
│  ├── JogadorDAO.java #OK
│  ├── PartidaDAO.java #OK
│  └── RespostaPartidaDAO.java #OK
│
├── model/
│   ── entities/
│   ├── Categoria.java #OK
│   ├── Palavra.java #OK
│   ├── Jogador.java #OK
│   ├── Partida.java #OK
│   └── RespostaPartida.java #OK
│   
│
├── view/ #OK
│                       TelaInicial
                          |
        ┌─────────┬───────┼────────┬──────────┐
        |         |       |        |          |
  Criar Jogador  Jogar  Categorias Histórico Tutorial
        |         |       |        |          |
  TelaCadastro   Tela    Tela     Tela       Tela
  Jogador       Dificuldade Categorias Histórico Tutorial
                  |        |
               TelaJogo  TelaPalavras
│  
│
├── controller/
│   ├── CategoriaController.java #OK
│   ├── PalavraController.java #OK
│   ├── JogadorController.java #OK
│   ├── PartidaController.java #OK
│   └── RespostaPartidaController.java #OK
│
└── Main.java !TODO