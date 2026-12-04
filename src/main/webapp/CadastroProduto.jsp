<%-- 
    Document   : CadastroFuncionario
    Created on : 6 de mar de 2026, 09:12:18
    Author     : 12972779614s
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Cadastro Produto</title>
    </head>
    
    <%@include file="menu.jsp" %>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
    
    <body>
        <h1>Cadastro Produto</h1>
        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ProdutoControlador">
            <input type="hidden" name="opcao" value="${opcao}"/>
            <input type="hidden" name="idProduto" value="${idProduto}"/>
            <p><label>Nome: </label><input type="text" required="" name="nomeProduto" value="${nomeProduto}" size="40"></p>
            <p><label>Preço de venda: </label><input type="number" step="0.01" required="" name="precoProduto" value="${precoProduto}" size="8"></p>
            <p><label>Preço de custo: </label><input type="number" step="0.01" name="precoCustoProduto" value="${precoCustoProduto}" size="8"></p>
            <p><label>Descrição: </label><input type="text" name="descricaoProduto" value="${descricaoProduto}" size="40"></p>
            <p><label>Categoria: </label>
                <select name="categoriaProduto">
                    <c:forEach var="categoria" items="${listaCategoria}">
                        <c:choose>
                            <c:when test="${categoria.id eq categoriaProduto}">
                                <option selected value="${categoria.id}"> ${categoria.nome}</option>
                            </c:when>
                            <c:otherwise>
                                <option value="${categoria.id}"> ${categoria.nome}</option>
                            </c:otherwise>
                        </c:choose>
                        
                    </c:forEach> 
                </select>
            </p>
            <p><label>Marca: </label>
                <select name="marcaProduto">
                    <option value="">Sem marca</option>
                    <c:forEach var="marca" items="${listaMarca}">
                        <c:choose>
                            <c:when test="${marca.id eq marcaProduto}">
                                <option selected value="${marca.id}"> ${marca.nome}</option>
                            </c:when>
                            <c:otherwise>
                                <option value="${marca.id}"> ${marca.nome}</option>
                            </c:otherwise>
                        </c:choose>
                        
                    </c:forEach> 
                </select>
            </p>
            <p><label>Unidade de Medida: </label>
                <select name="unidadeMedidaProduto">
                    <c:forEach var="unidadeMedida" items="${listaUnidadeMedida}">
                        <c:choose>
                            <c:when test="${unidadeMedida.id eq unidadeMedidaProduto}">
                                <option selected value="${unidadeMedida.id}"> ${unidadeMedida.nome}</option>
                            </c:when>
                            <c:otherwise>
                                <option value="${unidadeMedida.id}"> ${unidadeMedida.nome}</option>
                            </c:otherwise>
                        </c:choose>
                        
                    </c:forEach> 
                </select>
            </p>
            <p><label>Fornecedor: </label>
                <select name="fornecedorProduto">
                    <c:forEach var="fornecedor" items="${listaFornecedor}">
                        <c:choose>
                            <c:when test="${fornecedor.id eq fornecedorProduto}">
                                <option selected value="${fornecedor.id}"> ${fornecedor.nome}</option>
                            </c:when>
                            <c:otherwise>
                                <option value="${fornecedor.id}"> ${fornecedor.nome}</option>
                            </c:otherwise>
                        </c:choose>
                        
                    </c:forEach> 
                </select>
            </p>
            <input type="submit" value="Salvar" name="Salvar" style="float:left; margin-right: 3px">

        </form>
        <form id="cadastroForm" name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ProdutoControlador">
            <input type="submit" value="Cancelar" name="btnCancelar">
            <input type="hidden" name="opcao" value="cancelar">
        </form>

        <h2>${mensagem}</h2>
       
        <table border="1">
            <c:if test="${not empty listaProduto}">
            <tr><th>ID</th><th>NOME</th><th>PRECO</th><th>CATEGORIA</th><th>MARCA</th><th>UNIDADE DE MEDIDA</th><th>FORNECEDOR</th><th>ALTERAR</th><th>EXCLUIR</th></tr>
            </c:if>
            <c:forEach var="produto" items="${listaProduto}">
                <tr>
                    <td>${produto.idProduto}</td>
                    <td>${produto.nome}</td>
                    <td>${produto.preco}</td>
                    <td>${produto.categoria.nome}</td>
                    <td><c:out value="${produto.marca.nome}" default="Sem marca"/></td>
                    <td>${produto.unidadeMedida.nome}</td>
                    <td>${produto.fornecedor.nome}</td>
                    <td>
                        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ProdutoControlador">
                            <input type="hidden" name="idProduto" value="${produto.idProduto}"/>
                            <input type="hidden" name="nomeProduto" value="${produto.nome}"/>
                            <input type="hidden" name="precoProduto" value="${produto.preco}"/>
                            <input type="hidden" name="precoCustoProduto" value="${produto.precoCusto}"/>
                            <input type="hidden" name="descricaoProduto" value="${produto.descricao}"/>
                            <input type="hidden" name="categoriaProduto" value="${produto.categoria.id}"/>
                            <input type="hidden" name="marcaProduto" value="${produto.marca.id}"/>
                            <input type="hidden" name="unidadeMedidaProduto" value="${produto.unidadeMedida.id}"/>
                            <input type="hidden" name="fornecedorProduto" value="${produto.fornecedor.id}"/>
                            <input type="hidden" name="opcao" value="confirmarAlterar"/>
                            <button type="submit">Alterar</button>
                        </form>
                    </td>
                     <td>
                        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ProdutoControlador">
                            <input type="hidden" name="idProduto" value="${produto.idProduto}"/>
                            <input type="hidden" name="nomeProduto" value="${produto.nome}"/>
                            <input type="hidden" name="precoProduto" value="${produto.preco}"/>
                            <input type="hidden" name="precoCustoProduto" value="${produto.precoCusto}"/>
                            <input type="hidden" name="descricaoProduto" value="${produto.descricao}"/>
                            <input type="hidden" name="categoriaProduto" value="${produto.categoria.id}"/>
                            <input type="hidden" name="marcaProduto" value="${produto.marca.id}"/>
                            <input type="hidden" name="unidadeMedidaProduto" value="${produto.unidadeMedida.id}"/>
                            <input type="hidden" name="fornecedorProduto" value="${produto.fornecedor.id}"/>
                            <input type="hidden" name="opcao" value="confirmarExcluir"/>
                            <button type="submit">Excluir</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </table>
        
    </body>
</html>
