<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Cadastro Promoção</title>
    </head>
    <%@include file="menu.jsp" %>
    <body>
        <h1>Cadastro Promoção</h1>

        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/PromocaoControlador">
            <input type="hidden" name="opcao" value="${empty opcao ? 'cadastrar' : opcao}"/>
            <input type="hidden" name="id" value="${id}"/>

            <p><label>NOME: </label>
                <input type="text" required="" name="nome" value="${nome}" size="40">
            </p>

            <p><label>DESCRICAO: </label>
                <input type="text" required="" name="descricao" value="${descricao}" size="40">
            </p>

            <p><label>TIPO: </label>
                <select name="tipo">
                    <option value="percentual" ${tipo == 'percentual' ? 'selected' : ''}>percentual</option>
                    <option value="fixo" ${tipo == 'fixo' ? 'selected' : ''}>fixo</option>
                    <option value="compre_leve" ${tipo == 'compre_leve' ? 'selected' : ''}>compre_leve</option>
                </select>
            </p>

            <p><label>VALOR: </label>
                <input type="number" name="valor" value="${valor}" size="40" step="0.01">
            </p>

            <p><label>DATA INICIO: </label>
                <input type="date" name="dataInicio" value="${dataInicio}" size="40">
            </p>

            <p><label>DATA FIM: </label>
                <input type="date" name="dataFim" value="${dataFim}" size="40">
            </p>

            <input type="submit" value="Salvar" name="Salvar" style="float: left">
        </form>

        <form id="cadastroForm" name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/PromocaoControlador">
            <input type="submit" value="Cancelar" name="btnCancelar">
            <input type="hidden" name="opcao" value="cancelar">
        </form>

        <h2>${mensagem}</h2>

        <table border="1">
            <tr>
                <th>ID</th>
                <th>NOME</th>
                <th>DESCRICAO</th>
                <th>TIPO</th>
                <th>VALOR</th>
                <th>DATA INICIO</th>
                <th>DATA FIM</th>
                <th>ALTERAR</th>
                <th>EXCLUIR</th>
            </tr>

            <c:forEach var="promocao" items="${listaPromocao}">
                <tr>
                    <td>${promocao.id}</td>
                    <td>${promocao.nome}</td>
                    <td>${promocao.descricao}</td>
                    <td>${promocao.tipo}</td>
                    <td>${promocao.valor}</td>
                    <td>${promocao.dataInicio}</td>
                    <td>${promocao.dataFim}</td>
                    <td>
                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/PromocaoControlador">
                            <input type="hidden" name="id" value="${promocao.id}"/>
                            <input type="hidden" name="nome" value="${promocao.nome}"/>
                            <input type="hidden" name="descricao" value="${promocao.descricao}"/>
                            <input type="hidden" name="tipo" value="${promocao.tipo}"/>
                            <input type="hidden" name="valor" value="${promocao.valor}"/>
                            <input type="hidden" name="dataInicio" value="${promocao.dataInicio}"/>
                            <input type="hidden" name="dataFim" value="${promocao.dataFim}"/>
                            <input type="hidden" name="opcao" value="confirmarAlterar"/>
                            <button type="submit">Alterar</button>
                        </form>
                    </td>
                    <td>
                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/PromocaoControlador">
                            <input type="hidden" name="id" value="${promocao.id}"/>
                            <input type="hidden" name="nome" value="${promocao.nome}"/>
                            <input type="hidden" name="descricao" value="${promocao.descricao}"/>
                            <input type="hidden" name="tipo" value="${promocao.tipo}"/>
                            <input type="hidden" name="valor" value="${promocao.valor}"/>
                            <input type="hidden" name="dataInicio" value="${promocao.dataInicio}"/>
                            <input type="hidden" name="dataFim" value="${promocao.dataFim}"/>
                            <input type="hidden" name="opcao" value="confirmarExcluir"/>
                            <button type="submit">Excluir</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </body>
</html>
