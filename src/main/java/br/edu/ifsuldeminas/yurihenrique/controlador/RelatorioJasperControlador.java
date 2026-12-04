package br.edu.ifsuldeminas.yurihenrique.controlador;

import br.edu.ifsuldeminas.yurihenrique.modelo.dao.ConnectionFactory;
import br.edu.ifsuldeminas.yurihenrique.servico.WebConstante;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.sql.Connection;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.export.HtmlExporter;
import net.sf.jasperreports.engine.export.ooxml.JRXlsxExporter;
import net.sf.jasperreports.export.SimpleExporterInput;
import net.sf.jasperreports.export.SimpleHtmlExporterOutput;
import net.sf.jasperreports.export.SimpleOutputStreamExporterOutput;
import net.sf.jasperreports.export.SimpleXlsxReportConfiguration;

/** Abordagem 1: relatórios JasperReports (.jrxml em WEB-INF/relatorios) exportados em PDF, Excel ou HTML. */
@WebServlet(WebConstante.BASE_PATH + "/RelatorioJasperControlador")
public class RelatorioJasperControlador extends HttpServlet {

    private static final List<String> RELATORIOS = Arrays.asList(
            "vendas_periodo", "produtos_mais_vendidos", "posicao_estoque",
            "faturamento_categoria", "clientes_cidade");

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String nome = req.getParameter("relatorio");
        String formato = req.getParameter("formato") == null ? "pdf" : req.getParameter("formato");
        if (nome == null || !RELATORIOS.contains(nome)) {
            resp.sendError(400, "Relatório inválido");
            return;
        }
        Map<String, Object> params = new HashMap<>();
        String ini = req.getParameter("dataInicio");
        String fim = req.getParameter("dataFim");
        params.put("dataInicio", ini == null || ini.isEmpty() ? "1900-01-01" : ini);
        params.put("dataFim", fim == null || fim.isEmpty() ? "2999-12-31" : fim);

        try (InputStream jrxml = getServletContext().getResourceAsStream("/WEB-INF/relatorios/" + nome + ".jrxml");
             Connection con = ConnectionFactory.getInstance().getConnection()) {
            JasperReport rel = JasperCompileManager.compileReport(jrxml);
            JasperPrint print = JasperFillManager.fillReport(rel, params, con);
            OutputStream out = resp.getOutputStream();
            switch (formato) {
                case "xlsx": {
                    resp.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
                    resp.setHeader("Content-Disposition", "attachment; filename=" + nome + ".xlsx");
                    JRXlsxExporter exp = new JRXlsxExporter();
                    exp.setExporterInput(new SimpleExporterInput(print));
                    exp.setExporterOutput(new SimpleOutputStreamExporterOutput(out));
                    SimpleXlsxReportConfiguration cfg = new SimpleXlsxReportConfiguration();
                    cfg.setDetectCellType(true);
                    cfg.setRemoveEmptySpaceBetweenRows(true);
                    exp.setConfiguration(cfg);
                    exp.exportReport();
                    break;
                }
                case "html": {
                    resp.setContentType("text/html;charset=UTF-8");
                    HtmlExporter exp = new HtmlExporter();
                    exp.setExporterInput(new SimpleExporterInput(print));
                    exp.setExporterOutput(new SimpleHtmlExporterOutput(out));
                    exp.exportReport();
                    break;
                }
                default:
                    resp.setContentType("application/pdf");
                    resp.setHeader("Content-Disposition", "inline; filename=" + nome + ".pdf");
                    JasperExportManager.exportReportToPdfStream(print, out);
            }
            out.flush();
        } catch (Exception e) {
            throw new ServletException("Erro ao gerar relatório " + nome + ": " + e.getMessage(), e);
        }
    }
}
