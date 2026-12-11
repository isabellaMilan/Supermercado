-- Schema PostgreSQL para o projeto Supermercado (yurihenrique)
-- Compatível com os DAOs do projeto.

CREATE TABLE IF NOT EXISTS categoria (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(255) NOT NULL
);

CREATE TABLE IF NOT EXISTS clientes (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(255),
    cpf VARCHAR(30),
    email VARCHAR(255),
    telefone VARCHAR(50),
    endereco VARCHAR(255),
    cidade VARCHAR(100),
    estado VARCHAR(50),
    cep VARCHAR(20)
);

CREATE TABLE IF NOT EXISTS fornecedores (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(255),
    cnpj VARCHAR(30),
    email VARCHAR(255),
    telefone VARCHAR(50),
    endereco VARCHAR(255),
    cidade VARCHAR(100),
    estado VARCHAR(50),
    cep VARCHAR(20)
);

CREATE TABLE IF NOT EXISTS funcionarios (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(255),
    cpf VARCHAR(30),
    email VARCHAR(255),
    telefone VARCHAR(50),
    cargo VARCHAR(100),
    salario NUMERIC(12,2),
    dataadmissao VARCHAR(30)
);

CREATE TABLE IF NOT EXISTS usuario (
    id SERIAL PRIMARY KEY,
    nomeusuario VARCHAR(100) NOT NULL UNIQUE,
    senhahash VARCHAR(255) NOT NULL,
    email VARCHAR(255),
    token_recuperacao VARCHAR(255),
    token_expiracao TIMESTAMP
);

CREATE TABLE IF NOT EXISTS marcas (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(255),
    descricao TEXT
);

CREATE TABLE IF NOT EXISTS unidadesmedida (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(255),
    sigla VARCHAR(20),
    descricao TEXT
);

CREATE TABLE IF NOT EXISTS produto (
    idproduto SERIAL PRIMARY KEY,
    nome VARCHAR(255),
    descricao TEXT,
    preco NUMERIC(12,2),
    precocusto NUMERIC(12,2),
    categoriaid INTEGER REFERENCES categoria(id),
    marcaid INTEGER REFERENCES marcas(id),
    unidadeid INTEGER REFERENCES unidadesmedida(id),
    fornecedorid INTEGER REFERENCES fornecedores(id)
);

CREATE TABLE IF NOT EXISTS estoque (
    id SERIAL PRIMARY KEY,
    produtoid INTEGER REFERENCES produto(idproduto),
    quantidadetotal NUMERIC(12,3) DEFAULT 0,
    quantidademinima NUMERIC(12,3) DEFAULT 0,
    quantidademaxima NUMERIC(12,3) DEFAULT 0,
    ultimaatualizacao VARCHAR(30)
);

CREATE TABLE IF NOT EXISTS promocoes (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(255),
    descricao TEXT,
    tipo VARCHAR(50),
    valor NUMERIC(12,2),
    datainicio VARCHAR(30),
    datafim VARCHAR(30)
);

CREATE TABLE IF NOT EXISTS produtospromocao (
    id SERIAL PRIMARY KEY,
    promocaoid INTEGER REFERENCES promocoes(id),
    produtoid INTEGER REFERENCES produto(idproduto),
    data VARCHAR(30)
);

CREATE TABLE IF NOT EXISTS vendas (
    id SERIAL PRIMARY KEY,
    clienteid INTEGER REFERENCES clientes(id),
    datavenda VARCHAR(30),
    subtotal NUMERIC(12,2) DEFAULT 0,
    desconto NUMERIC(12,2) DEFAULT 0,
    imposto NUMERIC(12,2) DEFAULT 0,
    total NUMERIC(12,2) DEFAULT 0,
    status VARCHAR(50),
    observacoes TEXT,
    data VARCHAR(30)
);

CREATE TABLE IF NOT EXISTS itensvenda (
    id SERIAL PRIMARY KEY,
    vendaid INTEGER REFERENCES vendas(id) ON DELETE CASCADE,
    produtoid INTEGER REFERENCES produto(idproduto),
    quantidade NUMERIC(12,3),
    precounitario NUMERIC(12,2),
    desconto NUMERIC(12,2) DEFAULT 0,
    subtotal NUMERIC(12,2) DEFAULT 0,
    data VARCHAR(30)
);

CREATE TABLE IF NOT EXISTS itensentradaestoque (
    id SERIAL PRIMARY KEY,
    entradaid INTEGER,
    produtoid INTEGER REFERENCES produto(idproduto),
    quantidade NUMERIC(12,3),
    precounitario NUMERIC(12,2),
    subtotal NUMERIC(12,2) DEFAULT 0,
    data VARCHAR(30)
);

CREATE INDEX IF NOT EXISTS idx_produto_categoria ON produto(categoriaid);
CREATE INDEX IF NOT EXISTS idx_produto_marca ON produto(marcaid);
CREATE INDEX IF NOT EXISTS idx_estoque_produto ON estoque(produtoid);
CREATE INDEX IF NOT EXISTS idx_itensvenda_venda ON itensvenda(vendaid);
CREATE INDEX IF NOT EXISTS idx_itensentrada_entrada ON itensentradaestoque(entradaid);
