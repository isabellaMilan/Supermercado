package br.edu.ifsuldeminas.yurihenrique.modelo.dao;

import br.edu.ifsuldeminas.yurihenrique.modelo.entidade.Funcionario;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.util.List;

public class FuncionarioDAO extends GenericoDAO<Funcionario> {

    public void salvar(Funcionario objFuncionario) {
        String sql = "INSERT INTO funcionarios (nome, cpf, email, telefone, cargo, salario, dataAdmissao) VALUES (?, ?, ?, ?, ?, ?, ?)";
        save(sql, objFuncionario.getNome(), objFuncionario.getCpf(), objFuncionario.getEmail(), objFuncionario.getTelefone(), objFuncionario.getCargo(), objFuncionario.getSalario(), dataOuNulo(objFuncionario.getDataAdmissao()));
    }

    public void alterar(Funcionario objFuncionario) {
        String sql = "UPDATE funcionarios SET nome=?, cpf=?, email=?, telefone=?, cargo=?, salario=?, dataAdmissao=? WHERE id=?";
        save(sql, objFuncionario.getNome(), objFuncionario.getCpf(), objFuncionario.getEmail(), objFuncionario.getTelefone(), objFuncionario.getCargo(), objFuncionario.getSalario(), dataOuNulo(objFuncionario.getDataAdmissao()), objFuncionario.getId());
    }

    public void excluir(Funcionario objFuncionario) {
        String sql = "DELETE FROM funcionarios WHERE id=?";
        save(sql, objFuncionario.getId());
    }

    public List<Funcionario> buscarTodosFuncionario() {
        String sql = "SELECT * FROM funcionarios ORDER BY id";
        return buscarTodos(sql, new FuncionarioRowMapper());
    }

    private static class FuncionarioRowMapper implements RowMapper<Funcionario> {
        @Override
        public Funcionario mapRow(ResultSet rs) throws SQLException {
            Funcionario objFuncionario = new Funcionario();
            objFuncionario.setId(rs.getInt("id"));
            objFuncionario.setNome(rs.getString("nome"));
            objFuncionario.setCpf(rs.getString("cpf"));
            objFuncionario.setEmail(rs.getString("email"));
            objFuncionario.setTelefone(rs.getString("telefone"));
            objFuncionario.setCargo(rs.getString("cargo"));
            objFuncionario.setSalario(rs.getDouble("salario"));
            objFuncionario.setDataAdmissao(rs.getString("dataAdmissao"));
            return objFuncionario;
        }
    }

    private Object dataOuNulo(String data) {
        if (data == null || data.trim().isEmpty()) {
            return null;
        }
        return Date.valueOf(data);
    }
}
