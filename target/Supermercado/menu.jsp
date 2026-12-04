<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="br.edu.ifsuldeminas.yurihenrique.servico.WebConstante"%>
<% pageContext.setAttribute("URL_BASE", WebConstante.BASE_PATH); %>

<meta name="viewport" content="width=device-width, initial-scale=1">
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
<link rel="icon" type="image/x-icon" href="${pageContext.request.contextPath}/img/favicon.png">

<nav>
    <img src="${pageContext.request.contextPath}/img/shopping-cart.png" class="carrinho-menu">
    <ul>
        <li><a href="${pageContext.request.contextPath}/index.jsp">HOME</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/DashboardControlador">DASHBOARD</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/CategoriaControlador">CATEGORIA</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/ClienteControlador">CLIENTE</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/FornecedorControlador">FORNECEDOR</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/FuncionarioControlador">FUNCIONÁRIO</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/MarcaControlador">MARCA</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/PromocaoControlador">PROMOÇÃO</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/UnidadeMedidaControlador">UNIDADE MEDIDA</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/ProdutoControlador">PRODUTO</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/ProdutosPromocaoControlador">PRODUTOSPROMOÇÃO</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/VendaControlador">VENDA</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/ItensVendaControlador">ITENSVENDA</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/EstoqueControlador">ESTOQUE</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/ItensEntradaEstoqueControlador">ITENSENTRADAESTOQUE</a></li>
        <li><a href="${pageContext.request.contextPath}/Relatorios.jsp">RELATÓRIOS</a></li>
        <li><a href="${pageContext.request.contextPath}/login.jsp">LOGIN</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/LoginControlador">LOGOUT</a></li>
    </ul>
</nav>

