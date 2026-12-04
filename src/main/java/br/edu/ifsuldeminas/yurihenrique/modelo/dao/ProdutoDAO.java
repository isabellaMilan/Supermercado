/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.yurihenrique.modelo.dao;

import br.edu.ifsuldeminas.yurihenrique.modelo.entidade.Produto;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author 12429885646
 */
public class ProdutoDAO extends GenericoDAO<Produto>{
    
    public void salvar (Produto objProduto) {
        String sql = "INSERT INTO produto (nome, descricao, preco, precoCusto, categoriaId, marcaId, unidadeId, fornecedorId) VALUES (?,?,?,?,?,?,?,?)";
        save(sql,
                objProduto.getNome(),
                objProduto.getDescricao(),
                objProduto.getPreco(),
                objProduto.getPrecoCusto(),
                objProduto.getCategoria() == null ? null : objProduto.getCategoria().getId(),
                objProduto.getMarca() == null ? null : objProduto.getMarca().getId(),
                objProduto.getUnidadeMedida() == null ? null : objProduto.getUnidadeMedida().getId(),
                objProduto.getFornecedor() == null ? null : objProduto.getFornecedor().getId());
    }
    
    public void alterar (Produto objProduto) {
        String sql = "UPDATE produto SET nome=?, descricao=?, preco=?, precoCusto=?, categoriaId=?, marcaId=?, unidadeId=?, fornecedorId=? WHERE idProduto=?";
        save(sql,
                objProduto.getNome(),
                objProduto.getDescricao(),
                objProduto.getPreco(),
                objProduto.getPrecoCusto(),
                objProduto.getCategoria() == null ? null : objProduto.getCategoria().getId(),
                objProduto.getMarca() == null ? null : objProduto.getMarca().getId(),
                objProduto.getUnidadeMedida() == null ? null : objProduto.getUnidadeMedida().getId(),
                objProduto.getFornecedor() == null ? null : objProduto.getFornecedor().getId(),
                objProduto.getIdProduto());
    }
    
    public void excluir (Produto objProduto) {
        String sql = "delete from produto where idProduto=?";
        save (sql, objProduto.getIdProduto());
    }
    
    public Produto buscarProdutoPorId (int id) {
        String sql = "select * from produto where idProduto=?";
        return buscarPorId(sql, new ProdutoRowMapper(), id);
    }
    
    public List<Produto> buscarTodosProdutos(){
        String sql = "select * from produto";
        return buscarTodos(sql, new ProdutoRowMapper());
    }
    
    private static class ProdutoRowMapper implements RowMapper<Produto>{
        
        CategoriaDAO categoriaDao = new CategoriaDAO();
        MarcaDAO marcaDao = new MarcaDAO();
        UnidadeMedidaDAO unidadeMedidaDao = new UnidadeMedidaDAO();
        FornecedorDAO fornecedorDao = new FornecedorDAO();

        @Override
        public Produto mapRow(ResultSet rs) throws SQLException {
            Produto objProduto = new Produto();
            objProduto.setIdProduto(rs.getInt("idProduto"));
            objProduto.setNome(rs.getString("nome"));
            objProduto.setDescricao(rs.getString("descricao"));
            objProduto.setPreco(rs.getDouble("preco"));
            objProduto.setPrecoCusto(rs.getDouble("precoCusto"));

            int categoriaId = rs.getInt("categoriaId");
            objProduto.setCategoria(rs.wasNull() ? null : categoriaDao.buscarCategoriaPorId(categoriaId));

            int marcaId = rs.getInt("marcaId");
            objProduto.setMarca(rs.wasNull() ? null : marcaDao.buscarMarcaPorId(marcaId));

            int unidadeId = rs.getInt("unidadeId");
            objProduto.setUnidadeMedida(rs.wasNull() ? null : unidadeMedidaDao.buscarUnidadePorId(unidadeId));

            int fornecedorId = rs.getInt("fornecedorId");
            objProduto.setFornecedor(rs.wasNull() ? null : fornecedorDao.buscarFornecedorPorId(fornecedorId));
            return objProduto;
        }
        
    }
}
