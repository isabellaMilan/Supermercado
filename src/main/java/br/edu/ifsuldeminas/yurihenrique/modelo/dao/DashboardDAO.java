package br.edu.ifsuldeminas.yurihenrique.modelo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/** Consultas de indicadores para o Dashboard. */
public class DashboardDAO {

    private Connection abrir() throws SQLException {
        return ConnectionFactory.getInstance().getConnection();
    }

    /** Retorna um único número (primeira coluna da primeira linha). */
    public double numero(String sql) {
        try (Connection c = abrir(); PreparedStatement ps = c.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            return rs.next() ? rs.getDouble(1) : 0;
        } catch (SQLException e) {
            System.err.println("DashboardDAO: " + e.getMessage());
            return 0;
        }
    }

    /** Retorna pares [rotulo, valor] (colunas 1 e 2). */
    public List<String[]> pares(String sql) {
        List<String[]> lista = new ArrayList<>();
        try (Connection c = abrir(); PreparedStatement ps = c.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            int cols = rs.getMetaData().getColumnCount();
            while (rs.next()) {
                String[] linha = new String[cols];
                for (int i = 0; i < cols; i++) {
                    String v = rs.getString(i + 1);
                    linha[i] = v == null ? "" : v;
                }
                lista.add(linha);
            }
        } catch (SQLException e) {
            System.err.println("DashboardDAO: " + e.getMessage());
        }
        return lista;
    }

    public double faturamentoTotal()  { return numero("SELECT COALESCE(SUM(total),0) FROM vendas"); }
    public double quantidadeVendas()  { return numero("SELECT COUNT(*) FROM vendas"); }
    public double ticketMedio()       { return numero("SELECT COALESCE(AVG(total),0) FROM vendas"); }
    public double totalClientes()     { return numero("SELECT COUNT(*) FROM clientes"); }
    public double totalProdutos()     { return numero("SELECT COUNT(*) FROM produto"); }
    public double produtosEstoqueBaixo() {
        return numero("SELECT COUNT(*) FROM estoque WHERE quantidadeTotal <= quantidadeMinima");
    }
    public double valorEstoque() {
        return numero("SELECT COALESCE(SUM(e.quantidadeTotal * p.precoCusto),0) FROM estoque e JOIN produto p ON p.idProduto = e.produtoId");
    }

    /** Faturamento por dia (últimos 15 dias com venda). */
    public List<String[]> vendasPorDia() {
        return pares("SELECT dataVenda, SUM(total) FROM vendas WHERE dataVenda IS NOT NULL "
                + "GROUP BY dataVenda ORDER BY dataVenda DESC LIMIT 15");
    }

    public List<String[]> faturamentoPorCategoria() {
        return pares("SELECT c.nome, SUM(iv.subtotal) FROM itensvenda iv "
                + "JOIN produto p ON p.idProduto = iv.produtoId "
                + "JOIN categoria c ON c.id = p.categoriaId "
                + "GROUP BY c.nome ORDER BY 2 DESC");
    }

    public List<String[]> topProdutos() {
        return pares("SELECT p.nome, SUM(iv.quantidade), SUM(iv.subtotal) FROM itensvenda iv "
                + "JOIN produto p ON p.idProduto = iv.produtoId "
                + "GROUP BY p.nome ORDER BY 2 DESC LIMIT 5");
    }

    public List<String[]> estoqueCritico() {
        return pares("SELECT p.nome, e.quantidadeTotal, e.quantidadeMinima FROM estoque e "
                + "JOIN produto p ON p.idProduto = e.produtoId "
                + "WHERE e.quantidadeTotal <= e.quantidadeMinima ORDER BY e.quantidadeTotal ASC LIMIT 8");
    }
}
