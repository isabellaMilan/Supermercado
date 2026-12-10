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
2. Importar **`banco_supermercado_completo_remoto.sql`** (criar o banco antes; ele não tem `DROP/CREATE DATABASE`).
   ⚠️ **Não** usar o `database.sql` solto em `Downloads/` (dump antigo: não tem a tabela `usuario` → login não existe;
   e traz `DROP/CREATE DATABASE`). O completo é só para recriar local do zero (derruba o banco). 
   (Corrigido em 10/dez/2026: fragmento órfão `CHARACTER SET...` no início do `_remoto.sql` — sem ele o import parava no 1º erro.)
3. **`banco_supermercado_completo.sql`** na cópia extraída **semeia `admin` com BCrypt válido** (original no zip tinha `123`, não BCrypt; `senhaConfere` exige `$2a$`); **admin123**.
   **`corrigir_usuario_admin.sql`** (reforço) → reinsere `admin` BCrypt; **admin123**. 
   `script_usuario.sql` só cria `usuario` se faltar. `senhaConfere` exige `hashSalvo` **`$2a$`** senão `false`.
4. `DB_URL`, `DB_USER`, `DB_PASSWORD`. ex. `jdbc:mysql://HOST:3306/supermercado_isa_yuri?useSSL=true&serverTimezone=America/Sao_Paulo`
   Azure MySQL: `...@<server>.mysql.database.azure.com:3306/...?useSSL=true&sslMode=REQUIRED&serverTimezone=America/Sao_Paulo`. Sem SSL se provedor não suportar. **MySQL**, não PostgreSQL.
   `RELATORIOS_LEIAME`: datas no banco como texto `aaaa-mm-dd`; filtro de período depende disso.

---

## 4. Caminho A — Azure App Service JÁ criado: subir o WAR por OneDeploy (NÃO por Local Git)

App já existente: **`supermercado-c7bgfydchyghe8h2`** (Brazil South). URL pública completa (com a
região no host; sem `.brazilsouth-01` o DNS não resolve):
`https://supermercado-c7bgfydchyghe8h2.brazilsouth-01.azurewebsites.net/`

> **Erro que causava o 404:** `git push azure` (Local Git) envia o **código-fonte** para
> `/home/site/wwwroot/`. O Tomcat do Azure procura `app.war`/`*.war` **em `wwwroot/`** e ignora
> `target/Supermercado.war` → sobe a página padrão "Microsoft Azure App Service - Welcome / 404".
> O WAR em si está bom (testado em Tomcat 10.1.49 + Java 17: `/` 200, login e CRUD OK).
> **Não** usar Local Git, arrastar o WAR para `wwwroot/` pelo Kudu/SSH nem FTP para publicar o WAR.

1. **Conferir o runtime** (Cloud Shell do portal, ou `az` local). Tem de ser Linux **Java 17 + Tomcat 10.1**:
   ```bash
   az webapp config show -g <GRUPO_DE_RECURSOS> -n supermercado-c7bgfydchyghe8h2 --query linuxFxVersion
   # esperado: algo como TOMCAT|10.1-jre17...  Se vier JAVA|17-... (Java SE) ou Tomcat 9/Windows,
   # o deploy do WAR não funciona nesse serviço: recrie o App Service como Java 17 + Tomcat 10.1.
   ```
2. **Build**: `mvn clean package -DskipTests` → `target/Supermercado.war` (conferir que o arquivo existe).
3. **Banco remoto primeiro** (portal → App Service → Configuration → Application settings, ou `az`):
   `DB_URL=jdbc:mysql://HOST:PORT/supermercado_isa_yuri?...`, `DB_USER`, `DB_PASSWORD` (e `DB_DRIVER=com.mysql.cj.jdbc.Driver`).
   **Salvar + Reiniciar.** Sem isso a home abre (não usa banco), mas **login/CRUD falham** (fallback `localhost`).
4. **Deploy do WAR** — OneDeploy renomeia para `app.war` em `wwwroot/` ⇒ contexto **raiz `/`** (não `/Supermercado/`):
   ```bash
   az login   # ou já logado no Cloud Shell
   az webapp deploy -g <GRUPO_DE_RECURSOS> -n supermercado-c7bgfydchyghe8h2 \
     --src-path target/Supermercado.war --type war --restart true
   ```
   Sem o arquivo local (Cloud Shell): `git clone https://github.com/isabellaMilan/Supermercado.git`
   (o `target/Supermercado.war` está commitado) ou rode o `mvn clean package` lá dentro; depois o mesmo comando.
5. **Acompanhar e testar**: `az webapp log tail -g <RG> -n supermercado-c7bgfydchyghe8h2`, abrir
   `https://supermercado-c7bgfydchyghe8h2.brazilsouth-01.azurewebsites.net/` e fazer o **checklist §5**; **GSA**.
   ⚠️ Depois de publicar o WAR, **não** dar `git push azure` de novo (sobrescreve `wwwroot` com fonte e volta o 404);
   para republicar, repita o passo 4.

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
18. nomes ______/______ · 19. URL ______ · 20. `admin`/`admin123` (teste; **após `corrigir_usuario_admin.sql`**) · 21. **MySQL** · 22. **Azure App Service ou Render** (§8) · 23. provedor ______

## 8. Render (app) + Railway MySQL (banco) — caminho escolhido pela dupla
> ⚠️ **Não use o `database.sql` solto em `Downloads/`**: é dump antigo, **sem a tabela `usuario`**
> (login não funciona) e com `DROP/CREATE DATABASE`. O dump certo é
> **`banco_supermercado_completo_remoto.sql`** (deste repo) + **`corrigir_usuario_admin.sql`**.

Serviço antigo `https://yuriisasupermarket.onrender.com/` (de outro deploy) está **quebrado**:
`/` abre, mas `/login.jsp` dá **500** — `The absolute uri: [http://java.sun.com/jsp/jstl/core]
cannot be resolved`. Causas (corrigidas neste repo em 10/dez/2026): (a) artefato antigo sem
`WEB-INF/lib/jakarta.servlet.jsp.jstl-3.0.1.jar`; (b) **17 JSPs declaravam a URI antiga**
`http://java.sun.com/jsp/jstl/core`, que o Tomcat 10.1 + JSTL Jakarta **não** resolve →
todas agora usam `jakarta.tags.core`. Testado localmente em Tomcat **10.1.49**/Java 17 +
MariaDB com o dump `_remoto.sql`: login 200, `admin/admin123` → 302, CRUD de categoria
criar/alterar/excluir persistido no banco, Jasper PDF e Excel POI 200, logout 200.

**Novo serviço (Blueprint `render.yaml`)**: nome `supermercado-isa-yuri` →
URL `https://supermercado-isa-yuri.onrender.com/` (raiz). O Render **não tem MySQL**
(grátis só Postgres, e free expira em 30 dias) — o projeto é MySQL/JDBC, então o banco fica externo:

1. **Railway** (https://railway.app): conta nova começa em **Free Trial: $5 de crédito por 30 dias,
   sem cartão**. `+ New → Database → MySQL`. No serviço MySQL: **Settings → Networking →
   Add Public Access** (TCP Proxy) — sem isso só o host interno `*.railway.internal` existe e o
   Render **não** alcança. Anote host/porta públicos (`MYSQL_PUBLIC_URL`), `MYSQLUSER`
   (em geral `root`), `MYSQLPASSWORD`, `MYSQLDATABASE` na aba **Variables**.
   ⚠️ Confira na página de preços do Railway no dia: planos/limites mudam; o trial de 30 dias
   cobre o período de avaliação — **confirme banco + app no ar antes de enviar no GSA** e, se o
   trial acabar, baixe para o plano Free no dashboard (serviço dorme sem tráfego e acorda no acesso).
2. **Criar o banco e importar** (do seu PC, com `mysql` client; o remoto **não** tem CREATE DATABASE):
   ```bash
   mysql -h <HOST_PUBLICO> -P <PORTA> -u root -p'<MYSQLPASSWORD>' \
     -e "CREATE DATABASE IF NOT EXISTS supermercado_isa_yuri CHARACTER SET utf8mb4;"
   mysql -h <HOST_PUBLICO> -P <PORTA> -u root -p'<MYSQLPASSWORD>' supermercado_isa_yuri < banco_supermercado_completo_remoto.sql
   mysql -h <HOST_PUBLICO> -P <PORTA> -u root -p'<MYSQLPASSWORD>' supermercado_isa_yuri < corrigir_usuario_admin.sql
   mysql -h <HOST_PUBLICO> -P <PORTA> -u root -p'<MYSQLPASSWORD>' supermercado_isa_yuri -e "SELECT nomeusuario FROM usuario;"
   ```
   (se o `MYSQLUSER` do Railway não puder criar database, importe no `MYSQLDATABASE` padrão e ajuste
   o nome do banco na `DB_URL` do passo 4 — e nesse caso o `corrigir_usuario_admin.sql`, que tem
   `USE supermercado_isa_yuri`, precisa ser ajustado à mão.)
3. **Criar o serviço no Render a partir DESTE repo** (GitHub `isabellaMilan/Supermercado`, branch `main`):
   Dashboard → **New → Blueprint** (lê o `render.yaml`) **ou** New → Web Service → ligar o repo,
   Runtime **Docker**, root directory = raiz do repo. O `Dockerfile` compila com Maven (Java 17),
   copia `Supermercado.war` como `ROOT.war` (contexto `/`) e escuta em `$PORT`. Health check `/login.jsp`.
4. **Env vars no Render** (serviço → Environment; salvar já redeploya):
   `DB_URL=jdbc:mysql://<HOST_PUBLICO>:<PORTA>/supermercado_isa_yuri?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=America/Sao_Paulo`,
   `DB_USER`, `DB_PASSWORD` (e `DB_DRIVER=com.mysql.cj.jdbc.Driver`, já vem do Blueprint).
5. **Testar** (checklist §5): `/login.jsp` 200 → login `admin/admin123` → cadastrar/alterar/excluir →
   sair e entrar de novo (dados persistem) → relatórios PDF/XLSX. Render Free hiberna após ~15 min
   sem acesso (1º acesso demora ~1 min); logs em serviço → Logs
   (`Communications link failure` = `DB_URL`/proxy errado; `Access denied` = usuário/senha).
   Entrega: item 19 = `https://supermercado-isa-yuri.onrender.com/`, 20 = `admin`/`admin123`,
   21 = **MySQL**, 22 = **Render**, 23 = **Railway (MySQL)**.
