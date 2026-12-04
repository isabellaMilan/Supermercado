<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Cadastro Cliente</title>
    </head>
    <%@include file="menu.jsp" %>
    <body>
        <h1>Cadastro Cliente</h1>

        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ClienteControlador">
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
            <p><label>ENDERECO: </label>
                <input type="text" required="" name="endereco" value="${endereco}" size="40">
            </p>
            <p><label>CIDADE: </label>
                <input type="text" name="cidade" value="${cidade}" size="40">
            </p>
            <p><label>ESTADO: </label>
                <input type="text" required="" name="estado" value="${estado}" size="40">
            </p>
            <p><label>CEP: </label>
                <input type="text" required="" name="cep" value="${cep}" size="40">
            </p>
            <input type="submit" value="Salvar" name="Salvar" style="float: left">
        </form>
        <form id="cadastroForm" name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ClienteControlador">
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
                <th>ENDERECO</th>
                <th>CIDADE</th>
                <th>ESTADO</th>
                <th>CEP</th>
                <th>ALTERAR</th>
                <th>EXCLUIR</th>
            </tr>

            <c:forEach var="cliente" items="${listaCliente}">
                <tr>
                    <td>${cliente.id}</td>
                    <td>${cliente.nome}</td>
                    <td>${cliente.cpf}</td>
                    <td>${cliente.email}</td>
                    <td>${cliente.telefone}</td>
                    <td>${cliente.endereco}</td>
                    <td>${cliente.cidade}</td>
                    <td>${cliente.estado}</td>
                    <td>${cliente.cep}</td>
                    <td>
                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/ClienteControlador">
                            <input type="hidden" required="" name="id" value="${cliente.id}"/>
                            <input type="hidden" required="" name="nome" value="${cliente.nome}"/>
                            <input type="hidden" required="" name="cpf" value="${cliente.cpf}"/>
                            <input type="hidden" required="" name="email" value="${cliente.email}"/>
                            <input type="hidden" required="" name="telefone" value="${cliente.telefone}"/>
                            <input type="hidden" required="" name="endereco" value="${cliente.endereco}"/>
                            <input type="hidden" required="" name="cidade" value="${cliente.cidade}"/>
                            <input type="hidden" required="" name="estado" value="${cliente.estado}"/>
                            <input type="hidden" required="" name="cep" value="${cliente.cep}"/>
                            <input type="hidden" required="" name="opcao" value="confirmarAlterar"/>
                            <button type="submit">Alterar</button>
                        </form>
                    </td>
                    <td>
                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/ClienteControlador">
                            <input type="hidden" required="" name="id" value="${cliente.id}"/>
                            <input type="hidden" required="" name="nome" value="${cliente.nome}"/>
                            <input type="hidden" required="" name="cpf" value="${cliente.cpf}"/>
                            <input type="hidden" required="" name="email" value="${cliente.email}"/>
                            <input type="hidden" required="" name="telefone" value="${cliente.telefone}"/>
                            <input type="hidden" required="" name="endereco" value="${cliente.endereco}"/>
                            <input type="hidden" required="" name="cidade" value="${cliente.cidade}"/>
                            <input type="hidden" required="" name="estado" value="${cliente.estado}"/>
                            <input type="hidden" required="" name="cep" value="${cliente.cep}"/>
                            <input type="hidden" required="" name="opcao" value="confirmarExcluir"/>
                            <button type="submit">Excluir</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </body>
</html>
