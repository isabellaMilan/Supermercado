-- Migração: cria estrutura + importa dados (gerado a partir do MySQL local supermercado_isa_yuri)
-- Pode ser executado no Postgres do Render.

BEGIN;

-- =====================
-- ESTRUTURA
-- =====================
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

-- =====================
-- DADOS (do MySQL local)
-- =====================
INSERT INTO categoria (id, nome) VALUES (1,'Bebidas');
INSERT INTO categoria (id, nome) VALUES (2,'Teste');

INSERT INTO clientes (id, nome, cpf, email, telefone, endereco, cidade, estado, cep) VALUES (1,'João de Souza','12345678910','joaozinho@gmail.com','35 98878-0251','Rua Santa Luzia, 458, Centro','Machado','MG','15546000');

INSERT INTO fornecedores (id, nome, cnpj, email, telefone, endereco, cidade, estado, cep) VALUES (1,'João de Souza','1516165','wubuwbd@gmail.com','25948415','Rua ...','Andwiw','SP','48952115');

INSERT INTO marcas (id, nome, descricao) VALUES (2,'Coca-Cola!','Bebidas');

INSERT INTO unidadesmedida (id, nome, sigla, descricao) VALUES (1,'Litros','L','didji');

INSERT INTO produto (idproduto, nome, preco, categoriaid, marcaid, unidadeid, fornecedorid) VALUES (1,'mkmk',4596.00,1,2,1,1);
INSERT INTO produto (idproduto, nome, preco, categoriaid, marcaid, unidadeid, fornecedorid) VALUES (2,'mkmk',4596.00,1,2,1,1);
INSERT INTO produto (idproduto, nome, preco, categoriaid, marcaid, unidadeid, fornecedorid) VALUES (3,'jjjjjj',5988.00,1,2,1,1);

INSERT INTO estoque (id, produtoid, quantidadetotal, quantidademinima, quantidademaxima, ultimaatualizacao) VALUES (1,1,99.00,10.00,1000.00,'2026-08-18 03:00:00');

INSERT INTO vendas (id, clienteid, datavenda, subtotal, desconto, imposto, total, status, observacoes, data) VALUES (3,1,'2026-08-04 00:00:00',4606.00,2.00,15.00,4619.00,'confirmada','...','2026-08-13 01:09:29');

INSERT INTO itensvenda (id, vendaid, produtoid, quantidade, precounitario, desconto, subtotal, data) VALUES (3,3,1,1.00,4596.00,0.00,4596.00,'2026-08-20 03:00:00');
INSERT INTO itensvenda (id, vendaid, produtoid, quantidade, precounitario, desconto, subtotal, data) VALUES (4,3,1,3.00,10.00,2.00,10.00,'2026-08-18 03:00:00');

INSERT INTO itensentradaestoque (id, entradaid, produtoid, quantidade, precounitario, subtotal, data) VALUES (4,1,1,3.00,10.00,10.00,'2026-08-18 03:00:00');

-- =====================
-- AJUSTE DAS SEQUENCES (para próximos INSERTs não colidirem)
-- =====================
SELECT setval(pg_get_serial_sequence('categoria','id'),           COALESCE((SELECT MAX(id) FROM categoria), 0) + 1, false);
SELECT setval(pg_get_serial_sequence('clientes','id'),            COALESCE((SELECT MAX(id) FROM clientes), 0) + 1, false);
SELECT setval(pg_get_serial_sequence('fornecedores','id'),        COALESCE((SELECT MAX(id) FROM fornecedores), 0) + 1, false);
SELECT setval(pg_get_serial_sequence('funcionarios','id'),        COALESCE((SELECT MAX(id) FROM funcionarios), 0) + 1, false);
SELECT setval(pg_get_serial_sequence('usuario','id'),             COALESCE((SELECT MAX(id) FROM usuario), 0) + 1, false);
SELECT setval(pg_get_serial_sequence('marcas','id'),              COALESCE((SELECT MAX(id) FROM marcas), 0) + 1, false);
SELECT setval(pg_get_serial_sequence('unidadesmedida','id'),      COALESCE((SELECT MAX(id) FROM unidadesmedida), 0) + 1, false);
SELECT setval(pg_get_serial_sequence('produto','idproduto'),      COALESCE((SELECT MAX(idproduto) FROM produto), 0) + 1, false);
SELECT setval(pg_get_serial_sequence('estoque','id'),             COALESCE((SELECT MAX(id) FROM estoque), 0) + 1, false);
SELECT setval(pg_get_serial_sequence('promocoes','id'),           COALESCE((SELECT MAX(id) FROM promocoes), 0) + 1, false);
SELECT setval(pg_get_serial_sequence('produtospromocao','id'),    COALESCE((SELECT MAX(id) FROM produtospromocao), 0) + 1, false);
SELECT setval(pg_get_serial_sequence('vendas','id'),              COALESCE((SELECT MAX(id) FROM vendas), 0) + 1, false);
SELECT setval(pg_get_serial_sequence('itensvenda','id'),          COALESCE((SELECT MAX(id) FROM itensvenda), 0) + 1, false);
SELECT setval(pg_get_serial_sequence('itensentradaestoque','id'), COALESCE((SELECT MAX(id) FROM itensentradaestoque), 0) + 1, false);

CREATE INDEX IF NOT EXISTS idx_produto_categoria ON produto(categoriaid);
CREATE INDEX IF NOT EXISTS idx_produto_marca ON produto(marcaid);
CREATE INDEX IF NOT EXISTS idx_estoque_produto ON estoque(produtoid);
CREATE INDEX IF NOT EXISTS idx_itensvenda_venda ON itensvenda(vendaid);
CREATE INDEX IF NOT EXISTS idx_itensentrada_entrada ON itensentradaestoque(entradaid);

COMMIT;
