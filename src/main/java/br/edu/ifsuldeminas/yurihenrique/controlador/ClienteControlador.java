package br.edu.ifsuldeminas.yurihenrique.controlador;

import br.edu.ifsuldeminas.yurihenrique.modelo.dao.ClienteDAO;
import br.edu.ifsuldeminas.yurihenrique.modelo.entidade.Cliente;
import br.edu.ifsuldeminas.yurihenrique.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(WebConstante.BASE_PATH + "/ClienteControlador")
public class ClienteControlador extends HttpServlet {

    String id = "", nome = "", cpf = "", email = "", telefone = "", endereco = "", cidade = "", estado = "", cep = "";
    Cliente objCliente;
    ClienteDAO objClienteDAO;

    @Override
    public void init() throws ServletException {
        objCliente = new Cliente();
        objClienteDAO = new ClienteDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String opcao = valorParametro(request, "opcao");
            if (opcao == null || opcao.isEmpty()) { opcao = "abrir"; }
            id = valorParametro(request, "id");
            nome = valorParametro(request, "nome");
            cpf = valorParametro(request, "cpf");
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
        objCliente.setNome(nome);
        objCliente.setCpf(cpf);
        objCliente.setEmail(email);
        objCliente.setTelefone(telefone);
        objCliente.setEndereco(endereco);
        objCliente.setCidade(cidade);
        objCliente.setEstado(estado);
        objCliente.setCep(cep);
        objClienteDAO.salvar(objCliente);
        request.setAttribute("mensagem", "Cliente cadastrado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Cliente> lista = objClienteDAO.buscarTodosCliente();
        request.setAttribute("listaCliente", lista);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastroCliente.jsp");
        dispatcher.forward(request, response);
    }

    protected void confirmarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("id", id);
        request.setAttribute("nome", nome);
        request.setAttribute("cpf", cpf);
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
        objCliente.setId(Integer.parseInt(id));
        objCliente.setNome(nome);
        objCliente.setCpf(cpf);
        objCliente.setEmail(email);
        objCliente.setTelefone(telefone);
        objCliente.setEndereco(endereco);
        objCliente.setCidade(cidade);
        objCliente.setEstado(estado);
        objCliente.setCep(cep);
        objClienteDAO.alterar(objCliente);
        request.setAttribute("mensagem", "Cliente alterado com sucesso!");
        encaminharPagina(request, response);
    }

    
    protected void cancelar(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("opcao", "cadastrar");
        req.setAttribute("id", "0");
        req.setAttribute("nome", "");
        req.setAttribute("cpf", "");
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
        request.setAttribute("cpf", cpf);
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
        objCliente.setId(Integer.parseInt(id));
        objClienteDAO.excluir(objCliente);
        request.setAttribute("mensagem", "Cliente excluído com sucesso!");
        encaminharPagina(request, response);
    }

    private String valorParametro(HttpServletRequest request, String nomeParametro) {
        String valor = request.getParameter(nomeParametro);
        return valor == null ? "" : valor;
    }

}
