<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Redefinir Senha - Supermercado</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
    </head>
    <%@include file="menu.jsp" %>
    <body>
        <h1>Criar Nova Senha</h1>

        <c:if test="${not empty mensagem}">
            <p style="color: #551A8B; font-weight: bold; background-color: #f2c2f2; padding: 8px; border-radius: 4px; display: inline-block;">
                ${mensagem}
            </p>
        </c:if>

        <form method="post" action="${pageContext.request.contextPath}${URL_BASE}/LoginControlador">
            <input type="hidden" name="opcao" value="redefinirSenha" />
            <input type="hidden" name="token" value="${param.token != null ? param.token : token}" />
            <p>
                <label>Nova Senha:</label><br>
                <input type="password" name="novaSenha" required size="30">
            </p>
            <p>
                <label>Confirmar Nova Senha:</label><br>
                <input type="password" name="confirmaSenha" required size="30">
            </p>
            <p>
                <input type="submit" value="Salvar Nova Senha">
            </p>
        </form>

        <p>
            <a href="${pageContext.request.contextPath}/login.jsp" style="color: #551A8B; font-weight: bold;">Voltar para o Login</a>
        </p>
    </body>
</html>
