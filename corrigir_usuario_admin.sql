-- Corrige o usuario admin (senha: admin123) com um hash BCrypt valido.
USE supermercado_isa_yuri;
DELETE FROM usuario WHERE nomeusuario = 'admin';
INSERT INTO usuario (nomeusuario, senhahash, email) VALUES
('admin','$2a$10$Fz6g9TSFFwtbOUc3YMdQU.DY2n1wUf3F.1HlYztdpgq08VvU7x7j2','admin@supermercado.com');
-- Mostra quais usuarios ainda tem senha invalida (nao comeca com $2a$):
SELECT id, nomeusuario, LEFT(senhahash, 7) AS inicio, LENGTH(senhahash) AS tamanho FROM usuario;
