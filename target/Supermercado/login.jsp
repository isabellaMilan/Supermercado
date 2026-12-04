<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Login - Supermercado</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
    </head>
    <%@include file="menu.jsp" %>
    <body>
        <h1>Acesso ao Sistema</h1>

        <c:if test="${not empty mensagem}">
            <p style="color: #551A8B; font-weight: bold; background-color: #f2c2f2; padding: 8px; border-radius: 4px; display: inline-block;">
                ${mensagem}
            </p>
        </c:if>

        <form method="post" action="${pageContext.request.contextPath}${URL_BASE}/LoginControlador">
            <input type="hidden" name="opcao" value="login" />
            <p>
                <label>Usuário:</label><br>
                <input type="text" name="username" required size="30">
            </p>
            <p>
                <label>Senha:</label><br>
                <input type="password" name="password" required size="30">
            </p>
            <p>
                <input type="submit" value="Entrar">
            </p>
        </form>

        <p>
            <a href="${pageContext.request.contextPath}/CadastroUsuario.jsp" style="color: #551A8B; font-weight: bold;">Cadastrar Novo Usuário</a>
            &nbsp;|&nbsp;
            <a href="${pageContext.request.contextPath}/esqueciSenha.jsp" style="color: #551A8B; font-weight: bold;">Esqueci minha senha</a>
        </p>
    </body>
</html>
