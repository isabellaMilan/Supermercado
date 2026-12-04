/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.yurihenrique.modelo.dao;

import br.edu.ifsuldeminas.yurihenrique.modelo.entidade.Estoque;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class EstoqueDAO extends GenericoDAO <Estoque> {

    public void salvar(Estoque objEstoque) {
        String sql = "INSERT INTO estoque "
                + "(produtoId, quantidadeTotal, quantidadeMinima, quantidadeMaxima, ultimaAtualizacao) "
                + "VALUES (?, ?, ?, ?, ?)";

        save(sql,
                objEstoque.getProdutoId(),
                objEstoque.getQuantidadeTotal(),
                objEstoque.getQuantidadeMinima(),
                objEstoque.getQuantidadeMaxima(),
                objEstoque.getUltimaAtualizacao());
    }

    public void alterar(Estoque objEstoque) {
        String sql = "UPDATE estoque SET produtoId=?, quantidadeTotal=?, "
                + "quantidadeMinima=?, quantidadeMaxima=?, ultimaAtualizacao=? "
                + "WHERE id=?";

        save(sql,
                objEstoque.getProdutoId(),
                objEstoque.getQuantidadeTotal(),
                objEstoque.getQuantidadeMinima(),
                objEstoque.getQuantidadeMaxima(),
                objEstoque.getUltimaAtualizacao(),
                objEstoque.getId());
    }

    public void excluir(Estoque objEstoque) {
        String sql = "DELETE FROM estoque WHERE id=?";
        save(sql, objEstoque.getId());
    }

    public List buscarTodosEstoque() {
        String sql = "SELECT * FROM estoque";
        return buscarTodos(sql, new EstoqueRowMapper());
    }

    public Estoque buscarEstoquePorId(int id) {
        String sql = "SELECT * FROM estoque WHERE id=?";
        return buscarPorId(sql, new EstoqueRowMapper(), id);
    }

    private static class EstoqueRowMapper implements RowMapper {

        @Override
        public Estoque mapRow(ResultSet rs) throws SQLException {

            Estoque objEstoque = new Estoque();

            objEstoque.setId(rs.getInt("id"));
            objEstoque.setProdutoId(rs.getInt("produtoId"));
            objEstoque.setQuantidadeTotal(rs.getDouble("quantidadeTotal"));
            objEstoque.setQuantidadeMinima(rs.getDouble("quantidadeMinima"));
            objEstoque.setQuantidadeMaxima(rs.getDouble("quantidadeMaxima"));
            objEstoque.setUltimaAtualizacao(rs.getString("ultimaAtualizacao"));

            return objEstoque;
        }
    }
}