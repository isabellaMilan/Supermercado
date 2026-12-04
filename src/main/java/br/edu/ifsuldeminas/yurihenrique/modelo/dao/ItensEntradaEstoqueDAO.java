/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.yurihenrique.modelo.dao;

import br.edu.ifsuldeminas.yurihenrique.modelo.entidade.ItensEntradaEstoque;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class ItensEntradaEstoqueDAO extends GenericoDAO <ItensEntradaEstoque> {

    public void salvar(ItensEntradaEstoque objItem) {
        String sql = "INSERT INTO itensentradaestoque "
                + "(entradaId, produtoId, quantidade, precoUnitario, subtotal, data) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        save(sql,
                objItem.getEntradaId(),
                objItem.getProdutoId(),
                objItem.getQuantidade(),
                objItem.getPrecoUnitario(),
                objItem.getSubtotal(),
                objItem.getData());
    }

    public void alterar(ItensEntradaEstoque objItem) {
        String sql = "UPDATE itensentradaestoque SET entradaId=?, produtoId=?, "
                + "quantidade=?, precoUnitario=?, subtotal=?, data=? "
                + "WHERE id=?";

        save(sql,
                objItem.getEntradaId(),
                objItem.getProdutoId(),
                objItem.getQuantidade(),
                objItem.getPrecoUnitario(),
                objItem.getSubtotal(),
                objItem.getData(),
                objItem.getId());
    }

    public void excluir(ItensEntradaEstoque objItem) {
        String sql = "DELETE FROM itensentradaestoque WHERE id=?";
        save(sql, objItem.getId());
    }

    public void excluirPorEntrada(int entradaId) {
        String sql = "DELETE FROM itensentradaestoque WHERE entradaId=?";
        save(sql, entradaId);
    }

    public List buscarTodosItensEntradaEstoque() {
        String sql = "SELECT * FROM itensentradaestoque";
        return buscarTodos(sql, new ItensEntradaEstoqueRowMapper());
    }

    public ItensEntradaEstoque buscarItensEntradaEstoquePorId(int id) {
        String sql = "SELECT * FROM itensentradaestoque WHERE id=?";
        return buscarPorId(sql, new ItensEntradaEstoqueRowMapper(), id);
    }

    private static class ItensEntradaEstoqueRowMapper implements RowMapper {

        @Override
        public ItensEntradaEstoque mapRow(ResultSet rs) throws SQLException {

            ItensEntradaEstoque objItem = new ItensEntradaEstoque();

            objItem.setId(rs.getInt("id"));
            objItem.setEntradaId(rs.getInt("entradaId"));
            objItem.setProdutoId(rs.getInt("produtoId"));
            objItem.setQuantidade(rs.getDouble("quantidade"));
            objItem.setPrecoUnitario(rs.getDouble("precoUnitario"));
            objItem.setSubtotal(rs.getDouble("subtotal"));
            objItem.setData(rs.getString("data"));

            return objItem;
        }
    }
}
