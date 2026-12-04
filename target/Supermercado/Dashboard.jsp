<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="java.text.NumberFormat"%>
<%@page import="java.util.Locale"%>
<%!
    String js(String s) { return s.replace("\\", "\\\\").replace("'", "\\'"); }
%>
<%
    if (request.getAttribute("faturamento") == null) {
        response.sendRedirect(request.getContextPath() + br.edu.ifsuldeminas.yurihenrique.servico.WebConstante.BASE_PATH + "/DashboardControlador");
        return;
    }
    NumberFormat moeda = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
    NumberFormat num = NumberFormat.getNumberInstance(new Locale("pt", "BR"));
    List<String[]> vendasDia = (List<String[]>) request.getAttribute("vendasDia");
    List<String[]> categorias = (List<String[]>) request.getAttribute("categorias");
    List<String[]> topProdutos = (List<String[]>) request.getAttribute("topProdutos");
    List<String[]> estoqueCritico = (List<String[]>) request.getAttribute("estoqueCritico");
    StringBuilder dl = new StringBuilder(), dv = new StringBuilder(), cl = new StringBuilder(), cv = new StringBuilder();
    for (String[] r : vendasDia) { dl.append("'").append(js(r[0])).append("',"); dv.append(r[1].isEmpty() ? "0" : r[1]).append(","); }
    for (String[] r : categorias) { cl.append("'").append(js(r[0])).append("',"); cv.append(r[1].isEmpty() ? "0" : r[1]).append(","); }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Dashboard - Supermercado</title>
    <script src="https://cdn.jsdelivr.net/npm/chart.js@4.4.1/dist/chart.umd.min.js"></script>
</head>
<%@include file="menu.jsp" %>
<body>
    <div class="dash-topo">
        <h1>Dashboard de indicadores</h1>
        <p>Visão geral de vendas, clientes e estoque para apoiar a tomada de decisão.</p>
    </div>

    <div class="kpis">
        <div class="kpi"><span>Faturamento total</span><strong><%= moeda.format((Double) request.getAttribute("faturamento")) %></strong></div>
        <div class="kpi"><span>Vendas realizadas</span><strong>${qtdVendas}</strong></div>
        <div class="kpi"><span>Ticket médio</span><strong><%= moeda.format((Double) request.getAttribute("ticketMedio")) %></strong></div>
        <div class="kpi"><span>Clientes</span><strong>${clientes}</strong></div>
        <div class="kpi"><span>Produtos</span><strong>${produtos}</strong></div>
        <div class="kpi"><span>Valor em estoque (custo)</span><strong><%= moeda.format((Double) request.getAttribute("valorEstoque")) %></strong></div>
        <div class="kpi <%= ((Long) request.getAttribute("estoqueBaixo")) > 0 ? "kpi-alerta" : "" %>"><span>Produtos com estoque baixo</span><strong>${estoqueBaixo}</strong></div>
    </div>

    <div class="graficos">
        <div class="painel"><h3>Faturamento por dia</h3><canvas id="gDias"></canvas></div>
        <div class="painel"><h3>Faturamento por categoria</h3><canvas id="gCat"></canvas></div>
    </div>

    <div class="graficos">
        <div class="painel">
            <h3>Top 5 produtos mais vendidos</h3>
            <table>
                <tr><th>Produto</th><th>Qtd.</th><th>Faturamento</th></tr>
                <% if (topProdutos.isEmpty()) { %><tr><td colspan="3">Nenhuma venda registrada.</td></tr><% } %>
                <% for (String[] r : topProdutos) { %>
                <tr><td><%= r[0] %></td><td><%= num.format(Double.parseDouble(r[1].isEmpty() ? "0" : r[1])) %></td><td><%= moeda.format(Double.parseDouble(r[2].isEmpty() ? "0" : r[2])) %></td></tr>
                <% } %>
            </table>
        </div>
        <div class="painel">
            <h3>Estoque crítico (repor)</h3>
            <table>
                <tr><th>Produto</th><th>Atual</th><th>Mínimo</th></tr>
                <% if (estoqueCritico.isEmpty()) { %><tr><td colspan="3">Estoque em dia. ✅</td></tr><% } %>
                <% for (String[] r : estoqueCritico) { %>
                <tr><td><%= r[0] %></td><td style="color:#dc2626;font-weight:600"><%= num.format(Double.parseDouble(r[1].isEmpty() ? "0" : r[1])) %></td><td><%= num.format(Double.parseDouble(r[2].isEmpty() ? "0" : r[2])) %></td></tr>
                <% } %>
            </table>
        </div>
    </div>

    <script>
        if (window.Chart) {
            new Chart(document.getElementById('gDias'), {
                type: 'line',
                data: { labels: [<%= dl %>], datasets: [{ label: 'R$', data: [<%= dv %>], borderColor: '#2563eb', backgroundColor: 'rgba(37,99,235,.12)', fill: true, tension: .3 }] },
                options: { plugins: { legend: { display: false } } }
            });
            new Chart(document.getElementById('gCat'), {
                type: 'doughnut',
                data: { labels: [<%= cl %>], datasets: [{ data: [<%= cv %>], backgroundColor: ['#2563eb','#16a34a','#f59e0b','#dc2626','#7c3aed','#0891b2','#db2777','#65a30d'] }] },
                options: { plugins: { legend: { position: 'right' } } }
            });
        }
    </script>
</body>
</html>
