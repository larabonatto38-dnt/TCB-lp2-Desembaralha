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
├── view/
│   ├── TelaInicial.java !TODO
│   ├── TelaJogo.java !TODO
│   ├── TelaCategorias.java !TODO
│   ├── TelaPalavras.java !TODO
│   └── TelaHistorico.java !TODO
│
├── controller/
│   ├── CategoriaController.java !TODO
│   ├── PalavraController.java !TODO
│   ├── JogadorController.java !TODO
│   ├── PartidaController.java !TODO
│   └── RespostaPartidaController.java !TODO
│
└── Main.java !TODO