package br.edu.ifsuldeminas.yurihenrique.controlador;

import br.edu.ifsuldeminas.yurihenrique.modelo.dao.CategoriaDAO;
import br.edu.ifsuldeminas.yurihenrique.modelo.entidade.Categoria;
import br.edu.ifsuldeminas.yurihenrique.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(WebConstante.BASE_PATH + "/CategoriaControlador")
public class CategoriaControlador extends HttpServlet {

    String id = "", nome = "";
    Categoria objCategoria;
    CategoriaDAO objCategoriaDAO;

    @Override
    public void init() throws ServletException {
        objCategoria = new Categoria();
        objCategoriaDAO = new CategoriaDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String opcao = valorParametro(request, "opcao");
            if (opcao == null || opcao.isEmpty()) { opcao = "abrir"; }
            id = valorParametro(request, "id");
            nome = valorParametro(request, "nome");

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
        objCategoria.setNome(nome);
        objCategoriaDAO.salvar(objCategoria);
        request.setAttribute("mensagem", "Categoria cadastrado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Categoria> lista = objCategoriaDAO.buscarTodosCategoria();
        request.setAttribute("listaCategoria", lista);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastroCategoria.jsp");
        dispatcher.forward(request, response);
    }

    protected void confirmarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("id", id);
        request.setAttribute("nome", nome);
        request.setAttribute("mensagem", "Altere os dados e clique em salvar.");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objCategoria.setId(Integer.parseInt(id));
        objCategoria.setNome(nome);
        objCategoriaDAO.alterar(objCategoria);
        request.setAttribute("mensagem", "Categoria alterado com sucesso!");
        encaminharPagina(request, response);
    }
    
    protected void cancelar(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("opcao", "cadastrar");
        req.setAttribute("id", "0");
        req.setAttribute("nome", "");
        req.setAttribute("mensagem", "Operação cancelada");
        encaminharPagina(req, resp);

    }


    protected void confirmarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("id", id);
        request.setAttribute("nome", nome);
        request.setAttribute("mensagem", "Confirme a exclusão.");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objCategoria.setId(Integer.parseInt(id));
        objCategoriaDAO.excluir(objCategoria);
        request.setAttribute("mensagem", "Categoria excluído com sucesso!");
        encaminharPagina(request, response);
    }

    private String valorParametro(HttpServletRequest request, String nomeParametro) {
        String valor = request.getParameter(nomeParametro);
        return valor == null ? "" : valor;
    }

}
