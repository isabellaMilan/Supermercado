/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.yurihenrique.controlador;


import br.edu.ifsuldeminas.yurihenrique.modelo.dao.ItensVendaDAO;
import br.edu.ifsuldeminas.yurihenrique.modelo.dao.ProdutoDAO;
import br.edu.ifsuldeminas.yurihenrique.modelo.dao.VendaDAO;
import br.edu.ifsuldeminas.yurihenrique.modelo.entidade.ItensVenda;
import br.edu.ifsuldeminas.yurihenrique.modelo.entidade.Produto;
import br.edu.ifsuldeminas.yurihenrique.modelo.entidade.Venda;
import br.edu.ifsuldeminas.yurihenrique.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(WebConstante.BASE_PATH + "/ItensVendaControlador")
public class ItensVendaControlador extends HttpServlet {

    private ItensVenda objItem;
    private ItensVendaDAO objItemDao;
    private VendaDAO objVendaDao;
    private ProdutoDAO objProdutoDao;

    String idItensVenda = "", vendaId = "", produtoId = "",
            quantidade = "", precoUnitario = "", desconto = "",
            subtotal = "", data = "";

    @Override
    public void init() throws ServletException {
        objItemDao = new ItensVendaDAO();
        objVendaDao = new VendaDAO();
        objProdutoDao = new ProdutoDAO();
        objItem = new ItensVenda();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            String opcao = request.getParameter("opcao");

            if (opcao == null || opcao.isEmpty()) {
                opcao = "abrir";
            }

            idItensVenda = request.getParameter("idItensVenda");
            vendaId = request.getParameter("vendaId");
            produtoId = request.getParameter("produtoId");
            quantidade = request.getParameter("quantidade");
            precoUnitario = request.getParameter("precoUnitario");
            desconto = request.getParameter("desconto");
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

        objItem.setVendaId(Integer.valueOf(vendaId));
        objItem.setProdutoId(Integer.valueOf(produtoId));
        objItem.setQuantidade(Double.valueOf(quantidade));
        objItem.setPrecoUnitario(Double.valueOf(precoUnitario));
        objItem.setDesconto(Double.valueOf(desconto));
        objItem.setSubtotal(Double.valueOf(subtotal));
        objItem.setData(data);

        objItemDao.salvar(objItem);

        request.setAttribute("mensagem", "Item da venda cadastrado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        if (request.getAttribute("opcao") == null) {
            request.setAttribute("opcao", "cadastrar");
        }

        List<Venda> listaVenda = objVendaDao.buscarTodosVendas();
        request.setAttribute("listaVenda", listaVenda);

        List<Produto> listaProduto = objProdutoDao.buscarTodosProdutos();
        request.setAttribute("listaProduto", listaProduto);

        List<ItensVenda> listaItensVenda = objItemDao.buscarTodosItensVenda();
        request.setAttribute("listaItensVenda", listaItensVenda);

        RequestDispatcher dispatcher =
                request.getRequestDispatcher("/CadastroItensVenda.jsp");

        dispatcher.forward(request, response);
    }

    protected void confirmarAlterar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("idItensVenda", idItensVenda);
        request.setAttribute("vendaId", vendaId);
        request.setAttribute("produtoId", produtoId);
        request.setAttribute("quantidade", quantidade);
        request.setAttribute("precoUnitario", precoUnitario);
        request.setAttribute("desconto", desconto);
        request.setAttribute("subtotal", subtotal);
        request.setAttribute("data", data);
        request.setAttribute("mensagem", "Edite os dados e clique no botão Salvar");

        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        objItem.setId(Integer.valueOf(idItensVenda));
        objItem.setVendaId(Integer.valueOf(vendaId));
        objItem.setProdutoId(Integer.valueOf(produtoId));
        objItem.setQuantidade(Double.valueOf(quantidade));
        objItem.setPrecoUnitario(Double.valueOf(precoUnitario));
        objItem.setDesconto(Double.valueOf(desconto));
        objItem.setSubtotal(Double.valueOf(subtotal));
        objItem.setData(data);

        objItemDao.alterar(objItem);

        request.setAttribute("mensagem", "Item da venda alterado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("opcao", "cadastrar");
        request.setAttribute("idItensVenda", "0");
        request.setAttribute("vendaId", "0");
        request.setAttribute("produtoId", "0");
        request.setAttribute("quantidade", "0");
        request.setAttribute("precoUnitario", "0");
        request.setAttribute("desconto", "0");
        request.setAttribute("subtotal", "0");
        request.setAttribute("data", "");

        encaminharPagina(request, response);
    }

    protected void confirmarExcluir(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("idItensVenda", idItensVenda);
        request.setAttribute("vendaId", vendaId);
        request.setAttribute("produtoId", produtoId);
        request.setAttribute("quantidade", quantidade);
        request.setAttribute("precoUnitario", precoUnitario);
        request.setAttribute("desconto", desconto);
        request.setAttribute("subtotal", subtotal);
        request.setAttribute("data", data);
        request.setAttribute("mensagem", "Clique no botão Salvar para excluir");

        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        objItem.setId(Integer.valueOf(idItensVenda));

        objItemDao.excluir(objItem);

        request.setAttribute("mensagem", "Item da venda excluído com sucesso!");
        encaminharPagina(request, response);
    }
}