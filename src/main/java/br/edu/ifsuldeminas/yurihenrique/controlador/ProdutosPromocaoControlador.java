/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.yurihenrique.controlador;

import br.edu.ifsuldeminas.yurihenrique.modelo.dao.ProdutoDAO;
import br.edu.ifsuldeminas.yurihenrique.modelo.dao.PromocaoDAO;
import br.edu.ifsuldeminas.yurihenrique.modelo.dao.ProdutosPromocaoDAO;
import br.edu.ifsuldeminas.yurihenrique.modelo.entidade.Produto;
import br.edu.ifsuldeminas.yurihenrique.modelo.entidade.Promocao;
import br.edu.ifsuldeminas.yurihenrique.modelo.entidade.ProdutosPromocao;
import br.edu.ifsuldeminas.yurihenrique.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 *
 * @author 12429885646
 */
@WebServlet(WebConstante.BASE_PATH+"/ProdutosPromocaoControlador")
public class ProdutosPromocaoControlador extends HttpServlet {

    private ProdutosPromocao objProdutosPromocao;
    private ProdutosPromocaoDAO objProdutosPromocaoDao;
    private Produto objProduto;
    private ProdutoDAO objProdutoDao;
    private Promocao objPromocao;
    private PromocaoDAO objPromocaoDao;

    String idProdutosPromocao = "", produtoProdutosPromocao = "", promocaoProdutosPromocao = "", dataProdutosPromocao = "";

    @Override
    public void init() throws ServletException {
        objProdutoDao = new ProdutoDAO();
        objPromocaoDao = new PromocaoDAO();
        objProdutosPromocaoDao = new ProdutosPromocaoDAO();

        objProdutosPromocao = new ProdutosPromocao();
        objProdutosPromocao.setProduto(new Produto());
        objProdutosPromocao.setPromocao(new Promocao());
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "abrir";
            }
            idProdutosPromocao = request.getParameter("idProdutosPromocao");
            produtoProdutosPromocao = request.getParameter("produtoProdutosPromocao");
            promocaoProdutosPromocao = request.getParameter("promocaoProdutosPromocao");
            dataProdutosPromocao = request.getParameter("dataProdutosPromocao");

            switch (opcao) {
                case "abrir": encaminharPagina(request, response);
                    break;
                case "cadastrar": cadastrar(request, response);
                    break;
                case "confirmarAlterar": confirmarAlterar(request, response);
                    break;
                case "executarAlterar": executarAlterar(request, response);
                    break;
                case "cancelar": cancelar(request, response);
                    break;
                case "confirmarExcluir": confirmarExcluir(request, response);
                    break;
                case "executarExcluir": executarExcluir(request, response);
                    break;
                default:
                    throw new IllegalArgumentException("Opção inválida: " + opcao);
            }
        } catch (NumberFormatException ex) {
            response.getWriter().println("Erro: " + ex.getMessage());
        } catch (IllegalArgumentException ex) {
            response.getWriter().println("Erro: " + ex.getMessage());
        }
    }

    protected void cadastrar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objProdutosPromocao.getProduto().setIdProduto(Integer.valueOf(produtoProdutosPromocao));
        objProdutosPromocao.getPromocao().setId(Integer.valueOf(promocaoProdutosPromocao));
        objProdutosPromocao.setData(dataProdutosPromocao);
        objProdutosPromocaoDao.salvar(objProdutosPromocao);
        request.setAttribute("mensagem", "Produto na promoção cadastrado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        if (request.getAttribute("opcao") == null) {
            request.setAttribute("opcao", "cadastrar");
        }

        List<Produto> listaProduto = objProdutoDao.buscarTodosProdutos();
        request.setAttribute("listaProduto", listaProduto);

        List<Promocao> listaPromocao = objPromocaoDao.buscarTodosPromocao();
        request.setAttribute("listaPromocao", listaPromocao);

        List<ProdutosPromocao> listaProdutosPromocao = objProdutosPromocaoDao.buscarTodosProdutosPromocao();
        request.setAttribute("listaProdutosPromocao", listaProdutosPromocao);

        RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastroProdutosPromocao.jsp");
        dispatcher.forward(request, response);
    }

    protected void confirmarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("idProdutosPromocao", idProdutosPromocao);
        request.setAttribute("produtoProdutosPromocao", produtoProdutosPromocao);
        request.setAttribute("promocaoProdutosPromocao", promocaoProdutosPromocao);
        request.setAttribute("dataProdutosPromocao", dataProdutosPromocao);
        request.setAttribute("mensagem", "Edite os dados e clique no botão Salvar");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objProdutosPromocao.setID(Integer.valueOf(idProdutosPromocao));
        objProdutosPromocao.getProduto().setIdProduto(Integer.valueOf(produtoProdutosPromocao));
        objProdutosPromocao.getPromocao().setId(Integer.valueOf(promocaoProdutosPromocao));
        objProdutosPromocao.setData(dataProdutosPromocao);
        objProdutosPromocaoDao.alterar(objProdutosPromocao);
        request.setAttribute("mensagem", "Produto na promoção alterado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "cadastrar");
        request.setAttribute("idProdutosPromocao", "0");
        request.setAttribute("produtoProdutosPromocao", "0");
        request.setAttribute("promocaoProdutosPromocao", "0");
        request.setAttribute("dataProdutosPromocao", "");
        encaminharPagina(request, response);
    }

    protected void confirmarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("idProdutosPromocao", idProdutosPromocao);
        request.setAttribute("produtoProdutosPromocao", produtoProdutosPromocao);
        request.setAttribute("promocaoProdutosPromocao", promocaoProdutosPromocao);
        request.setAttribute("dataProdutosPromocao", dataProdutosPromocao);
        request.setAttribute("mensagem", "Clique no botão Salvar para excluir");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objProdutosPromocao.setID(Integer.valueOf(idProdutosPromocao));
        objProdutosPromocaoDao.excluir(objProdutosPromocao);
        request.setAttribute("mensagem", "Produto na promoção excluído com sucesso!");
        encaminharPagina(request, response);
    }
}