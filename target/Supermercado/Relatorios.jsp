<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Central de Relatórios - Supermercado</title>
        <style>
            .rel-grid{display:grid;grid-template-columns:repeat(auto-fill,minmax(300px,1fr));gap:16px;margin:16px 0 32px}
            .rel{background:#fff;border-radius:12px;box-shadow:0 2px 8px rgba(0,0,0,.06);padding:18px}
            .rel h4{margin:0 0 6px}.rel p{margin:0 0 12px;color:#6b7280;font-size:14px}
            .rel a{display:inline-block;margin:4px 6px 0 0;padding:6px 12px;border-radius:8px;background:#2563eb;color:#fff;text-decoration:none;font-size:13px}
            .rel a.xl{background:#16a34a}.rel a.ht{background:#6b7280}
            .rel input{padding:4px;margin:2px 0}
        </style>
    </head>
    <%@include file="menu.jsp" %>
    <body>
        <% String J = request.getContextPath() + WebConstante.BASE_PATH + "/RelatorioJasperControlador";
           String X = request.getContextPath() + WebConstante.BASE_PATH + "/RelatorioExcelControlador"; %>
        <h2>Central de Relatórios</h2>

        <h3>Abordagem 1 – JasperReports (PDF / Excel / HTML)</h3>
        <div class="rel-grid">
            <div class="rel"><h4>Vendas por período</h4><p>Vendas no intervalo escolhido e total faturado.</p>
                <form action="<%=J%>" method="get" target="_blank">
                    <input type="hidden" name="relatorio" value="vendas_periodo">
                    De <input type="date" name="dataInicio"> até <input type="date" name="dataFim"><br>
                    <select name="formato"><option value="pdf">PDF</option><option value="xlsx">Excel</option><option value="html">HTML</option></select>
                    <button type="submit">Gerar</button>
                </form></div>
            <% String[][] js = {
                {"produtos_mais_vendidos","Produtos mais vendidos","Quantidade e faturamento de cada produto."},
                {"posicao_estoque","Posição de estoque","Saldo atual, mínimo e sugestão de reposição."},
                {"faturamento_categoria","Faturamento por categoria","Quanto cada categoria fatura."},
                {"clientes_cidade","Clientes por cidade","Ranking de clientes por cidade e valor gasto."}};
               for (String[] r : js) { %>
            <div class="rel"><h4><%=r[1]%></h4><p><%=r[2]%></p>
                <a target="_blank" href="<%=J%>?relatorio=<%=r[0]%>&formato=pdf">PDF</a>
                <a class="xl" href="<%=J%>?relatorio=<%=r[0]%>&formato=xlsx">Excel</a>
                <a class="ht" target="_blank" href="<%=J%>?relatorio=<%=r[0]%>&formato=html">HTML</a></div>
            <% } %>
        </div>

        <h3>Abordagem 3 – Planilhas Excel (Apache POI)</h3>
        <div class="rel-grid">
            <% String[][] xs = {
                {"margem_lucro","Margem de lucro por produto","Margens abaixo de 20% aparecem em vermelho."},
                {"compras_fornecedor","Compras por fornecedor","Entradas, quantidade e valor comprado de cada fornecedor."},
                {"promocoes","Vigência das promoções","Promoções vigentes, futuras e encerradas."},
                {"folha_pagamento","Folha de pagamento","Custo por cargo e detalhe por funcionário (2 abas)."},
                {"valor_estoque","Valor do estoque por categoria","Capital parado em estoque, a custo e a preço de venda."}};
               for (String[] r : xs) { %>
            <div class="rel"><h4><%=r[1]%></h4><p><%=r[2]%></p>
                <a class="xl" href="<%=X%>?relatorio=<%=r[0]%>">Baixar Excel</a></div>
            <% } %>
        </div>
    </body>
</html>
