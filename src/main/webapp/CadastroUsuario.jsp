<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Cadastro de Usuário - Supermercado</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
    </head>
    <%@include file="menu.jsp" %>
    <body>
        <h1>Cadastro de Novo Usuário</h1>

        <c:if test="${not empty mensagem}">
            <p style="color: #551A8B; font-weight: bold; background-color: #f2c2f2; padding: 8px; border-radius: 4px; display: inline-block;">
                ${mensagem}
            </p>
        </c:if>

        <form method="post" action="${pageContext.request.contextPath}${URL_BASE}/LoginControlador">
            <input type="hidden" name="opcao" value="cadastrar" />
            <p>
                <label>Nome de Usuário (Login):</label><br>
                <input type="text" name="username" required size="30">
            </p>
            <p>
                <label>E-mail:</label><br>
                <input type="email" name="email" required size="30">
            </p>
            <p>
                <label>Senha:</label><br>
                <input type="password" name="password" required size="30">
            </p>
            <p>
                <input type="submit" value="Cadastrar">
            </p>
        </form>

        <p>
            <a href="${pageContext.request.contextPath}/login.jsp" style="color: #551A8B; font-weight: bold;">Voltar para o Login</a>
        </p>
    </body>
</html>
