/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.yurihenrique.modelo.dao;

import br.edu.ifsuldeminas.yurihenrique.modelo.entidade.Venda;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class VendaDAO extends GenericoDAO <Venda> {

    public void salvar(Venda objVenda) {
        String sql = "INSERT INTO vendas (clienteId, dataVenda, subtotal, desconto, imposto, total, status, observacoes, data) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        save(sql,
                objVenda.getClienteId(),
                objVenda.getDataVenda(),
                objVenda.getSubtotal(),
                objVenda.getDesconto(),
                objVenda.getImposto(),
                objVenda.getTotal(),
                objVenda.getStatus(),
                objVenda.getObservacoes(),
                objVenda.getData());
    }

    public void alterar(Venda objVenda) {
        String sql = "UPDATE vendas SET clienteId=?, dataVenda=?, subtotal=?,desconto=?, imposto=?, total=?, status=?, observacoes=?, data=? WHERE id=?";

        save(sql,
                objVenda.getClienteId(),
                objVenda.getDataVenda(),
                objVenda.getSubtotal(),
                objVenda.getDesconto(),
                objVenda.getImposto(),
                objVenda.getTotal(),
                objVenda.getStatus(),
                objVenda.getObservacoes(),
                objVenda.getData(),
                objVenda.getId());
    }

    public void excluir(Venda objVenda) {
        String sql = "DELETE FROM vendas WHERE id=?";
        save(sql, objVenda.getId());
    }

    public List buscarTodosVendas() {
        String sql = "SELECT * FROM vendas";
        return buscarTodos(sql, new VendaRowMapper());
    }

    public Venda buscarVendaPorId(int id) {
        String sql = "SELECT * FROM vendas WHERE id=?";
        return buscarPorId(sql, new VendaRowMapper(), id);
    }

    private static class VendaRowMapper implements RowMapper {

        @Override
        public Venda mapRow(ResultSet rs) throws SQLException {

            Venda objVenda = new Venda();

            objVenda.setId(rs.getInt("id"));
            objVenda.setClienteId(rs.getInt("clienteId"));
            objVenda.setDataVenda(rs.getString("dataVenda"));
            objVenda.setSubtotal(rs.getDouble("subtotal"));
            objVenda.setDesconto(rs.getDouble("desconto"));
            objVenda.setImposto(rs.getDouble("imposto"));
            objVenda.setTotal(rs.getDouble("total"));
            objVenda.setStatus(rs.getString("status"));
            objVenda.setObservacoes(rs.getString("observacoes"));
            objVenda.setData(rs.getString("data"));

            return objVenda;
        }
    }
}