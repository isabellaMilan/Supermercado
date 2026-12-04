/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.yurihenrique.controlador;

import br.edu.ifsuldeminas.yurihenrique.modelo.dao.CategoriaDAO;
import br.edu.ifsuldeminas.yurihenrique.modelo.dao.FornecedorDAO;
import br.edu.ifsuldeminas.yurihenrique.modelo.dao.MarcaDAO;
import br.edu.ifsuldeminas.yurihenrique.modelo.dao.ProdutoDAO;
import br.edu.ifsuldeminas.yurihenrique.modelo.dao.UnidadeMedidaDAO;
import br.edu.ifsuldeminas.yurihenrique.modelo.entidade.Categoria;
import br.edu.ifsuldeminas.yurihenrique.modelo.entidade.Fornecedor;
import br.edu.ifsuldeminas.yurihenrique.modelo.entidade.Marca;
import br.edu.ifsuldeminas.yurihenrique.modelo.entidade.Produto;
import br.edu.ifsuldeminas.yurihenrique.modelo.entidade.UnidadeMedida;
import br.edu.ifsuldeminas.yurihenrique.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 *  
 * @author 12429885646
 */
@WebServlet(WebConstante.BASE_PATH+"/ProdutoControlador")
public class ProdutoControlador extends HttpServlet{
    
    private Produto objProduto;
    private ProdutoDAO objProdutoDao;
    private Categoria objCategoria;
    private CategoriaDAO objCategoriaDao;
    private Marca objMarca;
    private MarcaDAO objMarcaDao;
    private UnidadeMedida objUnidadeMedida;
    private UnidadeMedidaDAO objUnidadeMedidaDao;
    private Fornecedor objFornecedor;
    private FornecedorDAO objFornecedorDao;
    String idProduto="",nomeProduto="",precoProduto="",precoCustoProduto="",descricaoProduto="",categoriaProduto="",marcaProduto="", unidadeMedidaProduto="", fornecedorProduto="";
    

    @Override
    public void init() throws ServletException {
        objCategoria = new Categoria();
        objCategoriaDao = new CategoriaDAO();
        objMarca = new Marca();
        objMarcaDao = new MarcaDAO();
        objUnidadeMedida = new UnidadeMedida();
        objUnidadeMedidaDao = new UnidadeMedidaDAO();
        objFornecedor = new Fornecedor();
        objFornecedorDao = new FornecedorDAO();
        objProdutoDao = new ProdutoDAO();
        objProduto = new Produto();
        
        objProduto.setCategoria(new Categoria());
        objProduto.setMarca(new Marca());
        objProduto.setFornecedor(new Fornecedor());
        objProduto.setUnidadeMedida(new UnidadeMedida());
    }
    
    

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try{
            String opcao = request.getParameter("opcao");
            if(opcao==null || opcao.isEmpty()){
            opcao = "abrir";
            }
            idProduto=request.getParameter("idProduto");
            nomeProduto=request.getParameter("nomeProduto");
            precoProduto=request.getParameter("precoProduto");
            precoCustoProduto=request.getParameter("precoCustoProduto");
            descricaoProduto=request.getParameter("descricaoProduto");
            categoriaProduto=request.getParameter("categoriaProduto");
            marcaProduto=request.getParameter("marcaProduto");
            unidadeMedidaProduto=request.getParameter("unidadeMedidaProduto");
            fornecedorProduto=request.getParameter("fornecedorProduto");
           
            switch(opcao){
                case "abrir": encaminharPagina(request, response);
                    break;
                case "cadastrar": cadastrar(request,response);
                    break;
                case "confirmarAlterar": confirmarAlterar(request,response);
                    break;
                case "executarAlterar": executarAlterar(request,response);
                    break;
                case "cancelar": cancelar(request,response);
                    break;
                case "confirmarExcluir": confirmarExcluir(request,response);
                    break;
                case "executarExcluir": executarExcluir(request,response);
                    break;
                default:
                    throw new IllegalArgumentException("Opção inválida: "+opcao);
            }
        }catch(NumberFormatException ex){ //lida com erros de conversão de tipo numérico
            response.getWriter().println("Erro: "+ex.getMessage());
            
        }catch(IllegalArgumentException ex){
            response.getWriter().println("Erro: "+ex.getMessage()); //lida com erros de parâmetros inválidos
        }
        
    }
    
     protected void cadastrar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
         objProduto.setNome(nomeProduto);
         objProduto.setPreco(Double.valueOf(precoProduto));
         objProduto.setPrecoCusto(precoCustoProduto == null || precoCustoProduto.trim().isEmpty() ? 0.0 : Double.valueOf(precoCustoProduto));
         objProduto.setDescricao(descricaoProduto);
         objProduto.getCategoria().setId(Integer.valueOf(categoriaProduto));
         objProduto.setMarca(criarMarcaOpcional(marcaProduto));
         objProduto.getUnidadeMedida().setId(Integer.valueOf(unidadeMedidaProduto));
         objProduto.getFornecedor().setId(Integer.valueOf(fornecedorProduto));
         objProdutoDao.salvar(objProduto);
         request.setAttribute("mensagem", "Produto cadastrado com sucesso!");
         encaminharPagina(request, response);
     }
    
     protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
         if (request.getAttribute("opcao")==null){
             request.setAttribute("opcao", "cadastrar");
         }
         List<Categoria> listaCategoria = objCategoriaDao.buscarTodosCategoria();
         request.setAttribute("listaCategoria",listaCategoria);
         
         List<Marca> listaMarca = objMarcaDao.buscarTodosMarca();
         request.setAttribute("listaMarca",listaMarca);
         
         List<UnidadeMedida> listaUnidadeMedida = objUnidadeMedidaDao.buscarTodosUnidadeMedida();
         request.setAttribute("listaUnidadeMedida",listaUnidadeMedida);
         
         List<Fornecedor> listaFornecedor = objFornecedorDao.buscarTodosFornecedor();
         request.setAttribute("listaFornecedor",listaFornecedor);
         
         List<Produto> listaProduto = objProdutoDao.buscarTodosProdutos();
         request.setAttribute("listaProduto",listaProduto);
         RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastroProduto.jsp");
         dispatcher.forward(request, response);
     }
     
      protected void confirmarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
          request.setAttribute("opcao", "executarAlterar");
          request.setAttribute("idProduto", idProduto);
          request.setAttribute("nomeProduto", nomeProduto);
          request.setAttribute("precoProduto", precoProduto);
          request.setAttribute("precoCustoProduto", precoCustoProduto);
          request.setAttribute("descricaoProduto", descricaoProduto);
          request.setAttribute("categoriaProduto", categoriaProduto);
          request.setAttribute("marcaProduto", marcaProduto);
          request.setAttribute("unidadeMedidaProduto", unidadeMedidaProduto);
          request.setAttribute("fornecedorProduto", fornecedorProduto);
          request.setAttribute("mensagem", "Edite os dados e e clique no botão Salvar");
            encaminharPagina(request, response);
      }
      
      protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
          objProduto.setIdProduto(Integer.valueOf(idProduto));
          objProduto.setNome(nomeProduto);
          objProduto.setPreco(Double.valueOf(precoProduto));
          objProduto.setPrecoCusto(precoCustoProduto == null || precoCustoProduto.trim().isEmpty() ? 0.0 : Double.valueOf(precoCustoProduto));
          objProduto.setDescricao(descricaoProduto);
          objProduto.getCategoria().setId(Integer.valueOf(categoriaProduto));
          objProduto.setMarca(criarMarcaOpcional(marcaProduto));
          objProduto.getUnidadeMedida().setId(Integer.valueOf(unidadeMedidaProduto));
          objProduto.getFornecedor().setId(Integer.valueOf(fornecedorProduto));
          objProdutoDao.alterar(objProduto);
          request.setAttribute("mensagem", "Produto alterado com sucesso!");
          encaminharPagina(request, response);
      }
      
      protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
           request.setAttribute("opcao", "cadastrar");
           request.setAttribute("idProduto", "0");
           request.setAttribute("nomeProduto", "");
           request.setAttribute("precoProduto", "");
           request.setAttribute("precoCustoProduto", "");
           request.setAttribute("descricaoProduto", "");
           request.setAttribute("categoriaProduto", "0");
           request.setAttribute("marcaProduto", "0");
           request.setAttribute("unidadeMedidaProduto", "0");
           request.setAttribute("fornecedorProduto", "0");
           encaminharPagina(request, response);
      }
      
       protected void confirmarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
          request.setAttribute("opcao", "executarExcluir");
          request.setAttribute("idProduto", idProduto);
          request.setAttribute("nomeProduto", nomeProduto);
          request.setAttribute("precoProduto", precoProduto);
          request.setAttribute("precoCustoProduto", precoCustoProduto);
          request.setAttribute("descricaoProduto", descricaoProduto);
          request.setAttribute("categoriaProduto", categoriaProduto);
          request.setAttribute("marcaProduto", marcaProduto);
          request.setAttribute("unidadeMedidaProduto", unidadeMedidaProduto);
          request.setAttribute("fornecedorProduto", fornecedorProduto);
          request.setAttribute("mensagem", "Clique no botão Salvar para excluir");
            encaminharPagina(request, response);
      }
      
      protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
          objProduto.setIdProduto(Integer.valueOf(idProduto));
          objProdutoDao.excluir(objProduto);
          request.setAttribute("mensagem", "Produto excluído com sucesso!");
          encaminharPagina(request, response);
      }

    private Marca criarMarcaOpcional(String idMarca) {
        if (idMarca == null || idMarca.trim().isEmpty() || "0".equals(idMarca.trim())) {
            return null;
        }
        Marca marca = new Marca();
        marca.setId(Integer.valueOf(idMarca));
        return marca;
    }
}
