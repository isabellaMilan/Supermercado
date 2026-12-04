package br.edu.ifsuldeminas.yurihenrique.modelo.dao;

import br.edu.ifsuldeminas.yurihenrique.modelo.entidade.UnidadeMedida;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class UnidadeMedidaDAO extends GenericoDAO<UnidadeMedida> {

    public void salvar(UnidadeMedida objUnidadeMedida) {
        String sql = "INSERT INTO unidadesmedida (nome, sigla, descricao) VALUES (?, ?, ?)";
        save(sql, objUnidadeMedida.getNome(), objUnidadeMedida.getSigla(), objUnidadeMedida.getDescricao());
    }

    public void alterar(UnidadeMedida objUnidadeMedida) {
        String sql = "UPDATE unidadesmedida SET nome=?, sigla=?, descricao=? WHERE id=?";
        save(sql, objUnidadeMedida.getNome(), objUnidadeMedida.getSigla(), objUnidadeMedida.getDescricao(), objUnidadeMedida.getId());
    }

    public void excluir(UnidadeMedida objUnidadeMedida) {
        String sql = "DELETE FROM unidadesmedida WHERE id=?";
        save(sql, objUnidadeMedida.getId());
    }
    
    public UnidadeMedida buscarUnidadePorId(int id){
        String sql = "SELECT * FROM unidadesmedida WHERE id=?";
        return buscarPorId(sql, new UnidadeMedidaRowMapper(), id);
    }

    public List<UnidadeMedida> buscarTodosUnidadeMedida() {
        String sql = "SELECT * FROM unidadesmedida";
        return buscarTodos(sql, new UnidadeMedidaRowMapper());
    }

    private static class UnidadeMedidaRowMapper implements RowMapper<UnidadeMedida> {
        @Override
        public UnidadeMedida mapRow(ResultSet rs) throws SQLException {
            UnidadeMedida objUnidadeMedida = new UnidadeMedida();
            objUnidadeMedida.setId(rs.getInt("id"));
            objUnidadeMedida.setNome(rs.getString("nome"));
            objUnidadeMedida.setSigla(rs.getString("sigla"));
            objUnidadeMedida.setDescricao(rs.getString("descricao"));
            return objUnidadeMedida;
        }
    }
}
