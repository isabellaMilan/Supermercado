<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Cadastro Marca</title>
    </head>
    <%@include file="menu.jsp" %>
    <body>
        <h1>Cadastro Marca</h1>

        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/MarcaControlador">
            <input type="hidden" name="opcao" value="${empty opcao ? 'cadastrar' : opcao}"/>
            <input type="hidden" name="id" value="${id}"/>
            <p><label>NOME: </label>
                <input type="text" required="" name="nome" value="${nome}" size="40">
            </p>
            <p><label>DESCRICAO: </label>
                <input type="text" required="" name="descricao" value="${descricao}" size="40">
            </p>
            <input type="submit" value="Salvar" name="Salvar" style="float: left">
        </form>
        <form id="cadastroForm" name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/MarcaControlador">
            <input type="submit" value="Cancelar" name="btnCancelar">
            <input type="hidden" name="opcao" value="cancelar">

        </form>


        <h2>${mensagem}</h2>

        <table border="1">
            <tr>
                <th>ID</th>
                <th>NOME</th>
                <th>DESCRICAO</th>
                <th>ALTERAR</th>
                <th>EXCLUIR</th>
            </tr>

            <c:forEach var="marca" items="${listaMarca}">
                <tr>
                    <td>${marca.id}</td>
                    <td>${marca.nome}</td>
                    <td>${marca.descricao}</td>
                    <td>
                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/MarcaControlador">
                            <input type="hidden" name="id" value="${marca.id}"/>
                            <input type="hidden" name="nome" value="${marca.nome}"/>
                            <input type="hidden" name="descricao" value="${marca.descricao}"/>
                            <input type="hidden" name="opcao" value="confirmarAlterar"/>
                            <button type="submit">Alterar</button>
                        </form>
                    </td>
                    <td>
                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/MarcaControlador">
                            <input type="hidden" name="id" value="${marca.id}"/>
                            <input type="hidden" name="nome" value="${marca.nome}"/>
                            <input type="hidden" name="descricao" value="${marca.descricao}"/>
                            <input type="hidden" name="opcao" value="confirmarExcluir"/>
                            <button type="submit">Excluir</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </body>
</html>
