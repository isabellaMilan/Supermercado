<%-- 
    Document   : CadastroEstoque
    Created on : 7 de ago. de 2026
    Author     : 14095977680
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%@include file="menu.jsp" %>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">

<body>

    <h1>Cadastro Estoque</h1>

    <form name="cadastro" method="get"
          action="${pageContext.request.contextPath}${URL_BASE}/EstoqueControlador">

        <input type="hidden" name="opcao" value="${opcao}"/>
        <input type="hidden" name="idEstoque" value="${idEstoque}"/>

        <p>
            <label>Produto: </label>
            <select name="produtoId">

                <c:forEach var="produto" items="${listaProduto}">
                    <c:choose>

                        <c:when test="${produto.idProduto eq produtoId}">
                            <option selected value="${produto.idProduto}">
                                ${produto.nome}
                            </option>
                        </c:when>

                        <c:otherwise>
                            <option value="${produto.idProduto}">
                                ${produto.nome}
                            </option>
                        </c:otherwise>

                    </c:choose>
                </c:forEach>

            </select>
        </p>

        <p>
            <label>Quantidade Total: </label>
            <input type="text" name="quantidadeTotal"
                   value="${quantidadeTotal}">
        </p>

        <p>
            <label>Quantidade Mínima: </label>
            <input type="text" name="quantidadeMinima"
                   value="${quantidadeMinima}">
        </p>

        <p>
            <label>Quantidade Máxima: </label>
            <input type="text" name="quantidadeMaxima"
                   value="${quantidadeMaxima}">
        </p>

        <p>
            <label>Última Atualização: </label>
            <input type="date" name="ultimaAtualizacao"
                   value="${ultimaAtualizacao}" size="10">
        </p>

        <input type="submit" value="Salvar" name="Salvar"
               style="float:left; margin-right: 3px">

    </form>

    <form id="cadastroForm" name="cadastro" method="get"
          action="${pageContext.request.contextPath}${URL_BASE}/EstoqueControlador">

        <input type="submit" value="Cancelar" name="btnCancelar">
        <input type="hidden" name="opcao" value="cancelar">

    </form>

    <h2>${mensagem}</h2>

    <table border="1">

        <c:if test="${not empty listaEstoque}">
            <tr>
                <th>ID</th>
                <th>PRODUTO</th>
                <th>QUANTIDADE TOTAL</th>
                <th>QUANTIDADE MÍNIMA</th>
                <th>QUANTIDADE MÁXIMA</th>
                <th>ÚLTIMA ATUALIZAÇÃO</th>
                <th>ALTERAR</th>
                <th>EXCLUIR</th>
            </tr>
        </c:if>

        <c:forEach var="estoque" items="${listaEstoque}">

            <tr>

                <td>${estoque.id}</td>
                <td>${estoque.produtoId}</td>
                <td>${estoque.quantidadeTotal}</td>
                <td>${estoque.quantidadeMinima}</td>
                <td>${estoque.quantidadeMaxima}</td>
                <td>${estoque.ultimaAtualizacao}</td>

                <td>
                    <form name="cadastro" method="get"
                          action="${pageContext.request.contextPath}${URL_BASE}/EstoqueControlador">

                        <input type="hidden" name="idEstoque"
                               value="${estoque.id}"/>

                        <input type="hidden" name="produtoId"
                               value="${estoque.produtoId}"/>

                        <input type="hidden" name="quantidadeTotal"
                               value="${estoque.quantidadeTotal}"/>

                        <input type="hidden" name="quantidadeMinima"
                               value="${estoque.quantidadeMinima}"/>

                        <input type="hidden" name="quantidadeMaxima"
                               value="${estoque.quantidadeMaxima}"/>

                        <input type="hidden" name="ultimaAtualizacao"
                               value="${estoque.ultimaAtualizacao}"/>

                        <input type="hidden" name="opcao"
                               value="confirmarAlterar"/>

                        <button type="submit">Alterar</button>

                    </form>
                </td>

                <td>
                    <form name="cadastro" method="get"
                          action="${pageContext.request.contextPath}${URL_BASE}/EstoqueControlador">

                        <input type="hidden" name="idEstoque"
                               value="${estoque.id}"/>

                        <input type="hidden" name="opcao"
                               value="confirmarExcluir"/>

                        <button type="submit">Excluir</button>

                    </form>
                </td>

            </tr>

        </c:forEach>

    </table>

</body>