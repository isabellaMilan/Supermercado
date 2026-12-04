package br.edu.ifsuldeminas.yurihenrique.controlador;

import br.edu.ifsuldeminas.yurihenrique.modelo.dao.PromocaoDAO;
import br.edu.ifsuldeminas.yurihenrique.modelo.entidade.Promocao;
import br.edu.ifsuldeminas.yurihenrique.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(WebConstante.BASE_PATH + "/PromocaoControlador")
public class PromocaoControlador extends HttpServlet {

    String id = "", nome = "", descricao = "", tipo = "", valor = "", dataInicio = "", dataFim = "";
    Promocao objPromocao;
    PromocaoDAO objPromocaoDAO;

    @Override
    public void init() throws ServletException {
        objPromocao = new Promocao();
        objPromocaoDAO = new PromocaoDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String opcao = valorParametro(request, "opcao");
            if (opcao == null || opcao.isEmpty()) { opcao = "abrir"; }
            id = valorParametro(request, "id");
            nome = valorParametro(request, "nome");
            descricao = valorParametro(request, "descricao");
            tipo = valorParametro(request, "tipo");
            valor = valorParametro(request, "valor");
            dataInicio = valorParametro(request, "dataInicio");
            dataFim = valorParametro(request, "dataFim");

            switch (opcao) {
                case "abrir":
                    encaminharPagina(request, response);
                    break;
                case "cadastrar":
                    cadastrar(request, response);
                    break;
                case "confirmarAlterar":
                    confirmarAlterar(request, response);
                    break;
                case "executarAlterar":
                    executarAlterar(request, response);
                    break;
                case "cancelar":
                    cancelar(request, response);
                    break;
                case "confirmarExcluir":
                    confirmarExcluir(request, response);
                    break;
                case "executarExcluir":
                    executarExcluir(request, response);
                    break;
                default:
                    throw new IllegalArgumentException("Opção Inválida: " + opcao);
            }
        } catch (Exception ex) {
            request.setAttribute("mensagem", "Erro: " + ex.getMessage());
            encaminharPagina(request, response);
        }
    }

    private double converterValor(String valor) {
        if (valor == null || valor.trim().isEmpty()) {
            return 0.0;
        }
        return Double.parseDouble(valor.replace(",", "."));
    }

    protected void cadastrar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objPromocao.setNome(nome);
        objPromocao.setDescricao(descricao);
        objPromocao.setTipo(tipo);
        objPromocao.setValor(converterValor(valor));
        objPromocao.setDataInicio(dataInicio);
        objPromocao.setDataFim(dataFim);
        objPromocaoDAO.salvar(objPromocao);
        request.setAttribute("mensagem", "Promoção cadastrada com sucesso!");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Promocao> lista = objPromocaoDAO.buscarTodosPromocao();
        request.setAttribute("listaPromocao", lista);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastroPromocao.jsp");
        dispatcher.forward(request, response);
    }

    protected void confirmarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("id", id);
        request.setAttribute("nome", nome);
        request.setAttribute("descricao", descricao);
        request.setAttribute("tipo", tipo);
        request.setAttribute("valor", valor);
        request.setAttribute("dataInicio", dataInicio);
        request.setAttribute("dataFim", dataFim);
        request.setAttribute("mensagem", "Altere os dados e clique em salvar.");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objPromocao.setId(Integer.parseInt(id));
        objPromocao.setNome(nome);
        objPromocao.setDescricao(descricao);
        objPromocao.setTipo(tipo);
        objPromocao.setValor(converterValor(valor));
        objPromocao.setDataInicio(dataInicio);
        objPromocao.setDataFim(dataFim);
        objPromocaoDAO.alterar(objPromocao);
        request.setAttribute("mensagem", "Promoção alterada com sucesso!");
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("opcao", "cadastrar");
        req.setAttribute("id", "0");
        req.setAttribute("nome", "");
        req.setAttribute("descricao", "");
        req.setAttribute("tipo", "");
        req.setAttribute("valor", "");
        req.setAttribute("dataInicio", "");
        req.setAttribute("dataFim", "");
        req.setAttribute("mensagem", "Operação cancelada");
        encaminharPagina(req, resp);
    }

    protected void confirmarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("id", id);
        request.setAttribute("nome", nome);
        request.setAttribute("descricao", descricao);
        request.setAttribute("tipo", tipo);
        request.setAttribute("valor", valor);
        request.setAttribute("dataInicio", dataInicio);
        request.setAttribute("dataFim", dataFim);
        request.setAttribute("mensagem", "Confirme a exclusão.");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objPromocao.setId(Integer.parseInt(id));
        objPromocaoDAO.excluir(objPromocao);
        request.setAttribute("mensagem", "Promoção excluída com sucesso!");
        encaminharPagina(request, response);
    }

    private String valorParametro(HttpServletRequest request, String nomeParametro) {
        String valor = request.getParameter(nomeParametro);
        return valor == null ? "" : valor;
    }

}
