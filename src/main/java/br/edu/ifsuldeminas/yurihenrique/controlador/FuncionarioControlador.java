package br.edu.ifsuldeminas.yurihenrique.controlador;

import br.edu.ifsuldeminas.yurihenrique.modelo.dao.FuncionarioDAO;
import br.edu.ifsuldeminas.yurihenrique.modelo.entidade.Funcionario;
import br.edu.ifsuldeminas.yurihenrique.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;

@WebServlet(WebConstante.BASE_PATH + "/FuncionarioControlador")
public class FuncionarioControlador extends HttpServlet {

    private FuncionarioDAO objFuncionarioDAO;

    @Override
    public void init() throws ServletException {
        objFuncionarioDAO = new FuncionarioDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String opcao = valorParametro(request, "opcao");
            if (opcao.isEmpty()) {
                opcao = "abrir";
            }

            switch (opcao) {
                case "abrir":
                    encaminharPagina(request, response);
                    break;
                case "cadastrar":
                    cadastrar(request, response);
                    break;
                case "confirmarAlterar":
                    confirmarAlterar(request, response);
                    break;
                case "executarAlterar":
                    executarAlterar(request, response);
                    break;
                case "cancelar":
                    cancelar(request, response);
                    break;
                case "confirmarExcluir":
                    confirmarExcluir(request, response);
                    break;
                case "executarExcluir":
                    executarExcluir(request, response);
                    break;
                default:
                    throw new IllegalArgumentException("Opção Inválida: " + opcao);
            }
        } catch (Exception ex) {
            request.setAttribute("mensagem", "Erro no Funcionário: " + ex.getMessage());
            encaminharPagina(request, response);
        }
    }

    protected void cadastrar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Funcionario funcionario = montarFuncionario(request);
        objFuncionarioDAO.salvar(funcionario);
        request.setAttribute("mensagem", "Funcionário cadastrado com sucesso!");
        limparFormulario(request);
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        if (request.getAttribute("opcao") == null) {
            request.setAttribute("opcao", "cadastrar");
        }
        List<Funcionario> lista = objFuncionarioDAO.buscarTodosFuncionario();
        request.setAttribute("listaFuncionario", lista);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastroFuncionario.jsp");
        dispatcher.forward(request, response);
    }

    protected void confirmarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        preencherFormulario(request, "executarAlterar");
        request.setAttribute("mensagem", "Altere os dados e clique em salvar.");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Funcionario funcionario = montarFuncionario(request);
        funcionario.setId(Integer.parseInt(valorParametro(request, "id")));
        objFuncionarioDAO.alterar(funcionario);
        request.setAttribute("mensagem", "Funcionário alterado com sucesso!");
        limparFormulario(request);
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        limparFormulario(request);
        request.setAttribute("mensagem", "Operação cancelada");
        encaminharPagina(request, response);
    }

    protected void confirmarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        preencherFormulario(request, "executarExcluir");
        request.setAttribute("mensagem", "Confirme a exclusão clicando em salvar.");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Funcionario funcionario = new Funcionario();
        funcionario.setId(Integer.parseInt(valorParametro(request, "id")));
        objFuncionarioDAO.excluir(funcionario);
        request.setAttribute("mensagem", "Funcionário excluído com sucesso!");
        limparFormulario(request);
        encaminharPagina(request, response);
    }

    private Funcionario montarFuncionario(HttpServletRequest request) {
        Funcionario funcionario = new Funcionario();
        funcionario.setNome(valorParametro(request, "nome"));
        funcionario.setCpf(valorParametro(request, "cpf"));
        funcionario.setEmail(valorParametro(request, "email"));
        funcionario.setTelefone(valorParametro(request, "telefone"));
        funcionario.setCargo(valorParametro(request, "cargo"));
        funcionario.setSalario(converterSalario(valorParametro(request, "salario")));
        funcionario.setDataAdmissao(converterData(valorParametro(request, "dataAdmissao")));
        return funcionario;
    }

    private void preencherFormulario(HttpServletRequest request, String opcao) {
        request.setAttribute("opcao", opcao);
        request.setAttribute("id", valorParametro(request, "id"));
        request.setAttribute("nome", valorParametro(request, "nome"));
        request.setAttribute("cpf", valorParametro(request, "cpf"));
        request.setAttribute("email", valorParametro(request, "email"));
        request.setAttribute("telefone", valorParametro(request, "telefone"));
        request.setAttribute("cargo", valorParametro(request, "cargo"));
        request.setAttribute("salario", valorParametro(request, "salario"));
        request.setAttribute("dataAdmissao", valorParametro(request, "dataAdmissao"));
    }

    private void limparFormulario(HttpServletRequest request) {
        request.setAttribute("opcao", "cadastrar");
        request.setAttribute("id", "0");
        request.setAttribute("nome", "");
        request.setAttribute("cpf", "");
        request.setAttribute("email", "");
        request.setAttribute("telefone", "");
        request.setAttribute("cargo", "");
        request.setAttribute("salario", "");
        request.setAttribute("dataAdmissao", "");
    }

    private double converterSalario(String valor) {
        if (valor == null || valor.trim().isEmpty()) {
            return 0.0;
        }
        return Double.parseDouble(valor.replace(",", "."));
    }

    private String converterData(String valor) {
        if (valor == null || valor.trim().isEmpty()) {
            return null;
        }
        valor = valor.trim();
        if (valor.matches("\\d{4}-\\d{2}-\\d{2}")) {
            return valor;
        }
        if (valor.matches("\\d{2}/\\d{2}/\\d{4}")) {
            try {
                SimpleDateFormat entrada = new SimpleDateFormat("dd/MM/yyyy");
                SimpleDateFormat saida = new SimpleDateFormat("yyyy-MM-dd");
                entrada.setLenient(false);
                return saida.format(entrada.parse(valor));
            } catch (ParseException ex) {
                throw new IllegalArgumentException("Data de admissão inválida. Use yyyy-MM-dd ou dd/MM/yyyy.");
            }
        }
        throw new IllegalArgumentException("Data de admissão inválida. Use yyyy-MM-dd ou dd/MM/yyyy.");
    }

    private String valorParametro(HttpServletRequest request, String nomeParametro) {
        String valor = request.getParameter(nomeParametro);
        return valor == null ? "" : valor;
    }
}
