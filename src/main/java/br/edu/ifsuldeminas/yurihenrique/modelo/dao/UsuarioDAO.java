package br.edu.ifsuldeminas.yurihenrique.modelo.dao;

import br.edu.ifsuldeminas.yurihenrique.modelo.entidade.Usuario;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.List;
import org.mindrot.jbcrypt.BCrypt;

public class UsuarioDAO extends GenericoDAO<Usuario> {

    public void registrarUsuario(String nomeUsuario, String senhaSimples, String email) {
        String hashDeSenha = BCrypt.hashpw(senhaSimples, BCrypt.gensalt());
        String sql = "INSERT INTO usuario (nomeusuario, senhahash, email) VALUES (?, ?, ?)";
        save(sql, nomeUsuario, hashDeSenha, email);
    }

    public Usuario buscarUsuarioPorNomeUsuario(String nomeUsuario) {
        String sql = "SELECT * FROM usuario WHERE nomeusuario = ?";
        return buscarPorId(sql, new UsuarioRowMapper(), nomeUsuario);
    }

    public Usuario buscarUsuarioPorEmail(String email) {
        String sql = "SELECT * FROM usuario WHERE email = ?";
        return buscarPorId(sql, new UsuarioRowMapper(), email);
    }

    public void salvarTokenRecuperacao(String email, String token, Timestamp expiracao) {
        String sql = "UPDATE usuario SET token_recuperacao = ?, token_expiracao = ? WHERE email = ?";
        save(sql, token, expiracao, email);
    }

    public Usuario buscarUsuarioPorToken(String token) {
        String sql = "SELECT * FROM usuario WHERE token_recuperacao = ?";
        return buscarPorId(sql, new UsuarioRowMapper(), token);
    }

    public void atualizarSenhaEInvalidarToken(int idUsuario, String novaSenhaSimples) {
        String novoHash = BCrypt.hashpw(novaSenhaSimples, BCrypt.gensalt());
        String sql = "UPDATE usuario SET senhahash = ?, token_recuperacao = NULL, token_expiracao = NULL WHERE id = ?";
        save(sql, novoHash, idUsuario);
    }

    public void atualizarSenha(String nomeUsuario, String novaSenhaSimples) {
        String novoHash = BCrypt.hashpw(novaSenhaSimples, BCrypt.gensalt());
        String sql = "UPDATE usuario SET senhahash = ? WHERE nomeusuario = ?";
        save(sql, novoHash, nomeUsuario);
    }

    public List<Usuario> buscarTodosUsuarios() {
        String sql = "SELECT * FROM usuario";
        return buscarTodos(sql, new UsuarioRowMapper());
    }

    private static class UsuarioRowMapper implements RowMapper<Usuario> {
        @Override
        public Usuario mapRow(ResultSet rs) throws SQLException {
            Usuario usuario = new Usuario();
            usuario.setId(rs.getInt("id"));
            usuario.setNomeUsuario(rs.getString("nomeusuario"));
            usuario.setSenhaHash(rs.getString("senhahash"));
            usuario.setEmail(rs.getString("email"));
            try {
                usuario.setTokenRecuperacao(rs.getString("token_recuperacao"));
                usuario.setTokenExpiracao(rs.getTimestamp("token_expiracao"));
            } catch (SQLException e) {
                // Tratamento caso as colunas de token ainda não estejam criadas
            }
            return usuario;
        }
    }
}
