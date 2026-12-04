package br.edu.ifsuldeminas.yurihenrique.modelo.dao;

import br.edu.ifsuldeminas.yurihenrique.modelo.entidade.Marca;
import br.edu.ifsuldeminas.yurihenrique.modelo.entidade.Promocao;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class PromocaoDAO extends GenericoDAO<Promocao> {

    public void salvar(Promocao objPromocao) {
        String sql = "INSERT INTO promocoes (nome, descricao, tipo, valor, dataInicio, dataFim) VALUES (?, ?, ?, ?, ?, ?)";
        save(sql, objPromocao.getNome(), objPromocao.getDescricao(), objPromocao.getTipo(), objPromocao.getValor(), dataOuNulo(objPromocao.getDataInicio()), dataOuNulo(objPromocao.getDataFim()));
    }

    public void alterar(Promocao objPromocao) {
        String sql = "UPDATE promocoes SET nome=?, descricao=?, tipo=?, valor=?, dataInicio=?, dataFim=? WHERE id=?";
        save(sql, objPromocao.getNome(), objPromocao.getDescricao(), objPromocao.getTipo(), objPromocao.getValor(), dataOuNulo(objPromocao.getDataInicio()), dataOuNulo(objPromocao.getDataFim()), objPromocao.getId());
    }

    public void excluir(Promocao objPromocao) {
        String sql = "DELETE FROM promocoes WHERE id=?";
        save(sql, objPromocao.getId());
    }
    
    public Promocao buscarPromocaoPorId(int id){
        String sql = "SELECT * FROM promocoes WHERE id=?";
        return buscarPorId(sql, new PromocaoDAO.PromocaoRowMapper(), id);
    }
    public List<Promocao> buscarTodosPromocao() {
        String sql = "SELECT * FROM promocoes";
        return buscarTodos(sql, new PromocaoRowMapper());
    }

    private static class PromocaoRowMapper implements RowMapper<Promocao> {
        @Override
        public Promocao mapRow(ResultSet rs) throws SQLException {
            Promocao objPromocao = new Promocao();
            objPromocao.setId(rs.getInt("id"));
            objPromocao.setNome(rs.getString("nome"));
            objPromocao.setDescricao(rs.getString("descricao"));
            objPromocao.setTipo(rs.getString("tipo"));
            objPromocao.setValor(rs.getDouble("valor"));
            objPromocao.setDataInicio(rs.getString("dataInicio"));
            objPromocao.setDataFim(rs.getString("dataFim"));
            return objPromocao;
        }
    }

    private Object dataOuNulo(String data) {
        if (data == null || data.trim().isEmpty()) {
            return null;
        }
        return data;
    }
}
