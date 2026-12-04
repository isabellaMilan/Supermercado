<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Cadastro Funcionário</title>
    </head>
    <%@include file="menu.jsp" %>
    <body>
        <h1>Cadastro Funcionário</h1>

        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/FuncionarioControlador">
            <input type="hidden" name="opcao" value="${empty opcao ? 'cadastrar' : opcao}"/>
            <input type="hidden" name="id" value="${id}"/>
            <p><label>NOME: </label>
                <input type="text" required="" name="nome" value="${nome}" size="40">
            </p>
            <p><label>CPF: </label>
                <input type="text" required="" name="cpf" value="${cpf}" size="40">
            </p>
            <p><label>EMAIL: </label>
                <input type="text" required="" name="email" value="${email}" size="40">
            </p>
            <p><label>TELEFONE: </label>
                <input type="text" required="" name="telefone" value="${telefone}" size="40">
            </p>
            <p><label>CARGO: </label>
                <input type="text" required="" name="cargo" value="${cargo}" size="40">
            </p>
            <p><label>SALARIO: </label>
                <input type="number" required="" name="salario" value="${salario}" size="40" step="0.01">
            </p>
            <p><label>DATA ADMISSAO: </label>
                <input type="date" required="" name="dataAdmissao" value="${dataAdmissao}" size="40">
            </p>
            <input type="submit" value="Salvar" name="Salvar" style="float: left">
        </form>
        <form id="cadastroForm" name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/FuncionarioControlador">
            <input type="submit" value="Cancelar" name="btnCancelar">
            <input type="hidden" name="opcao" value="cancelar">

        </form>


        <h2>${mensagem}</h2>

        <table border="1">
            <tr>
                <th>ID</th>
                <th>NOME</th>
                <th>CPF</th>
                <th>EMAIL</th>
                <th>TELEFONE</th>
                <th>CARGO</th>
                <th>SALARIO</th>
                <th>DATA ADMISSAO</th>
                <th>ALTERAR</th>
                <th>EXCLUIR</th>
            </tr>

            <c:forEach var="funcionario" items="${listaFuncionario}">
                <tr>
                    <td>${funcionario.id}</td>
                    <td>${funcionario.nome}</td>
                    <td>${funcionario.cpf}</td>
                    <td>${funcionario.email}</td>
                    <td>${funcionario.telefone}</td>
                    <td>${funcionario.cargo}</td>
                    <td>${funcionario.salario}</td>
                    <td>${funcionario.dataAdmissao}</td>
                    <td>
                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/FuncionarioControlador">
                            <input type="hidden" name="id" value="${funcionario.id}"/>
                            <input type="hidden" name="nome" value="${funcionario.nome}"/>
                            <input type="hidden" name="cpf" value="${funcionario.cpf}"/>
                            <input type="hidden" name="email" value="${funcionario.email}"/>
                            <input type="hidden" name="telefone" value="${funcionario.telefone}"/>
                            <input type="hidden" name="cargo" value="${funcionario.cargo}"/>
                            <input type="hidden" name="salario" value="${funcionario.salario}"/>
                            <input type="hidden" name="dataAdmissao" value="${funcionario.dataAdmissao}"/>
                            <input type="hidden" name="opcao" value="confirmarAlterar"/>
                            <button type="submit">Alterar</button>
                        </form>
                    </td>
                    <td>
                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/FuncionarioControlador">
                            <input type="hidden" name="id" value="${funcionario.id}"/>
                            <input type="hidden" name="nome" value="${funcionario.nome}"/>
                            <input type="hidden" name="cpf" value="${funcionario.cpf}"/>
                            <input type="hidden" name="email" value="${funcionario.email}"/>
                            <input type="hidden" name="telefone" value="${funcionario.telefone}"/>
                            <input type="hidden" name="cargo" value="${funcionario.cargo}"/>
                            <input type="hidden" name="salario" value="${funcionario.salario}"/>
                            <input type="hidden" name="dataAdmissao" value="${funcionario.dataAdmissao}"/>
                            <input type="hidden" name="opcao" value="confirmarExcluir"/>
                            <button type="submit">Excluir</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </body>
</html>
