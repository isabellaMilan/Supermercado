<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Esqueci Minha Senha - Supermercado</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
    </head>
    <%@include file="menu.jsp" %>
    <body>
        <h1>Recuperação de Senha</h1>

        <c:if test="${not empty mensagem}">
            <p style="color: #551A8B; font-weight: bold; background-color: #f2c2f2; padding: 8px; border-radius: 4px; display: inline-block;">
                ${mensagem}
            </p>
        </c:if>

        <c:if test="${not empty linkRecuperacao}">
            <div style="background-color: #ffffff; padding: 10px; margin: 10px 0; border: 2px solid #551A8B; border-radius: 5px; display: inline-block;">
                <p><strong>Link gerado para apresentação/teste:</strong></p>
                <a href="${linkRecuperacao}" style="color: #551A8B; font-weight: bold; word-break: break-all;">${linkRecuperacao}</a>
            </div>
        </c:if>

        <form method="post" action="${pageContext.request.contextPath}${URL_BASE}/LoginControlador">
            <input type="hidden" name="opcao" value="esqueciSenha" />
            <p>
                <label>Digite seu e-mail cadastrado:</label><br>
                <input type="email" name="email" required size="35">
            </p>
            <p>
                <input type="submit" value="Enviar Link de Recuperação">
            </p>
        </form>

        <p>
            <a href="${pageContext.request.contextPath}/login.jsp" style="color: #551A8B; font-weight: bold;">Voltar para o Login</a>
        </p>
    </body>
</html>
