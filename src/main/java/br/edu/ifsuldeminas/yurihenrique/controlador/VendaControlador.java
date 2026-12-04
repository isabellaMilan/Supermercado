/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.yurihenrique.controlador;

import br.edu.ifsuldeminas.yurihenrique.modelo.dao.ClienteDAO;
import br.edu.ifsuldeminas.yurihenrique.modelo.dao.VendaDAO;
import br.edu.ifsuldeminas.yurihenrique.modelo.entidade.Cliente;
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

@WebServlet(WebConstante.BASE_PATH + "/VendaControlador")
public class VendaControlador extends HttpServlet {

    private Venda objVenda;
    private VendaDAO objVendaDao;
    private ClienteDAO objClienteDao;

    String idVenda = "", clienteId = "", dataVenda = "",
            subtotal = "", desconto = "", imposto = "",
            total = "", status = "", observacoes = "", data = "";

    @Override
    public void init() throws ServletException {
        objVendaDao = new VendaDAO();
        objClienteDao = new ClienteDAO();
        objVenda = new Venda();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            String opcao = request.getParameter("opcao");

            if (opcao == null || opcao.isEmpty()) {
                opcao = "abrir";
            }

            idVenda = request.getParameter("idVenda");
            clienteId = request.getParameter("clienteId");
            dataVenda = request.getParameter("dataVenda");
            subtotal = request.getParameter("subtotal");
            desconto = request.getParameter("desconto");
            imposto = request.getParameter("imposto");
            total = request.getParameter("total");
            status = request.getParameter("status");
            observacoes = request.getParameter("observacoes");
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
        } catch (IllegalArgumentException ex) {
            response.getWriter().println("Erro: " + ex.getMessage());
        }
    }

    protected void cadastrar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        objVenda.setClienteId(Integer.valueOf(clienteId));
        objVenda.setDataVenda(dataVenda);
        objVenda.setSubtotal(Double.valueOf(subtotal));
        objVenda.setDesconto(Double.valueOf(desconto));
        objVenda.setImposto(Double.valueOf(imposto));
        objVenda.setTotal(Double.valueOf(total));
        objVenda.setStatus(status);
        objVenda.setObservacoes(observacoes);
        objVenda.setData(data);

        objVendaDao.salvar(objVenda);

        request.setAttribute("mensagem", "Venda cadastrada com sucesso!");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        if (request.getAttribute("opcao") == null) {
            request.setAttribute("opcao", "cadastrar");
        }

        List<Cliente> listaCliente = objClienteDao.buscarTodosCliente();
        request.setAttribute("listaCliente", listaCliente);

        List<Venda> listaVenda = objVendaDao.buscarTodosVendas();
        request.setAttribute("listaVenda", listaVenda);

        RequestDispatcher dispatcher =
                request.getRequestDispatcher("/CadastroVenda.jsp");

        dispatcher.forward(request, response);
    }

    protected void confirmarAlterar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("idVenda", idVenda);
        request.setAttribute("clienteId", clienteId);
        request.setAttribute("dataVenda", dataVenda);
        request.setAttribute("subtotal", subtotal);
        request.setAttribute("desconto", desconto);
        request.setAttribute("imposto", imposto);
        request.setAttribute("total", total);
        request.setAttribute("status", status);
        request.setAttribute("observacoes", observacoes);
        request.setAttribute("data", data);
        request.setAttribute("mensagem", "Edite os dados e clique no botão Salvar");

        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        objVenda.setId(Integer.valueOf(idVenda));
        objVenda.setClienteId(Integer.valueOf(clienteId));
        objVenda.setDataVenda(dataVenda);
        objVenda.setSubtotal(Double.valueOf(subtotal));
        objVenda.setDesconto(Double.valueOf(desconto));
        objVenda.setImposto(Double.valueOf(imposto));
        objVenda.setTotal(Double.valueOf(total));
        objVenda.setStatus(status);
        objVenda.setObservacoes(observacoes);
        objVenda.setData(data);

        objVendaDao.alterar(objVenda);

        request.setAttribute("mensagem", "Venda alterada com sucesso!");
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("opcao", "cadastrar");
        request.setAttribute("idVenda", "0");
        request.setAttribute("clienteId", "0");
        request.setAttribute("dataVenda", "");
        request.setAttribute("subtotal", "0");
        request.setAttribute("desconto", "0");
        request.setAttribute("imposto", "0");
        request.setAttribute("total", "0");
        request.setAttribute("status", "");
        request.setAttribute("observacoes", "");
        request.setAttribute("data", "");

        encaminharPagina(request, response);
    }

    protected void confirmarExcluir(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("idVenda", idVenda);
        request.setAttribute("clienteId", clienteId);
        request.setAttribute("dataVenda", dataVenda);
        request.setAttribute("subtotal", subtotal);
        request.setAttribute("desconto", desconto);
        request.setAttribute("imposto", imposto);
        request.setAttribute("total", total);
        request.setAttribute("status", status);
        request.setAttribute("observacoes", observacoes);
        request.setAttribute("data", data);
        request.setAttribute("mensagem", "Clique no botão Salvar para excluir");

        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        objVenda.setId(Integer.valueOf(idVenda));

        objVendaDao.excluir(objVenda);

        request.setAttribute("mensagem", "Venda excluída com sucesso!");
        encaminharPagina(request, response);
    }
}