# Deploy — Sistema **Supermercado** (versão **supermercado_atualizado_v7**)

Projeto correto = conteúdo de **`/home/isa/Downloads/supermercado_atualizado_v7.zip`**, extraído para
**`/home/isa/Downloads/supermercado_atualizado_v7/yurihenrique`** (também está inteiro dentro do `.zip`).
Maven **WAR** `br.edu.ifsuldeminas.yurihenrique`, `Supermercado.war`, **Jakarta EE 10** (sem `javax.*`),
**Servlet 6.0**, JSP + **JSTL**, **JDBC**, `ConnectionFactory`. **Java 17 + Tomcat 10.1** + **MySQL remoto**.

> **`supermercado_atualizado_v7.zip` NÃO é um banco de dados.** É um **projeto** + **dump**. O banco é
> **`banco_supermercado_completo.sql`** (dentro do zip). Você ainda precisa de um **servidor MySQL remoto**.

---

## 1. Este projeto v7 JÁ tem (não é o projeto antigo!)
- **Login/autenticação** com **BCrypt** (`org.mindrot.jbcrypt`), **`usuario`** + `UsuarioDAO`, `LoginControlador`, `AuthFilter`.
  Login `login.jsp`, cadastro `CadastroUsuario`, recuperação `esqueciSenha`/`redefinirSenha`, **logout** (GET `LoginControlador`; menu **LOGOUT**).
- **Relatórios**: **JasperReports 6.21.3** (`.jrxml`, `RelatorioJasperControlador`, **PDF/XLSX/HTML**) + **Apache POI `poi-ooxml` 5.2.5**
  (`RelatorioExcelControlador`, **XLSX**); `Relatorios.jsp`; `WEB-INF/relatorios/*`; `RELATORIOS_LEIAME.md`. **Exige login.**
- **`DashboardControlador`**, **17 controllers**, **`marca` opcional**, `ProdutoDAO` lê/grava `descricao`/`precoCusto`, UTF-8. 
- **Credenciais de teste (item 20): `admin` / `admin123`.** Ver §3. Conta não pessoal; **não** é senha particular.

---

## 2. O que foi ajustado p/ nuvem (código preservado)
- **Java 17** (era `<source>11</source>`; agora `<release>17</release>`, `maven-compiler-plugin 3.13.0`).
- JSTL: api `compile` + **impl `org.glassfish.web:jakarta.servlet.jsp.jstl:3.0.1`** (Tomcat não fornece JSTL). `jakarta.servlet-api:6.0.0` **provided** (não empacotado). 
- **Removido `maven-antrun-plugin`** que copiava WAR p/ `C:\glassfish7\...\autodeploy`. `cargo` (GlassFish7) inativo. **Sem `javax.*`.** (Não há JAX-RS neste projeto.)
- **`ConnectionFactory`**: `DB_URL`/`DB_USER`/`DB_PASSWORD` (+`DB_DRIVER`) por env/prop; **fallback local original** só se não informado
  (`localhost:3307`, `supermercado_isa_yuri`, `root`, `serverTimezone=America/Sao_Paulo`, `useSSL=false&allowPublicKeyRetrieval=true&useUnicode=true&characterEncoding=UTF-8`).
  **Nada de `localhost` na versão publicada.** Original salvo em `/tmp/opencode/backup-v7/ConnectionFactory.original.java`. *(Senha local original não repetida.)*

---

## 3. Banco remoto MySQL
**Banco:** `supermercado_isa_yuri` (o `.zip` **não** é o banco; `supermercado_atualizado_v7` **não** é o nome do banco).
1. Provisionar **MySQL 8** remoto; criar banco + **usuário não pessoal**; `GRANT`; **acesso remoto/firewall**; **SSL** conforme provedor. **Sem `localhost`.**
2. Importar **`banco_supermercado_completo.sql`**. ⚠️ **Ele contém `DROP DATABASE IF EXISTS supermercado_isa_yuri` + `CREATE DATABASE`** — cuidado com o destino;
   em MySQL gerenciado, criar banco antes e importar; pode restringir `DROP/CREATE DATABASE`. 
3. **`banco_supermercado_completo.sql`** na cópia extraída **semeia `admin` com BCrypt válido** (original no zip tinha `123`, não BCrypt; `senhaConfere` exige `$2a$`); **admin123**.
   **`corrigir_usuario_admin.sql`** (reforço) → reinsere `admin` BCrypt; **admin123**. 
   `script_usuario.sql` só cria `usuario` se faltar. `senhaConfere` exige `hashSalvo` **`$2a$`** senão `false`.
4. `DB_URL`, `DB_USER`, `DB_PASSWORD`. ex. `jdbc:mysql://HOST:3306/supermercado_isa_yuri?useSSL=true&serverTimezone=America/Sao_Paulo`
   Azure MySQL: `...@<server>.mysql.database.azure.com:3306/...?useSSL=true&sslMode=REQUIRED&serverTimezone=America/Sao_Paulo`. Sem SSL se provedor não suportar. **MySQL**, não PostgreSQL.
   `RELATORIOS_LEIAME`: datas no banco como texto `aaaa-mm-dd`; filtro de período depende disso.

---

## 4. Caminho A — Azure portal (você; sem `az`, sem me passar credenciais)
1. **App Service**: grupo recursos; nome único; **Publicar=Código**; **Java 17 + Tomcat 10.1** (confirmar; senão compatível/outro provedor); plano (**F1** limites; sem garantia). 
2. Build local `mvn clean package -DskipTests`. **Publicar `target/Supermercado.war`** (Deployment Center/GitHub, ZIP/WAR, etc.). Contexto `/Supermercado` (ou `ROOT.war`).
3. **App settings**: `DB_URL`,`DB_USER`,`DB_PASSWORD`. **Salvar + Reiniciar**. (Sem conta aqui; nada publicado.) 
4. `https://<app>.azurewebsites.net/Supermercado/`; **checklist**; **GSA**.

---

## 5. Checklist
- [ ] Home + **login `admin`/`admin123`** + **logout**. - [ ] `CadastroUsuario`; `esqueciSenha`/`redefinirSenha` (e-mail precisa SMTP; link também exibido). 
- [ ] **CRUD** + **alterações persistidas** + **exclusões**. - [ ] **JSTL**. - [ ] **banco remoto** consultar+gravar. - [ ] dados persistem ao sair/entrar. 
- [ ] **Relatórios**: JasperReports **PDF/XLSX/HTML** (5) + Excel POI (5) + **Dashboard**. 
- [ ] **todas as 17 funcionalidades** (Categoria, Cliente, Fornecedor, Funcionário, Marca, Promoção, UnidadeMedida, Produto, ProdutosPromoção, Venda, ItensVenda, Estoque, ItensEntradaEstoque, Login, Dashboard, RelatóriosJasper, RelatóriosExcel).

## 6. Pontos honestos
- `GenericoDAO.save` **relança `RuntimeException` em `SQLException`** (antes `void` + engolia → sucesso falso); `buscarTodos` **relança** (antes lista vazia); `buscarPorId` ainda devolve `null`. *(corrigido)*
- `banco_supermercado_completo.sql` **já semeia `admin` com BCrypt válido** (corrigido; antes `123`); `corrigir_usuario_admin.sql` reforça.
- **Logout `doGet`** invalida + encaminha `/login.jsp`; menu LOGOUT = GET. 
- `glassfish-web.xml`/`beans.xml`/`persistence.xml` ignorados no Tomcat. `EmailServico` **agora envia e-mail real** se `MAIL_HOST`/`MAIL_PORT`/`MAIL_USER`/`MAIL_PASSWORD`/`MAIL_FROM` (Jakarta Mail); **sem SMTP retorna `false` + nada enviado**, link exibido + token no banco; `redefinirSenha` usa token + `token_expiracao`. *(antes era stub que só imprimia e dizia "enviado")* 
- `Home`/`index`/`menu`/`login`/`CadastroUsuario`/`esqueciSenha`/`redefinirSenha`/`LoginControlador`/`public`/static são públicos; **resto + relatórios exigem login.** 

## 7. Entrega
18. nomes ______/______ · 19. URL ______ · 20. `admin`/`admin123` (teste; **após `corrigir_usuario_admin.sql`**) · 21. **MySQL** · 22. **Azure App Service** · 23. provedor ______
