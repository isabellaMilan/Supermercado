<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Cadastro Categoria</title>
    </head>
    <%@include file="menu.jsp" %>
    <body>
        <h1>Cadastro Categoria</h1>

        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/CategoriaControlador">
            <input type="hidden" required="" name="opcao" value="${empty opcao ? 'cadastrar' : opcao}"/>
            <input type="hidden" required="" name="id" value="${id}"/>
            <p><label>NOME: </label>
                <input type="text" required="" name="nome" value="${nome}" size="40">
            </p>
            <input type="submit" value="Salvar" name="Salvar" style="float: left">
        </form>
        <form id="cadastroForm" name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/CategoriaControlador">
            <input type="submit" value="Cancelar" name="btnCancelar">
            <input type="hidden" name="opcao" value="cancelar">

        </form>

        <h2>${mensagem}</h2>

        <table border="1">
            <tr>
                <th>ID</th>
                <th>NOME</th>
                <th>ALTERAR</th>
                <th>EXCLUIR</th>
            </tr>

            <c:forEach var="categoria" items="${listaCategoria}">
                <tr>
                    <td>${categoria.id}</td>
                    <td>${categoria.nome}</td>
                    <td>
                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/CategoriaControlador">
                            <input type="hidden" required="" name="id" value="${categoria.id}"/>
                            <input type="hidden" required="" name="nome" value="${categoria.nome}"/>
                            <input type="hidden" required="" name="opcao" value="confirmarAlterar"/>
                            <button type="submit">Alterar</button>
                        </form>
                    </td>
                    <td>
                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/CategoriaControlador">
                            <input type="hidden" required="" name="id" value="${categoria.id}"/>
                            <input type="hidden" required="" name="nome" value="${categoria.nome}"/>
                            <input type="hidden" required="" name="opcao" value="confirmarExcluir"/>
                            <button type="submit">Excluir</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </body>
</html>
