package br.edu.ifsuldeminas.yurihenrique.modelo.dao;

import br.edu.ifsuldeminas.yurihenrique.modelo.entidade.Categoria;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class CategoriaDAO extends GenericoDAO<Categoria> {

    public void salvar(Categoria objCategoria) {
        String sql = "INSERT INTO categoria (nome) VALUES (?)";
        save(sql, objCategoria.getNome());
    }

    public void alterar(Categoria objCategoria) {
        String sql = "UPDATE categoria SET nome=? WHERE id=?";
        save(sql, objCategoria.getNome(), objCategoria.getId());
    }

    public void excluir(Categoria objCategoria) {
        String sql = "DELETE FROM categoria WHERE id=?";
        save(sql, objCategoria.getId());
    }
    
    public Categoria buscarCategoriaPorId (int id) {
        String sql = "select * from categoria where id=?";
        return buscarPorId(sql, new CategoriaRowMapper(), id);
    }

    public List<Categoria> buscarTodosCategoria() {
        String sql = "SELECT * FROM categoria";
        return buscarTodos(sql, new CategoriaRowMapper());
    }

    private static class CategoriaRowMapper implements RowMapper<Categoria> {
        @Override
        public Categoria mapRow(ResultSet rs) throws SQLException {
            Categoria objCategoria = new Categoria();
            objCategoria.setId(rs.getInt("id"));
            objCategoria.setNome(rs.getString("nome"));
            return objCategoria;
        }
    }
}
