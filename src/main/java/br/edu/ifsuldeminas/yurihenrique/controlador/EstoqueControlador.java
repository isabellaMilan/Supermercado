/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.yurihenrique.controlador;



import br.edu.ifsuldeminas.yurihenrique.modelo.dao.EstoqueDAO;
import br.edu.ifsuldeminas.yurihenrique.modelo.dao.ProdutoDAO;
import br.edu.ifsuldeminas.yurihenrique.modelo.entidade.Estoque;
import br.edu.ifsuldeminas.yurihenrique.modelo.entidade.Produto;
import br.edu.ifsuldeminas.yurihenrique.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(WebConstante.BASE_PATH + "/EstoqueControlador")
public class EstoqueControlador extends HttpServlet {

    private Estoque objEstoque;
    private EstoqueDAO objEstoqueDao;
    private ProdutoDAO objProdutoDao;

    String idEstoque = "", produtoId = "",
            quantidadeTotal = "", quantidadeMinima = "",
            quantidadeMaxima = "", ultimaAtualizacao = "";

    @Override
    public void init() throws ServletException {
        objEstoqueDao = new EstoqueDAO();
        objProdutoDao = new ProdutoDAO();
        objEstoque = new Estoque();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            String opcao = request.getParameter("opcao");

            if (opcao == null || opcao.isEmpty()) {
                opcao = "abrir";
            }

            idEstoque = request.getParameter("idEstoque");
            produtoId = request.getParameter("produtoId");
            quantidadeTotal = request.getParameter("quantidadeTotal");
            quantidadeMinima = request.getParameter("quantidadeMinima");
            quantidadeMaxima = request.getParameter("quantidadeMaxima");
            ultimaAtualizacao = request.getParameter("ultimaAtualizacao");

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
                    throw new IllegalArgumentException("Opção inválida: " + opcao);
            }

        } catch (NumberFormatException ex) {
            response.getWriter().println("Erro: " + ex.getMessage());
        }
    }

    protected void cadastrar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        objEstoque.setProdutoId(Integer.valueOf(produtoId));
        objEstoque.setQuantidadeTotal(Double.valueOf(quantidadeTotal));
        objEstoque.setQuantidadeMinima(Double.valueOf(quantidadeMinima));
        objEstoque.setQuantidadeMaxima(Double.valueOf(quantidadeMaxima));
        objEstoque.setUltimaAtualizacao(ultimaAtualizacao);

        objEstoqueDao.salvar(objEstoque);

        request.setAttribute("mensagem", "Estoque cadastrado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        if (request.getAttribute("opcao") == null) {
            request.setAttribute("opcao", "cadastrar");
        }

        List<Produto> listaProduto = objProdutoDao.buscarTodosProdutos();
        request.setAttribute("listaProduto", listaProduto);

        List<Estoque> listaEstoque = objEstoqueDao.buscarTodosEstoque();
        request.setAttribute("listaEstoque", listaEstoque);

        RequestDispatcher dispatcher =
                request.getRequestDispatcher("/CadastroEstoque.jsp");

        dispatcher.forward(request, response);
    }

    protected void confirmarAlterar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("idEstoque", idEstoque);
        request.setAttribute("produtoId", produtoId);
        request.setAttribute("quantidadeTotal", quantidadeTotal);
        request.setAttribute("quantidadeMinima", quantidadeMinima);
        request.setAttribute("quantidadeMaxima", quantidadeMaxima);
        request.setAttribute("ultimaAtualizacao", ultimaAtualizacao);
        request.setAttribute("mensagem", "Edite os dados e clique no botão Salvar");

        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        objEstoque.setId(Integer.valueOf(idEstoque));
        objEstoque.setProdutoId(Integer.valueOf(produtoId));
        objEstoque.setQuantidadeTotal(Double.valueOf(quantidadeTotal));
        objEstoque.setQuantidadeMinima(Double.valueOf(quantidadeMinima));
        objEstoque.setQuantidadeMaxima(Double.valueOf(quantidadeMaxima));
        objEstoque.setUltimaAtualizacao(ultimaAtualizacao);

        objEstoqueDao.alterar(objEstoque);

        request.setAttribute("mensagem", "Estoque alterado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("opcao", "cadastrar");
        request.setAttribute("idEstoque", "0");
        request.setAttribute("produtoId", "0");
        request.setAttribute("quantidadeTotal", "0");
        request.setAttribute("quantidadeMinima", "0");
        request.setAttribute("quantidadeMaxima", "0");
        request.setAttribute("ultimaAtualizacao", "");

        encaminharPagina(request, response);
    }

    protected void confirmarExcluir(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("idEstoque", idEstoque);
        request.setAttribute("produtoId", produtoId);
        request.setAttribute("quantidadeTotal", quantidadeTotal);
        request.setAttribute("quantidadeMinima", quantidadeMinima);
        request.setAttribute("quantidadeMaxima", quantidadeMaxima);
        request.setAttribute("ultimaAtualizacao", ultimaAtualizacao);
        request.setAttribute("mensagem", "Clique no botão Salvar para excluir");

        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        objEstoque.setId(Integer.valueOf(idEstoque));

        objEstoqueDao.excluir(objEstoque);

        request.setAttribute("mensagem", "Estoque excluído com sucesso!");
        encaminharPagina(request, response);
    }
}