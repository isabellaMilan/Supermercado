package br.edu.ifsuldeminas.yurihenrique.controlador;

import br.edu.ifsuldeminas.yurihenrique.modelo.dao.MarcaDAO;
import br.edu.ifsuldeminas.yurihenrique.modelo.entidade.Marca;
import br.edu.ifsuldeminas.yurihenrique.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(WebConstante.BASE_PATH + "/MarcaControlador")
public class MarcaControlador extends HttpServlet {

    String id = "", nome = "", descricao = "";
    Marca objMarca;
    MarcaDAO objMarcaDAO;

    @Override
    public void init() throws ServletException {
        objMarca = new Marca();
        objMarcaDAO = new MarcaDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String opcao = valorParametro(request, "opcao");
            if (opcao == null || opcao.isEmpty()) { opcao = "abrir"; }
            id = valorParametro(request, "id");
            nome = valorParametro(request, "nome");
            descricao = valorParametro(request, "descricao");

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
        objMarca.setNome(nome);
        objMarca.setDescricao(descricao);
        objMarcaDAO.salvar(objMarca);
        request.setAttribute("mensagem", "Marca cadastrado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Marca> lista = objMarcaDAO.buscarTodosMarca();
        request.setAttribute("listaMarca", lista);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastroMarca.jsp");
        dispatcher.forward(request, response);
    }

    protected void confirmarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("id", id);
        request.setAttribute("nome", nome);
        request.setAttribute("descricao", descricao);
        request.setAttribute("mensagem", "Altere os dados e clique em salvar.");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objMarca.setId(Integer.parseInt(id));
        objMarca.setNome(nome);
        objMarca.setDescricao(descricao);
        objMarcaDAO.alterar(objMarca);
        request.setAttribute("mensagem", "Marca alterado com sucesso!");
        encaminharPagina(request, response);
    }

    
    protected void cancelar(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("opcao", "cadastrar");
        req.setAttribute("id", "0");
        req.setAttribute("nome", "");
        req.setAttribute("descricao", "");
        req.setAttribute("mensagem", "Operação cancelada");
        encaminharPagina(req, resp);

    }

    protected void confirmarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("id", id);
        request.setAttribute("nome", nome);
        request.setAttribute("descricao", descricao);
        request.setAttribute("mensagem", "Confirme a exclusão.");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objMarca.setId(Integer.parseInt(id));
        objMarcaDAO.excluir(objMarca);
        request.setAttribute("mensagem", "Marca excluído com sucesso!");
        encaminharPagina(request, response);
    }

    private String valorParametro(HttpServletRequest request, String nomeParametro) {
        String valor = request.getParameter(nomeParametro);
        return valor == null ? "" : valor;
    }

}
