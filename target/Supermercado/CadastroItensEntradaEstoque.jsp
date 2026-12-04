<%-- 
    Document   : CadastroItensEntradaEstoque
    Created on : 7 de ago. de 2026
    Author     : 14095977680
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%@include file="menu.jsp" %>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">

<body>

    <h1>Cadastro Itens Entrada Estoque</h1>

    <form name="cadastro" method="get"
          action="${pageContext.request.contextPath}${URL_BASE}/ItensEntradaEstoqueControlador">

        <input type="hidden" name="opcao" value="${opcao}"/>
        <input type="hidden" name="idItensEntradaEstoque"
               value="${idItensEntradaEstoque}"/>

        <p>
            <label>Entrada: </label>
            <select name="entradaId">

                <c:forEach var="entrada" items="${listaEntrada}">
                    <c:choose>

                        <c:when test="${entrada.id eq entradaId}">
                            <option selected value="${entrada.id}">
                                ${entrada.id}
                            </option>
                        </c:when>

                        <c:otherwise>
                            <option value="${entrada.id}">
                                ${entrada.id}
                            </option>
                        </c:otherwise>

                    </c:choose>
                </c:forEach>

            </select>
        </p>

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
            <label>Quantidade: </label>
            <input type="text" name="quantidade"
                   value="${quantidade}">
        </p>

        <p>
            <label>Preço Unitário: </label>
            <input type="text" name="precoUnitario"
                   value="${precoUnitario}">
        </p>

        <p>
            <label>Subtotal: </label>
            <input type="text" name="subtotal"
                   value="${subtotal}">
        </p>

        <p>
            <label>Data: </label>
            <input type="date" name="data"
                   value="${data}" size="10">
        </p>

        <input type="submit" value="Salvar" name="Salvar"
               style="float:left; margin-right: 3px">

    </form>

    <form id="cadastroForm" name="cadastro" method="get"
          action="${pageContext.request.contextPath}${URL_BASE}/ItensEntradaEstoqueControlador">

        <input type="submit" value="Cancelar" name="btnCancelar">
        <input type="hidden" name="opcao" value="cancelar">

    </form>

    <h2>${mensagem}</h2>

    <table border="1">

        <c:if test="${not empty listaItensEntradaEstoque}">

            <tr>
                <th>ID</th>
                <th>ENTRADA</th>
                <th>PRODUTO</th>
                <th>QUANTIDADE</th>
                <th>PREÇO UNITÁRIO</th>
                <th>SUBTOTAL</th>
                <th>DATA</th>
                <th>ALTERAR</th>
                <th>EXCLUIR</th>
            </tr>

        </c:if>

        <c:forEach var="item"
                   items="${listaItensEntradaEstoque}">

            <tr>

                <td>${item.id}</td>
                <td>${item.entradaId}</td>
                <td>${item.produtoId}</td>
                <td>${item.quantidade}</td>
                <td>${item.precoUnitario}</td>
                <td>${item.subtotal}</td>
                <td>${item.data}</td>

                <td>

                    <form name="cadastro" method="get"
                          action="${pageContext.request.contextPath}${URL_BASE}/ItensEntradaEstoqueControlador">

                        <input type="hidden"
                               name="idItensEntradaEstoque"
                               value="${item.id}"/>

                        <input type="hidden"
                               name="entradaId"
                               value="${item.entradaId}"/>

                        <input type="hidden"
                               name="produtoId"
                               value="${item.produtoId}"/>

                        <input type="hidden"
                               name="quantidade"
                               value="${item.quantidade}"/>

                        <input type="hidden"
                               name="precoUnitario"
                               value="${item.precoUnitario}"/>

                        <input type="hidden"
                               name="subtotal"
                               value="${item.subtotal}"/>

                        <input type="hidden"
                               name="data"
                               value="${item.data}"/>

                        <input type="hidden"
                               name="opcao"
                               value="confirmarAlterar"/>

                        <button type="submit">Alterar</button>

                    </form>

                </td>

                <td>

                    <form name="cadastro" method="get"
                          action="${pageContext.request.contextPath}${URL_BASE}/ItensEntradaEstoqueControlador">

                        <input type="hidden"
                               name="idItensEntradaEstoque"
                               value="${item.id}"/>

                        <input type="hidden"
                               name="opcao"
                               value="confirmarExcluir"/>

                        <button type="submit">Excluir</button>

                    </form>

                </td>

            </tr>

        </c:forEach>

    </table>

</body>