create database desembaralha;
use desembaralha;

-- testes
SELECT * FROM categoria;
SELECT * FROM jogador;
SELECT * FROM palavra;

create table categoria(
	id_categoria int not null,
    nome varchar(60) not null,
    descricao varchar(200),
    primary key(id_categoria)
);

create table palavra(
	id_palavra int not null auto_increment,
    palavra_correta varchar(80) not null,
    dica1 varchar(200) not null,
    dica2 varchar(200) not null,
    id_cat int not null,
    constraint FK_Categoria foreign key(id_cat) references categoria(id_categoria),
    primary key(id_palavra)
);

create table jogador(
	id_jogador int not null,
    nome varchar(60) not null,
    primary key(id_jogador)
);

create table partida(
	id_partida int not null auto_increment,
    dificuldade char(20) not null,
    data_hora datetime not null,
    pontuacao int not null,
    estatus boolean not null,
    id_jog int not null,
    constraint FK_Jogador foreign key(id_jog) references jogador(id_jogador),
    id_pal int not null,
    constraint FK_Palavra foreign key(id_pal) references palavra(id_palavra),
    primary key(id_partida)
);

create table resposta_partida(
	id_resposta int not null auto_increment,
    resposta_digitada varchar(80) not null,
    correta boolean not null,
    id_par int not null,
    constraint FK_Partida foreign key(id_par) references partida(id_partida),
    primary key(id_resposta)
);

