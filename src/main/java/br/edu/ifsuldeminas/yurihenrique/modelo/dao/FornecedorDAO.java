package br.edu.ifsuldeminas.yurihenrique.modelo.dao;

import br.edu.ifsuldeminas.yurihenrique.modelo.entidade.Fornecedor;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class FornecedorDAO extends GenericoDAO<Fornecedor> {

    public void salvar(Fornecedor objFornecedor) {
        String sql = "INSERT INTO fornecedores (nome, cnpj, email, telefone, endereco, cidade, estado, cep) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        save(sql, objFornecedor.getNome(), objFornecedor.getCnpj(), objFornecedor.getEmail(), objFornecedor.getTelefone(), objFornecedor.getEndereco(), objFornecedor.getCidade(), objFornecedor.getEstado(), objFornecedor.getCep());
    }

    public void alterar(Fornecedor objFornecedor) {
        String sql = "UPDATE fornecedores SET nome=?, cnpj=?, email=?, telefone=?, endereco=?, cidade=?, estado=?, cep=? WHERE id=?";
        save(sql, objFornecedor.getNome(), objFornecedor.getCnpj(), objFornecedor.getEmail(), objFornecedor.getTelefone(), objFornecedor.getEndereco(), objFornecedor.getCidade(), objFornecedor.getEstado(), objFornecedor.getCep(), objFornecedor.getId());
    }

    public void excluir(Fornecedor objFornecedor) {
        String sql = "DELETE FROM fornecedores WHERE id=?";
        save(sql, objFornecedor.getId());
    }
    
    public Fornecedor buscarFornecedorPorId(int id){
        String sql = "SELECT * FROM fornecedores WHERE id=?";
        return buscarPorId(sql, new FornecedorRowMapper(), id);
    }

    public List<Fornecedor> buscarTodosFornecedor() {
        String sql = "SELECT * FROM fornecedores";
        return buscarTodos(sql, new FornecedorRowMapper());
    }

    private static class FornecedorRowMapper implements RowMapper<Fornecedor> {
        @Override
        public Fornecedor mapRow(ResultSet rs) throws SQLException {
            Fornecedor objFornecedor = new Fornecedor();
            objFornecedor.setId(rs.getInt("id"));
            objFornecedor.setNome(rs.getString("nome"));
            objFornecedor.setCnpj(rs.getString("cnpj"));
            objFornecedor.setEmail(rs.getString("email"));
            objFornecedor.setTelefone(rs.getString("telefone"));
            objFornecedor.setEndereco(rs.getString("endereco"));
            objFornecedor.setCidade(rs.getString("cidade"));
            objFornecedor.setEstado(rs.getString("estado"));
            objFornecedor.setCep(rs.getString("cep"));
            return objFornecedor;
        }
    }
}
