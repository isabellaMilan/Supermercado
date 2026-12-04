package br.edu.ifsuldeminas.yurihenrique.modelo.dao;

import br.edu.ifsuldeminas.yurihenrique.modelo.entidade.Cliente;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class ClienteDAO extends GenericoDAO<Cliente> {

    public void salvar(Cliente objCliente) {
        String sql = "INSERT INTO clientes (nome, cpf, email, telefone, endereco, cidade, estado, cep) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        save(sql, objCliente.getNome(), objCliente.getCpf(), objCliente.getEmail(), objCliente.getTelefone(), objCliente.getEndereco(), objCliente.getCidade(), objCliente.getEstado(), objCliente.getCep());
    }

    public void alterar(Cliente objCliente) {
        String sql = "UPDATE clientes SET nome=?, cpf=?, email=?, telefone=?, endereco=?, cidade=?, estado=?, cep=? WHERE id=?";
        save(sql, objCliente.getNome(), objCliente.getCpf(), objCliente.getEmail(), objCliente.getTelefone(), objCliente.getEndereco(), objCliente.getCidade(), objCliente.getEstado(), objCliente.getCep(), objCliente.getId());
    }

    public void excluir(Cliente objCliente) {
        String sql = "DELETE FROM clientes WHERE id=?";
        save(sql, objCliente.getId());
    }
    

    public List<Cliente> buscarTodosCliente() {
        String sql = "SELECT * FROM clientes";
        return buscarTodos(sql, new ClienteRowMapper());
    }

    private static class ClienteRowMapper implements RowMapper<Cliente> {
        @Override
        public Cliente mapRow(ResultSet rs) throws SQLException {
            Cliente objCliente = new Cliente();
            objCliente.setId(rs.getInt("id"));
            objCliente.setNome(rs.getString("nome"));
            objCliente.setCpf(rs.getString("cpf"));
            objCliente.setEmail(rs.getString("email"));
            objCliente.setTelefone(rs.getString("telefone"));
            objCliente.setEndereco(rs.getString("endereco"));
            objCliente.setCidade(rs.getString("cidade"));
            objCliente.setEstado(rs.getString("estado"));
            objCliente.setCep(rs.getString("cep"));
            return objCliente;
        }
    }
}
