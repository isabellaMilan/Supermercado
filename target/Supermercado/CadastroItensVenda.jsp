<%--
Document   : CadastroItensVenda
Created on : 7 de ago de 2026
Author     : 14095977680
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%@include file="menu.jsp" %>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">

<body>

    <h1>Cadastro Itens Venda</h1>

    <form name="cadastro"
          method="get"
          action="${pageContext.request.contextPath}${URL_BASE}/ItensVendaControlador">

        <input type="hidden" name="opcao" value="${opcao}"/>
        <input type="hidden" name="idItensVenda" value="${idItensVenda}"/>

        <p>
            <label>Venda: </label>

            <select name="vendaId">

                <c:forEach var="venda" items="${listaVenda}">

                    <c:choose>

                        <c:when test="${venda.id eq vendaId}">
                            <option selected value="${venda.id}">
                                ${venda.id}
                            </option>
                        </c:when>

                        <c:otherwise>
                            <option value="${venda.id}">
                                ${venda.id}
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
            <input type="text"
                   name="quantidade"
                   value="${quantidade}">
        </p>

        <p>
            <label>Preço Unitário: </label>
            <input type="text"
                   name="precoUnitario"
                   value="${precoUnitario}">
        </p>

        <p>
            <label>Desconto: </label>
            <input type="text"
                   name="desconto"
                   value="${desconto}">
        </p>

        <p>
            <label>Subtotal: </label>
            <input type="text"
                   name="subtotal"
                   value="${subtotal}">
        </p>

        <p>
            <label>Data: </label>
            <input type="date"
                   name="data"
                   value="${data}"
                   size="10">
        </p>

        <input type="submit"
               value="Salvar"
               name="Salvar"
               style="float:left; margin-right: 3px">

    </form>

    <form id="cadastroForm"
          name="cadastro"
          method="get"
          action="${pageContext.request.contextPath}${URL_BASE}/ItensVendaControlador">

        <input type="submit"
               value="Cancelar"
               name="btnCancelar">

        <input type="hidden"
               name="opcao"
               value="cancelar">

    </form>

    <h2>${mensagem}</h2>

    <table border="1">

        <c:if test="${not empty listaItensVenda}">

            <tr>
                <th>ID</th>
                <th>VENDA</th>
                <th>PRODUTO</th>
                <th>QUANTIDADE</th>
                <th>PREÇO UNITÁRIO</th>
                <th>DESCONTO</th>
                <th>SUBTOTAL</th>
                <th>DATA</th>
                <th>ALTERAR</th>
                <th>EXCLUIR</th>
            </tr>

        </c:if>

        <c:forEach var="item" items="${listaItensVenda}">

            <tr>

                <td>${item.id}</td>
                <td>${item.vendaId}</td>
                <td>${item.produtoId}</td>
                <td>${item.quantidade}</td>
                <td>${item.precoUnitario}</td>
                <td>${item.desconto}</td>
                <td>${item.subtotal}</td>
                <td>${item.data}</td>

                <td>

                    <form name="cadastro"
                          method="get"
                          action="${pageContext.request.contextPath}${URL_BASE}/ItensVendaControlador">

                        <input type="hidden"
                               name="idItensVenda"
                               value="${item.id}"/>

                        <input type="hidden"
                               name="vendaId"
                               value="${item.vendaId}"/>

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
                               name="desconto"
                               value="${item.desconto}"/>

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

                    <form name="cadastro"
                          method="get"
                          action="${pageContext.request.contextPath}${URL_BASE}/ItensVendaControlador">

                        <input type="hidden"
                               name="idItensVenda"
                               value="${item.id}"/>

                        <input type="hidden"
                               name="vendaId"
                               value="${item.vendaId}"/>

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
                               name="desconto"
                               value="${item.desconto}"/>

                        <input type="hidden"
                               name="subtotal"
                               value="${item.subtotal}"/>

                        <input type="hidden"
                               name="data"
                               value="${item.data}"/>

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