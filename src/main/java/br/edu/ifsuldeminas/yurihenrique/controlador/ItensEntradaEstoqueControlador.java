/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.yurihenrique.controlador;

import br.edu.ifsuldeminas.yurihenrique.modelo.dao.EstoqueDAO;
import br.edu.ifsuldeminas.yurihenrique.modelo.dao.ItensEntradaEstoqueDAO;
import br.edu.ifsuldeminas.yurihenrique.modelo.dao.ProdutoDAO;
import br.edu.ifsuldeminas.yurihenrique.modelo.entidade.Estoque;
import br.edu.ifsuldeminas.yurihenrique.modelo.entidade.ItensEntradaEstoque;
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

@WebServlet(WebConstante.BASE_PATH + "/ItensEntradaEstoqueControlador")
public class ItensEntradaEstoqueControlador extends HttpServlet {

    private ItensEntradaEstoque objItem;
    private ItensEntradaEstoqueDAO objItemDao;
    private EstoqueDAO objEntradaDao;
    private ProdutoDAO objProdutoDao;

    String idItensEntradaEstoque = "", entradaId = "",
            produtoId = "", quantidade = "",
            precoUnitario = "", subtotal = "", data = "";

    @Override
    public void init() throws ServletException {
        objItemDao = new ItensEntradaEstoqueDAO();
        objEntradaDao = new EstoqueDAO();
        objProdutoDao = new ProdutoDAO();
        objItem = new ItensEntradaEstoque();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            String opcao = request.getParameter("opcao");

            if (opcao == null || opcao.isEmpty()) {
                opcao = "abrir";
            }

            idItensEntradaEstoque = request.getParameter("idItensEntradaEstoque");
            entradaId = request.getParameter("entradaId");
            produtoId = request.getParameter("produtoId");
            quantidade = request.getParameter("quantidade");
            precoUnitario = request.getParameter("precoUnitario");
            subtotal = request.getParameter("subtotal");
            data = request.getParameter("data");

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

        objItem.setEntradaId(Integer.valueOf(entradaId));
        objItem.setProdutoId(Integer.valueOf(produtoId));
        objItem.setQuantidade(Double.valueOf(quantidade));
        objItem.setPrecoUnitario(Double.valueOf(precoUnitario));
        objItem.setSubtotal(Double.valueOf(subtotal));
        objItem.setData(data);

        objItemDao.salvar(objItem);

        request.setAttribute("mensagem",
                "Item da entrada de estoque cadastrado com sucesso!");

        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        if (request.getAttribute("opcao") == null) {
            request.setAttribute("opcao", "cadastrar");
        }

        List<Estoque> listaEntrada =
                objEntradaDao.buscarTodosEstoque();

        request.setAttribute("listaEntrada", listaEntrada);

        List<Produto> listaProduto =
                objProdutoDao.buscarTodosProdutos();

        request.setAttribute("listaProduto", listaProduto);

        List<ItensEntradaEstoque> listaItensEntradaEstoque =
                objItemDao.buscarTodosItensEntradaEstoque();

        request.setAttribute("listaItensEntradaEstoque",
                listaItensEntradaEstoque);

        RequestDispatcher dispatcher =
                request.getRequestDispatcher("/CadastroItensEntradaEstoque.jsp");

        dispatcher.forward(request, response);
    }

    protected void confirmarAlterar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("idItensEntradaEstoque", idItensEntradaEstoque);
        request.setAttribute("entradaId", entradaId);
        request.setAttribute("produtoId", produtoId);
        request.setAttribute("quantidade", quantidade);
        request.setAttribute("precoUnitario", precoUnitario);
        request.setAttribute("subtotal", subtotal);
        request.setAttribute("data", data);
        request.setAttribute("mensagem",
                "Edite os dados e clique no botão Salvar");

        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        objItem.setId(Integer.valueOf(idItensEntradaEstoque));
        objItem.setEntradaId(Integer.valueOf(entradaId));
        objItem.setProdutoId(Integer.valueOf(produtoId));
        objItem.setQuantidade(Double.valueOf(quantidade));
        objItem.setPrecoUnitario(Double.valueOf(precoUnitario));
        objItem.setSubtotal(Double.valueOf(subtotal));
        objItem.setData(data);

        objItemDao.alterar(objItem);

        request.setAttribute("mensagem",
                "Item da entrada de estoque alterado com sucesso!");

        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("opcao", "cadastrar");
        request.setAttribute("idItensEntradaEstoque", "0");
        request.setAttribute("entradaId", "0");
        request.setAttribute("produtoId", "0");
        request.setAttribute("quantidade", "0");
        request.setAttribute("precoUnitario", "0");
        request.setAttribute("subtotal", "0");
        request.setAttribute("data", "");

        encaminharPagina(request, response);
    }

    protected void confirmarExcluir(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("idItensEntradaEstoque",
                idItensEntradaEstoque);
        request.setAttribute("entradaId", entradaId);
        request.setAttribute("produtoId", produtoId);
        request.setAttribute("quantidade", quantidade);
        request.setAttribute("precoUnitario", precoUnitario);
        request.setAttribute("subtotal", subtotal);
        request.setAttribute("data", data);
        request.setAttribute("mensagem",
                "Clique no botão Salvar para excluir");

        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        objItem.setId(Integer.valueOf(idItensEntradaEstoque));

        objItemDao.excluir(objItem);

        request.setAttribute("mensagem",
                "Item da entrada de estoque excluído com sucesso!");

        encaminharPagina(request, response);
    }
}