package br.edu.ifsuldeminas.yurihenrique.controlador;

import br.edu.ifsuldeminas.yurihenrique.modelo.dao.ConnectionFactory;
import br.edu.ifsuldeminas.yurihenrique.servico.WebConstante;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

/** Abordagem 3: planilhas Excel geradas com Apache POI (cabeçalho, filtro, painel congelado, fórmulas de total). */
@WebServlet(WebConstante.BASE_PATH + "/RelatorioExcelControlador")
public class RelatorioExcelControlador extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String r = req.getParameter("relatorio");
        if (r == null) r = "";
        try (Workbook wb = new XSSFWorkbook(); Connection con = ConnectionFactory.getInstance().getConnection()) {
            Estilos e = new Estilos(wb);
            String titulo;
            switch (r) {
                case "margem_lucro":
                    titulo = "Margem de Lucro por Produto";
                    aba(wb, e, con, "Margem", titulo,
                        "SELECT p.nome AS Produto, p.precoCusto AS \"Custo (R$)\", p.preco AS \"Venda (R$)\", "
                      + "ROUND((p.preco-p.precoCusto)/NULLIF(p.preco,0)*100,2) AS \"Margem (%)\" FROM produto p ORDER BY 4",
                        3, 20.0, new int[]{});
                    break;
                case "compras_fornecedor":
                    titulo = "Compras por Fornecedor";
                    aba(wb, e, con, "Compras", titulo,
                        "SELECT f.nome AS Fornecedor, COUNT(DISTINCT i.entradaId) AS Entradas, SUM(i.quantidade) AS Quantidade, "
                      + "SUM(i.subtotal) AS \"Total (R$)\" FROM itensentradaestoque i JOIN produto p ON p.idProduto=i.produtoId "
                      + "JOIN fornecedores f ON f.id=p.fornecedorId GROUP BY f.nome ORDER BY 4 DESC",
                        -1, 0, new int[]{2, 3});
                    break;
                case "promocoes":
                    titulo = "Vigência das Promoções";
                    aba(wb, e, con, "Promoções", titulo,
                        "SELECT pr.nome AS Promocao, pr.tipo AS Tipo, pr.valor AS Valor, pr.dataInicio AS Inicio, pr.dataFim AS Fim, "
                      + "COUNT(pp.id) AS Produtos, CASE WHEN CURRENT_DATE BETWEEN pr.dataInicio AND pr.dataFim THEN 'VIGENTE' "
                      + "WHEN CURRENT_DATE < pr.dataInicio THEN 'FUTURA' ELSE 'ENCERRADA' END AS Situacao "
                      + "FROM promocoes pr LEFT JOIN produtospromocao pp ON pp.promocaoId=pr.id GROUP BY pr.id ORDER BY pr.dataInicio",
                        -1, 0, new int[]{});
                    break;
                case "folha_pagamento":
                    titulo = "Folha de Pagamento";
                    aba(wb, e, con, "Por cargo", titulo + " por Cargo",
                        "SELECT cargo AS Cargo, COUNT(*) AS Funcionarios, SUM(salario) AS \"Total (R$)\", ROUND(AVG(salario),2) AS \"Media (R$)\" "
                      + "FROM funcionarios GROUP BY cargo ORDER BY 3 DESC", -1, 0, new int[]{1, 2});
                    aba(wb, e, con, "Funcionários", titulo + " - Detalhe",
                        "SELECT nome AS Nome, cargo AS Cargo, dataAdmissao AS Admissao, salario AS \"Salario (R$)\" FROM funcionarios ORDER BY cargo, nome",
                        -1, 0, new int[]{3});
                    break;
                case "valor_estoque":
                    titulo = "Valor do Estoque por Categoria";
                    aba(wb, e, con, "Estoque", titulo,
                        "SELECT c.nome AS Categoria, SUM(e.quantidadeTotal) AS Quantidade, ROUND(SUM(e.quantidadeTotal*p.precoCusto),2) AS \"Valor custo (R$)\", "
                      + "ROUND(SUM(e.quantidadeTotal*p.preco),2) AS \"Valor venda (R$)\" FROM estoque e JOIN produto p ON p.idProduto=e.produtoId "
                      + "JOIN categoria c ON c.id=p.categoriaId GROUP BY c.nome ORDER BY 3 DESC", -1, 0, new int[]{1, 2, 3});
                    break;
                default:
                    resp.sendError(400, "Relatório inválido");
                    return;
            }
            resp.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            resp.setHeader("Content-Disposition", "attachment; filename=" + r + ".xlsx");
            wb.write(resp.getOutputStream());
        } catch (Exception ex) {
            throw new ServletException("Erro ao gerar planilha: " + ex.getMessage(), ex);
        }
    }

    /** Cria uma aba: título, cabeçalho, dados, linha de totais (colunas em somar) e destaque em vermelho
     *  para valores da coluna colAlerta menores que limite. */
    private void aba(Workbook wb, Estilos e, Connection con, String nomeAba, String titulo, String sql,
                     int colAlerta, double limite, int[] somar) throws Exception {
        Sheet s = wb.createSheet(nomeAba);
        Row t = s.createRow(0);
        Cell tc = t.createCell(0);
        tc.setCellValue("Supermercado - " + titulo);
        tc.setCellStyle(e.titulo);
        try (PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            ResultSetMetaData md = rs.getMetaData();
            int n = md.getColumnCount();
            s.addMergedRegion(new CellRangeAddress(0, 0, 0, n - 1));
            Row h = s.createRow(2);
            for (int i = 0; i < n; i++) {
                Cell c = h.createCell(i);
                c.setCellValue(md.getColumnLabel(i + 1));
                c.setCellStyle(e.cabecalho);
            }
            int linha = 3;
            while (rs.next()) {
                Row r = s.createRow(linha++);
                for (int i = 0; i < n; i++) {
                    Object v = rs.getObject(i + 1);
                    Cell c = r.createCell(i);
                    if (v instanceof Number) {
                        double d = ((Number) v).doubleValue();
                        c.setCellValue(d);
                        c.setCellStyle(i == colAlerta && d < limite ? e.alerta : e.numero);
                    } else {
                        c.setCellValue(v == null ? "" : v.toString());
                        c.setCellStyle(e.texto);
                    }
                }
            }
            if (somar.length > 0 && linha > 3) {
                Row tot = s.createRow(linha);
                Cell l = tot.createCell(0);
                l.setCellValue("TOTAL");
                l.setCellStyle(e.cabecalho);
                for (int col : somar) {
                    String letra = org.apache.poi.ss.util.CellReference.convertNumToColString(col);
                    Cell c = tot.createCell(col);
                    c.setCellFormula("SUM(" + letra + "4:" + letra + linha + ")");
                    c.setCellStyle(e.total);
                }
            }
            s.setAutoFilter(new CellRangeAddress(2, Math.max(2, linha - 1), 0, n - 1));
            s.createFreezePane(0, 3);
            for (int i = 0; i < n; i++) {
                s.autoSizeColumn(i);
                s.setColumnWidth(i, Math.max(s.getColumnWidth(i) + 512, 3500));
            }
        }
    }

    private static class Estilos {
        CellStyle titulo, cabecalho, texto, numero, alerta, total;
        Estilos(Workbook wb) {
            DataFormat df = wb.createDataFormat();
            Font ft = wb.createFont(); ft.setBold(true); ft.setFontHeightInPoints((short) 14);
            titulo = wb.createCellStyle(); titulo.setFont(ft);
            Font fb = wb.createFont(); fb.setBold(true); fb.setColor(IndexedColors.WHITE.getIndex());
            cabecalho = wb.createCellStyle(); cabecalho.setFont(fb);
            cabecalho.setFillForegroundColor(IndexedColors.ROYAL_BLUE.getIndex());
            cabecalho.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            texto = wb.createCellStyle(); texto.setBorderBottom(BorderStyle.THIN);
            numero = wb.createCellStyle(); numero.cloneStyleFrom(texto); numero.setDataFormat(df.getFormat("#,##0.00"));
            Font fr = wb.createFont(); fr.setBold(true); fr.setColor(IndexedColors.RED.getIndex());
            alerta = wb.createCellStyle(); alerta.cloneStyleFrom(numero); alerta.setFont(fr);
            Font fT = wb.createFont(); fT.setBold(true);
            total = wb.createCellStyle(); total.cloneStyleFrom(numero); total.setFont(fT);
        }
    }
}
