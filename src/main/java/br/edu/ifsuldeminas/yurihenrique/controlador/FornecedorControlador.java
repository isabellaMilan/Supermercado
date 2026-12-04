package br.edu.ifsuldeminas.yurihenrique.controlador;

import br.edu.ifsuldeminas.yurihenrique.modelo.dao.FornecedorDAO;
import br.edu.ifsuldeminas.yurihenrique.modelo.entidade.Fornecedor;
import br.edu.ifsuldeminas.yurihenrique.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(WebConstante.BASE_PATH + "/FornecedorControlador")
public class FornecedorControlador extends HttpServlet {

    String id = "", nome = "", cnpj = "", email = "", telefone = "", endereco = "", cidade = "", estado = "", cep = "";
    Fornecedor objFornecedor;
    FornecedorDAO objFornecedorDAO;

    @Override
    public void init() throws ServletException {
        objFornecedor = new Fornecedor();
        objFornecedorDAO = new FornecedorDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String opcao = valorParametro(request, "opcao");
            if (opcao == null || opcao.isEmpty()) { opcao = "abrir"; }
            id = valorParametro(request, "id");
            nome = valorParametro(request, "nome");
            cnpj = valorParametro(request, "cnpj");
            email = valorParametro(request, "email");
            telefone = valorParametro(request, "telefone");
            endereco = valorParametro(request, "endereco");
            cidade = valorParametro(request, "cidade");
            estado = valorParametro(request, "estado");
            cep = valorParametro(request, "cep");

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
            request.setAttribute("mensagem", "Erro: " + ex.getMessage());
            encaminharPagina(request, response);
        }
    }

    protected void cadastrar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objFornecedor.setNome(nome);
        objFornecedor.setCnpj(cnpj);
        objFornecedor.setEmail(email);
        objFornecedor.setTelefone(telefone);
        objFornecedor.setEndereco(endereco);
        objFornecedor.setCidade(cidade);
        objFornecedor.setEstado(estado);
        objFornecedor.setCep(cep);
        objFornecedorDAO.salvar(objFornecedor);
        request.setAttribute("mensagem", "Fornecedor cadastrado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Fornecedor> lista = objFornecedorDAO.buscarTodosFornecedor();
        request.setAttribute("listaFornecedor", lista);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastroFornecedor.jsp");
        dispatcher.forward(request, response);
    }

    protected void confirmarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("id", id);
        request.setAttribute("nome", nome);
        request.setAttribute("cnpj", cnpj);
        request.setAttribute("email", email);
        request.setAttribute("telefone", telefone);
        request.setAttribute("endereco", endereco);
        request.setAttribute("cidade", cidade);
        request.setAttribute("estado", estado);
        request.setAttribute("cep", cep);
        request.setAttribute("mensagem", "Altere os dados e clique em salvar.");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objFornecedor.setId(Integer.parseInt(id));
        objFornecedor.setNome(nome);
        objFornecedor.setCnpj(cnpj);
        objFornecedor.setEmail(email);
        objFornecedor.setTelefone(telefone);
        objFornecedor.setEndereco(endereco);
        objFornecedor.setCidade(cidade);
        objFornecedor.setEstado(estado);
        objFornecedor.setCep(cep);
        objFornecedorDAO.alterar(objFornecedor);
        request.setAttribute("mensagem", "Fornecedor alterado com sucesso!");
        encaminharPagina(request, response);
    }

    
    protected void cancelar(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("opcao", "cadastrar");
        req.setAttribute("id", "0");
        req.setAttribute("nome", "");
        req.setAttribute("cnpj", "");
        req.setAttribute("email", "");
        req.setAttribute("telefone", "");
        req.setAttribute("endereco", "");
        req.setAttribute("cidade", "");
        req.setAttribute("estado", "");
        req.setAttribute("cep", "");
        req.setAttribute("mensagem", "Operação cancelada");
        encaminharPagina(req, resp);

    }

    protected void confirmarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("id", id);
        request.setAttribute("nome", nome);
        request.setAttribute("cnpj", cnpj);
        request.setAttribute("email", email);
        request.setAttribute("telefone", telefone);
        request.setAttribute("endereco", endereco);
        request.setAttribute("cidade", cidade);
        request.setAttribute("estado", estado);
        request.setAttribute("cep", cep);
        request.setAttribute("mensagem", "Confirme a exclusão.");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objFornecedor.setId(Integer.parseInt(id));
        objFornecedorDAO.excluir(objFornecedor);
        request.setAttribute("mensagem", "Fornecedor excluído com sucesso!");
        encaminharPagina(request, response);
    }

    private String valorParametro(HttpServletRequest request, String nomeParametro) {
        String valor = request.getParameter(nomeParametro);
        return valor == null ? "" : valor;
    }

}
