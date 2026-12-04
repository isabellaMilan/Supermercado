/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.yurihenrique.modelo.dao;


import br.edu.ifsuldeminas.yurihenrique.modelo.entidade.Produto;
import br.edu.ifsuldeminas.yurihenrique.modelo.entidade.ProdutosPromocao;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author 14095977680
 */
public class ProdutosPromocaoDAO extends GenericoDAO<ProdutosPromocao>{
    
    public void salvar(ProdutosPromocao objProdutospromocao) {
        String sql = "INSERT INTO produtospromocao (promocaoId, produtoId, data) VALUES (?, ?, ?)";
        save(sql, objProdutospromocao.getPromocao().getId(), objProdutospromocao.getProduto().getIdProduto(), objProdutospromocao.getData());
    }

    public void alterar(ProdutosPromocao objProdutospromocao) {
        String sql = "UPDATE produtospromocao SET promocaoId=?, produtoId=?, data=? WHERE id=?";
        save (sql, objProdutospromocao.getPromocao().getId(), objProdutospromocao.getProduto().getIdProduto(), objProdutospromocao.getData(), objProdutospromocao.getID());
    }

    public void excluir(ProdutosPromocao objProdutospromocao) {
        String sql = "DELETE FROM produtospromocao WHERE id=?";
        save(sql, objProdutospromocao.getID());
    }
    
    public List<ProdutosPromocao> buscarTodosProdutosPromocao(){
        String sql = "select * from produtospromocao";
        return buscarTodos(sql, new ProdutosPromocaoRowMapper());
    }
    
    public ProdutosPromocao buscarProdutosPromocaoPorId(int id) {
    String sql = "select * from produtospromocao where id=?";
    return buscarPorId(sql, new ProdutosPromocaoRowMapper(), id);


    }
    
    private static class ProdutosPromocaoRowMapper implements RowMapper<ProdutosPromocao>{
        
        PromocaoDAO promocaoDao = new PromocaoDAO();
        ProdutoDAO produtoDao = new ProdutoDAO();
        
        @Override
        public ProdutosPromocao mapRow(ResultSet rs) throws SQLException {
            ProdutosPromocao objProdutospromocao = new ProdutosPromocao();
            objProdutospromocao.setID(rs.getInt("id"));
            objProdutospromocao.setPromocao(promocaoDao.buscarPromocaoPorId(rs.getInt("promocaoId")));
            objProdutospromocao.setProduto(produtoDao.buscarProdutoPorId(rs.getInt("produtoId")));
            objProdutospromocao.setData(rs.getString("data"));
            return objProdutospromocao;
        }

    }
}

