# Relatórios do Supermercado – Organização de dados para decisão

Acesso: menu **RELATÓRIOS** ou card "Central de Relatórios" na página inicial (exige login).

## Abordagem 1 – JasperReports (PDF, Excel e HTML)
Modelos `.jrxml` em `src/main/webapp/WEB-INF/relatorios/`, gerados por `RelatorioJasperControlador`.
Dependência: `net.sf.jasperreports:jasperreports:6.21.3` (pom.xml). O conector MySQL já estava no pom.

| # | Relatório | Propósito | Decisão que apoia |
|---|-----------|-----------|-------------------|
| 1 | Vendas por período | Vendas entre duas datas + total geral | Comparar meses, avaliar campanhas, metas |
| 2 | Produtos mais vendidos | Quantidade e faturamento por produto | Destaque na gôndola, compras, curva ABC |
| 3 | Posição de estoque | Saldo, mínimo, sugestão de compra, REPOR/OK | Quando e quanto comprar, evitar ruptura |
| 4 | Faturamento por categoria | Receita de cada categoria | Onde investir espaço e promoções |
| 5 | Clientes por cidade | Compras e valor gasto por cliente/cidade | Fidelização, entrega, marketing regional |

## Abordagem 3 – Planilhas Excel com Apache POI
Gerados por `RelatorioExcelControlador` (dependência `org.apache.poi:poi-ooxml:5.2.5`).
Cada planilha tem título, cabeçalho colorido, filtro automático, cabeçalho congelado e linha TOTAL com fórmula `SUM`.

| # | Relatório | Propósito | Decisão que apoia |
|---|-----------|-----------|-------------------|
| 6 | Margem de lucro | Custo, venda e margem %; abaixo de 20% em vermelho | Reajuste de preço, renegociar custo |
| 7 | Compras por fornecedor | Entradas, quantidade e valor comprado | Concentração de compras, negociação |
| 8 | Vigência das promoções | VIGENTE / FUTURA / ENCERRADA e nº de produtos | Planejar e encerrar campanhas |
| 9 | Folha de pagamento | Aba por cargo + aba por funcionário | Custo de pessoal, contratações |
| 10 | Valor do estoque | Capital parado a custo e a preço de venda | Reduzir estoque parado, fluxo de caixa |

## Arquivos adicionados/alterados
- `controlador/RelatorioJasperControlador.java` (novo)
- `controlador/RelatorioExcelControlador.java` (novo)
- `WEB-INF/relatorios/*.jrxml` (5 novos)
- `Relatorios.jsp` (novo), `menu.jsp` (item RELATÓRIOS), `index.jsp` (card Relatórios), `pom.xml` (2 dependências)

## Como testar
1. Rode `banco_supermercado_completo.sql` (dados de exemplo) no MySQL.
2. No NetBeans: *Clean and Build* (baixa as bibliotecas), depois *Run*.
3. Entre com admin / admin123, abra RELATÓRIOS e gere cada um.
4. Datas no banco estão como texto `aaaa-mm-dd`; o filtro de período depende desse formato.

## Melhorias sugeridas (manuais)
- Abrir os `.jrxml` no Jaspersoft Studio para incluir gráficos (barras em Vendas, pizza em Categoria).
- Compilar os `.jrxml` para `.jasper` uma vez e carregar o compilado (mais rápido).
- Adicionar filtros (categoria, cidade) passando novos `$P{}` como em Vendas por período.
