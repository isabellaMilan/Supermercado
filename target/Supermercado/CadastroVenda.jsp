<%--
Document   : CadastroVenda
Created on : 7 de ago de 2026
Author     : 14095977680
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%@include file="menu.jsp" %>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">

<body>

    <h1>Cadastro Venda</h1>

    <form name="cadastro" method="get"
          action="${pageContext.request.contextPath}${URL_BASE}/VendaControlador">

        <input type="hidden" name="opcao" value="${opcao}"/>
        <input type="hidden" name="idVenda" value="${idVenda}"/>

        <p>
            <label>Cliente: </label>
            <select name="clienteId">
                <c:forEach var="cliente" items="${listaCliente}">
                    <c:choose>
                        <c:when test="${cliente.id eq clienteId}">
                            <option selected value="${cliente.id}">
                                ${cliente.nome}
                            </option>
                        </c:when>
                        <c:otherwise>
                            <option value="${cliente.id}">
                                ${cliente.nome}
                            </option>
                        </c:otherwise>
                    </c:choose>
                </c:forEach>
            </select>
        </p>

        <p>
            <label>Data da Venda: </label>
            <input type="date"
                   name="dataVenda"
                   value="${dataVenda}"
                   size="10">
        </p>

        <p>
            <label>Subtotal: </label>
            <input type="text"
                   name="subtotal"
                   value="${subtotal}">
        </p>

        <p>
            <label>Desconto: </label>
            <input type="text"
                   name="desconto"
                   value="${desconto}">
        </p>

        <p>
            <label>Imposto: </label>
            <input type="text"
                   name="imposto"
                   value="${imposto}">
        </p>

        <p>
            <label>Total: </label>
            <input type="text"
                   name="total"
                   value="${total}">
        </p>

        <p>
            <label>Status: </label>
            <input type="text"
                   name="status"
                   value="${status}">
        </p>

        <p>
            <label>Observações: </label>
            <input type="text"
                   name="observacoes"
                   value="${observacoes}">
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
          action="${pageContext.request.contextPath}${URL_BASE}/VendaControlador">

        <input type="submit" value="Cancelar" name="btnCancelar">
        <input type="hidden" name="opcao" value="cancelar">

    </form>

    <h2>${mensagem}</h2>

    <table border="1">

        <c:if test="${not empty listaVenda}">
            <tr>
                <th>ID</th>
                <th>CLIENTE</th>
                <th>DATA VENDA</th>
                <th>SUBTOTAL</th>
                <th>DESCONTO</th>
                <th>IMPOSTO</th>
                <th>TOTAL</th>
                <th>STATUS</th>
                <th>OBSERVAÇÕES</th>
                <th>DATA</th>
                <th>ALTERAR</th>
                <th>EXCLUIR</th>
            </tr>
        </c:if>

        <c:forEach var="venda" items="${listaVenda}">

            <tr>

                <td>${venda.id}</td>
                <td>${venda.clienteId}</td>
                <td>${venda.dataVenda}</td>
                <td>${venda.subtotal}</td>
                <td>${venda.desconto}</td>
                <td>${venda.imposto}</td>
                <td>${venda.total}</td>
                <td>${venda.status}</td>
                <td>${venda.observacoes}</td>
                <td>${venda.data}</td>

                <td>
                    <form name="cadastro"
                          method="get"
                          action="${pageContext.request.contextPath}${URL_BASE}/VendaControlador">

                        <input type="hidden"
                               name="idVenda"
                               value="${venda.id}"/>

                        <input type="hidden"
                               name="clienteId"
                               value="${venda.clienteId}"/>

                        <input type="hidden"
                               name="dataVenda"
                               value="${venda.dataVenda}"/>

                        <input type="hidden"
                               name="subtotal"
                               value="${venda.subtotal}"/>

                        <input type="hidden"
                               name="desconto"
                               value="${venda.desconto}"/>

                        <input type="hidden"
                               name="imposto"
                               value="${venda.imposto}"/>

                        <input type="hidden"
                               name="total"
                               value="${venda.total}"/>

                        <input type="hidden"
                               name="status"
                               value="${venda.status}"/>

                        <input type="hidden"
                               name="observacoes"
                               value="${venda.observacoes}"/>

                        <input type="hidden"
                               name="data"
                               value="${venda.data}"/>

                        <input type="hidden"
                               name="opcao"
                               value="confirmarAlterar"/>

                        <button type="submit">Alterar</button>

                    </form>
                </td>

                <td>
                    <form name="cadastro"
                          method="get"
                          action="${pageContext.request.contextPath}${URL_BASE}/VendaControlador">

                        <input type="hidden"
                               name="idVenda"
                               value="${venda.id}"/>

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