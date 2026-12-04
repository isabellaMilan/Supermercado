package br.edu.ifsuldeminas.yurihenrique.modelo.dao;

import br.edu.ifsuldeminas.yurihenrique.modelo.entidade.Marca;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class MarcaDAO extends GenericoDAO<Marca> {

    public void salvar(Marca objMarca) {
        String sql = "INSERT INTO marcas (nome, descricao) VALUES (?, ?)";
        save(sql, objMarca.getNome(), objMarca.getDescricao());
    }

    public void alterar(Marca objMarca) {
        String sql = "UPDATE marcas SET nome=?, descricao=? WHERE id=?";
        save(sql, objMarca.getNome(), objMarca.getDescricao(), objMarca.getId());
    }

    public void excluir(Marca objMarca) {
        String sql = "DELETE FROM marcas WHERE id=?";
        save(sql, objMarca.getId());
    }
    
    public Marca buscarMarcaPorId(int id){
        String sql = "SELECT * FROM marcas WHERE id=?";
        return buscarPorId(sql, new MarcaRowMapper(), id);
    }

    public List<Marca> buscarTodosMarca() {
        String sql = "SELECT * FROM marcas";
        return buscarTodos(sql, new MarcaRowMapper());
    }

    private static class MarcaRowMapper implements RowMapper<Marca> {
        @Override
        public Marca mapRow(ResultSet rs) throws SQLException {
            Marca objMarca = new Marca();
            objMarca.setId(rs.getInt("id"));
            objMarca.setNome(rs.getString("nome"));
            objMarca.setDescricao(rs.getString("descricao"));
            return objMarca;
        }
    }
}
