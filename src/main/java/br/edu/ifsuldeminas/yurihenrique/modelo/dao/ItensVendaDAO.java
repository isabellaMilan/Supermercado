/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.yurihenrique.modelo.dao;

import br.edu.ifsuldeminas.yurihenrique.modelo.entidade.ItensVenda;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class ItensVendaDAO extends GenericoDAO <ItensVenda> {

    public void salvar(ItensVenda objItem) {
        String sql = "INSERT INTO itensvenda "
                + "(vendaId, produtoId, quantidade, precoUnitario, desconto, subtotal, data) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        save(sql,
                objItem.getVendaId(),
                objItem.getProdutoId(),
                objItem.getQuantidade(),
                objItem.getPrecoUnitario(),
                objItem.getDesconto(),
                objItem.getSubtotal(),
                objItem.getData());
    }

    public void alterar(ItensVenda objItem) {
        String sql = "UPDATE itensvenda SET vendaId=?, produtoId=?, "
                + "quantidade=?, precoUnitario=?, desconto=?, subtotal=?, data=? "
                + "WHERE id=?";

        save(sql,
                objItem.getVendaId(),
                objItem.getProdutoId(),
                objItem.getQuantidade(),
                objItem.getPrecoUnitario(),
                objItem.getDesconto(),
                objItem.getSubtotal(),
                objItem.getData(),
                objItem.getId());
    }

    public void excluir(ItensVenda objItem) {
        String sql = "DELETE FROM itensvenda WHERE id=?";
        save(sql, objItem.getId());
    }

    public void excluirPorVenda(int vendaId) {
        String sql = "DELETE FROM itensvenda WHERE vendaId=?";
        save(sql, vendaId);
    }

    public List buscarTodosItensVenda() {
        String sql = "SELECT * FROM itensvenda";
        return buscarTodos(sql, new ItensVendaRowMapper());
    }

    public ItensVenda buscarItensVendaPorId(int id) {
        String sql = "SELECT * FROM itensvenda WHERE id=?";
        return buscarPorId(sql, new ItensVendaRowMapper(), id);
    }

    private static class ItensVendaRowMapper implements RowMapper {

        @Override
        public ItensVenda mapRow(ResultSet rs) throws SQLException {

            ItensVenda objItem = new ItensVenda();

            objItem.setId(rs.getInt("id"));
            objItem.setVendaId(rs.getInt("vendaId"));
            objItem.setProdutoId(rs.getInt("produtoId"));
            objItem.setQuantidade(rs.getDouble("quantidade"));
            objItem.setPrecoUnitario(rs.getDouble("precoUnitario"));
            objItem.setDesconto(rs.getDouble("desconto"));
            objItem.setSubtotal(rs.getDouble("subtotal"));
            objItem.setData(rs.getString("data"));

            return objItem;
        }
    }
}