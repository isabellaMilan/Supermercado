<%--
    Document   : index
    Created on : 3 de jul. de 2026, 09:13:49
    Author     : isa
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Painel - Supermercado</title>
    </head>
    <%@include file="menu.jsp" %>
    <body>
        <div class="dash-topo">
            <h1>Painel de gestão</h1>
            <p>Seja bem-vindo(a)! Escolha uma área para começar.</p>
        </div>
        <section class="modulo">
            <h3>Indicadores</h3>
            <div class="cards">
                <a class="card" href="${pageContext.request.contextPath}${URL_BASE}/DashboardControlador"><div class="ic">📈</div><div><strong>Dashboard</strong><span>Vendas, clientes e estoque em gráficos</span></div></a>
            </div>
        </section>
        <section class="modulo">
            <h3>Cadastros gerais</h3>
            <div class="cards">
                <a class="card" href="${pageContext.request.contextPath}${URL_BASE}/CategoriaControlador"><div class="ic">🏷️</div><div><strong>Categoria</strong><span>Grupos de produtos</span></div></a>
                <a class="card" href="${pageContext.request.contextPath}${URL_BASE}/MarcaControlador"><div class="ic">®️</div><div><strong>Marca</strong><span>Fabricantes</span></div></a>
                <a class="card" href="${pageContext.request.contextPath}${URL_BASE}/UnidadeMedidaControlador"><div class="ic">📏</div><div><strong>Unidade de Medida</strong><span>Kg, L, un…</span></div></a>
            </div>
        </section>
        <section class="modulo">
            <h3>Pessoas</h3>
            <div class="cards">
                <a class="card" href="${pageContext.request.contextPath}${URL_BASE}/ClienteControlador"><div class="ic">👤</div><div><strong>Cliente</strong><span>Cadastro de clientes</span></div></a>
                <a class="card" href="${pageContext.request.contextPath}${URL_BASE}/FornecedorControlador"><div class="ic">🚚</div><div><strong>Fornecedor</strong><span>Parceiros de compra</span></div></a>
                <a class="card" href="${pageContext.request.contextPath}${URL_BASE}/FuncionarioControlador"><div class="ic">🧑‍💼</div><div><strong>Funcionário</strong><span>Equipe da loja</span></div></a>
            </div>
        </section>
        <section class="modulo">
            <h3>Produtos e promoções</h3>
            <div class="cards">
                <a class="card" href="${pageContext.request.contextPath}${URL_BASE}/ProdutoControlador"><div class="ic">📦</div><div><strong>Produto</strong><span>Catálogo</span></div></a>
                <a class="card" href="${pageContext.request.contextPath}${URL_BASE}/PromocaoControlador"><div class="ic">🎯</div><div><strong>Promoção</strong><span>Campanhas</span></div></a>
                <a class="card" href="${pageContext.request.contextPath}${URL_BASE}/ProdutosPromocaoControlador"><div class="ic">💲</div><div><strong>Produtos em Promoção</strong><span>Itens das campanhas</span></div></a>
            </div>
        </section>
        <section class="modulo">
            <h3>Vendas</h3>
            <div class="cards">
                <a class="card" href="${pageContext.request.contextPath}${URL_BASE}/VendaControlador"><div class="ic">🛒</div><div><strong>Venda</strong><span>Registro de vendas</span></div></a>
                <a class="card" href="${pageContext.request.contextPath}${URL_BASE}/ItensVendaControlador"><div class="ic">🧾</div><div><strong>Itens da Venda</strong><span>Produtos vendidos</span></div></a>
            </div>
        </section>
        <section class="modulo">
            <h3>Estoque</h3>
            <div class="cards">
                <a class="card" href="${pageContext.request.contextPath}${URL_BASE}/EstoqueControlador"><div class="ic">🏬</div><div><strong>Estoque</strong><span>Entradas de estoque</span></div></a>
                <a class="card" href="${pageContext.request.contextPath}${URL_BASE}/ItensEntradaEstoqueControlador"><div class="ic">📥</div><div><strong>Itens de Entrada</strong><span>Produtos recebidos</span></div></a>
            </div>
        </section>
        <section class="modulo">
            <h3>Relatórios</h3>
            <div class="cards">
                <a class="card" href="${pageContext.request.contextPath}/Relatorios.jsp"><div class="ic">📊</div><div><strong>Central de Relatórios</strong><span>10 relatórios em PDF, Excel e HTML</span></div></a>
            </div>
        </section>
    </body>
</html>
