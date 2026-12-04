package br.edu.ifsuldeminas.yurihenrique.controlador;

import br.edu.ifsuldeminas.yurihenrique.modelo.dao.DashboardDAO;
import br.edu.ifsuldeminas.yurihenrique.servico.WebConstante;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

@WebServlet(WebConstante.BASE_PATH + "/DashboardControlador")
public class DashboardControlador extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        DashboardDAO dao = new DashboardDAO();
        request.setAttribute("faturamento", dao.faturamentoTotal());
        request.setAttribute("qtdVendas", (long) dao.quantidadeVendas());
        request.setAttribute("ticketMedio", dao.ticketMedio());
        request.setAttribute("clientes", (long) dao.totalClientes());
        request.setAttribute("produtos", (long) dao.totalProdutos());
        request.setAttribute("estoqueBaixo", (long) dao.produtosEstoqueBaixo());
        request.setAttribute("valorEstoque", dao.valorEstoque());

        List<String[]> dias = dao.vendasPorDia();
        Collections.reverse(dias); // ordem cronológica no gráfico
        request.setAttribute("vendasDia", dias);
        request.setAttribute("categorias", dao.faturamentoPorCategoria());
        request.setAttribute("topProdutos", dao.topProdutos());
        request.setAttribute("estoqueCritico", dao.estoqueCritico());

        request.getRequestDispatcher("/Dashboard.jsp").forward(request, response);
    }
}
