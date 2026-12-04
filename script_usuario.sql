USE supermercado_isa_yuri;

CREATE TABLE IF NOT EXISTS usuario (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nomeusuario VARCHAR(255) NOT NULL UNIQUE,
    senhahash VARCHAR(60) NOT NULL,
    email VARCHAR(255) NOT NULL,
    token_recuperacao VARCHAR(255) DEFAULT NULL,
    token_expiracao DATETIME DEFAULT NULL
);
