<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Cadastro Fornecedor</title>
    </head>
    <%@include file="menu.jsp" %>
    <body>
        <h1>Cadastro Fornecedor</h1>

        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/FornecedorControlador">
            <input type="hidden" name="opcao" value="${empty opcao ? 'cadastrar' : opcao}"/>
            <input type="hidden" name="id" value="${id}"/>
            <p><label>NOME: </label>
                <input type="text" required="" name="nome" value="${nome}" size="40">
            </p>
            <p><label>CNPJ: </label>
                <input type="text" required="" name="cnpj" value="${cnpj}" size="40">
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
                <input type="text" required="" name="cidade" value="${cidade}" size="40">
            </p>
            <p><label>ESTADO: </label>
                <input type="text" required="" name="estado" value="${estado}" size="40">
            </p>
            <p><label>CEP: </label>
                <input type="text" required="" name="cep" value="${cep}" size="40">
            </p>
            <input type="submit" value="Salvar" name="Salvar" style="float: left">
        </form>
        <form id="cadastroForm" name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/FornecedorControlador">
            <input type="submit" value="Cancelar" name="btnCancelar">
            <input type="hidden" name="opcao" value="cancelar">

        </form>


        <h2>${mensagem}</h2>

        <table border="1">
            <tr>
                <th>ID</th>
                <th>NOME</th>
                <th>CNPJ</th>
                <th>EMAIL</th>
                <th>TELEFONE</th>
                <th>ENDERECO</th>
                <th>CIDADE</th>
                <th>ESTADO</th>
                <th>CEP</th>
                <th>ALTERAR</th>
                <th>EXCLUIR</th>
            </tr>

            <c:forEach var="fornecedor" items="${listaFornecedor}">
                <tr>
                    <td>${fornecedor.id}</td>
                    <td>${fornecedor.nome}</td>
                    <td>${fornecedor.cnpj}</td>
                    <td>${fornecedor.email}</td>
                    <td>${fornecedor.telefone}</td>
                    <td>${fornecedor.endereco}</td>
                    <td>${fornecedor.cidade}</td>
                    <td>${fornecedor.estado}</td>
                    <td>${fornecedor.cep}</td>
                    <td>
                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/FornecedorControlador">
                            <input type="hidden" name="id" value="${fornecedor.id}"/>
                            <input type="hidden" name="nome" value="${fornecedor.nome}"/>
                            <input type="hidden" name="cnpj" value="${fornecedor.cnpj}"/>
                            <input type="hidden" name="email" value="${fornecedor.email}"/>
                            <input type="hidden" name="telefone" value="${fornecedor.telefone}"/>
                            <input type="hidden" name="endereco" value="${fornecedor.endereco}"/>
                            <input type="hidden" name="cidade" value="${fornecedor.cidade}"/>
                            <input type="hidden" name="estado" value="${fornecedor.estado}"/>
                            <input type="hidden" name="cep" value="${fornecedor.cep}"/>
                            <input type="hidden" name="opcao" value="confirmarAlterar"/>
                            <button type="submit">Alterar</button>
                        </form>
                    </td>
                    <td>
                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/FornecedorControlador">
                            <input type="hidden" name="id" value="${fornecedor.id}"/>
                            <input type="hidden" name="nome" value="${fornecedor.nome}"/>
                            <input type="hidden" name="cnpj" value="${fornecedor.cnpj}"/>
                            <input type="hidden" name="email" value="${fornecedor.email}"/>
                            <input type="hidden" name="telefone" value="${fornecedor.telefone}"/>
                            <input type="hidden" name="endereco" value="${fornecedor.endereco}"/>
                            <input type="hidden" name="cidade" value="${fornecedor.cidade}"/>
                            <input type="hidden" name="estado" value="${fornecedor.estado}"/>
                            <input type="hidden" name="cep" value="${fornecedor.cep}"/>
                            <input type="hidden" name="opcao" value="confirmarExcluir"/>
                            <button type="submit">Excluir</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </body>
</html>
