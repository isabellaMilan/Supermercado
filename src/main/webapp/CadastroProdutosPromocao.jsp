<%-- 
    Document   : CadastroProdutosPromocao
    Created on : 7 de jul de 2026
    Author     : 12429885646
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Cadastro Produtos Promoção</title>
    </head>
    
    <%@include file="menu.jsp" %>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
    
    <body>
        <h1>Cadastro Produtos Promoção</h1>
        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ProdutosPromocaoControlador">
            <input type="hidden" name="opcao" value="${opcao}"/>
            <input type="hidden" name="idProdutosPromocao" value="${idProdutosPromocao}"/>
            <p><label>Produto: </label>
                <select name="produtoProdutosPromocao">
                    <c:forEach var="produto" items="${listaProduto}">
                        <c:choose>
                            <c:when test="${produto.idProduto eq produtoProdutosPromocao}">
                                <option selected value="${produto.idProduto}"> ${produto.nome}</option>
                            </c:when>
                            <c:otherwise>
                                <option value="${produto.idProduto}"> ${produto.nome}</option>
                            </c:otherwise>
                        </c:choose>
                        
                    </c:forEach> 
                </select>
            </p>
            <p><label>Promoção: </label>
                <select name="promocaoProdutosPromocao">
                    <c:forEach var="promocao" items="${listaPromocao}">
                        <c:choose>
                            <c:when test="${promocao.id eq promocaoProdutosPromocao}">
                                <option selected value="${promocao.id}"> ${promocao.nome}</option>
                            </c:when>
                            <c:otherwise>
                                <option value="${promocao.id}"> ${promocao.nome}</option>
                            </c:otherwise>
                        </c:choose>
                        
                    </c:forEach> 
                </select>
            </p>
            <p><label>Data: </label><input type="date" name="dataProdutosPromocao" value="${dataProdutosPromocao}" size="10"></p>
            <input type="submit" value="Salvar" name="Salvar" style="float:left; margin-right: 3px">

        </form>
        <form id="cadastroForm" name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ProdutosPromocaoControlador">
            <input type="submit" value="Cancelar" name="btnCancelar">
            <input type="hidden" name="opcao" value="cancelar">
        </form>

        <h2>${mensagem}</h2>
       
        <table border="1">
            <c:if test="${not empty listaProdutosPromocao}">
            <tr><th>ID</th><th>PRODUTO</th><th>PROMOÇÃO</th><th>DATA</th><th>ALTERAR</th><th>EXCLUIR</th></tr>
            </c:if>
            <c:forEach var="produtosPromocao" items="${listaProdutosPromocao}">
                <tr>
                    <td>${produtosPromocao.ID}</td>
                    <td>${produtosPromocao.produto.nome}</td>
                    <td>${produtosPromocao.promocao.nome}</td>
                    <td>${produtosPromocao.data}</td>
                    <td>
                        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ProdutosPromocaoControlador">
                            <input type="hidden" name="idProdutosPromocao" value="${produtosPromocao.ID}"/>
                            <input type="hidden" name="produtoProdutosPromocao" value="${produtosPromocao.produto.idProduto}"/>
                            <input type="hidden" name="promocaoProdutosPromocao" value="${produtosPromocao.promocao.id}"/>
                            <input type="hidden" name="dataProdutosPromocao" value="${produtosPromocao.data}"/>
                            <input type="hidden" name="opcao" value="confirmarAlterar"/>
                            <button type="submit">Alterar</button>
                        </form>
                    </td>
                     <td>
                        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ProdutosPromocaoControlador">
                            <input type="hidden" name="idProdutosPromocao" value="${produtosPromocao.ID}"/>
                            <input type="hidden" name="produtoProdutosPromocao" value="${produtosPromocao.produto.idProduto}"/>
                            <input type="hidden" name="promocaoProdutosPromocao" value="${produtosPromocao.promocao.id}"/>
                            <input type="hidden" name="dataProdutosPromocao" value="${produtosPromocao.data}"/>
                            <input type="hidden" name="opcao" value="confirmarExcluir"/>
                            <button type="submit">Excluir</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </table>
        
    </body>
</html>