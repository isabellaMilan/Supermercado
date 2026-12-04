package br.edu.ifsuldeminas.yurihenrique.controlador;

import br.edu.ifsuldeminas.yurihenrique.modelo.dao.UsuarioDAO;
import br.edu.ifsuldeminas.yurihenrique.modelo.entidade.Usuario;
import br.edu.ifsuldeminas.yurihenrique.servico.EmailServico;
import br.edu.ifsuldeminas.yurihenrique.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.Date;
import java.util.UUID;
import org.mindrot.jbcrypt.BCrypt;

@WebServlet(WebConstante.BASE_PATH + "/LoginControlador")
public class LoginControlador extends HttpServlet {

    private UsuarioDAO usuarioDAO;

    @Override
    public void init() throws ServletException {
        usuarioDAO = new UsuarioDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String opcao = request.getParameter("opcao");
        if (opcao == null) {
            opcao = "";
        }

        try {
        switch (opcao) {
            case "login":
                login(request, response);
                break;
            case "cadastrar":
                cadastrar(request, response);
                break;
            case "esqueciSenha":
                esqueciSenha(request, response);
                break;
            case "redefinirSenha":
                redefinirSenha(request, response);
                break;
            default:
                response.sendRedirect(request.getContextPath() + "/login.jsp");
                break;
        }
        } catch (Exception e) {
            e.printStackTrace();
            // NÃO reportar sucesso quando algo falhou (ex.: erro de banco).
            request.setAttribute("mensagem", "Ocorreu um erro: " + e.getMessage());
            String destino = "esqueciSenha".equals(opcao) ? "/esqueciSenha.jsp"
                    : "redefinirSenha".equals(opcao) ? "/redefinirSenha.jsp"
                    : ("cadastrar".equals(opcao) ? "/CadastroUsuario.jsp" : "/login.jsp");
            request.getRequestDispatcher(destino).forward(request, response);
        }
    }

    private void login(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        if (username == null || username.trim().isEmpty() || password == null || password.trim().isEmpty()) {
            request.setAttribute("mensagem", "Preencha usuário e senha para entrar.");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
            return;
        }

        Usuario usuario = usuarioDAO.buscarUsuarioPorNomeUsuario(username.trim());

        if (usuario != null && senhaConfere(password, usuario.getSenhaHash())) {
            HttpSession session = request.getSession(true);
            session.setAttribute("user", usuario.getNomeUsuario());
            response.sendRedirect(request.getContextPath() + "/index.jsp");
        } else {
            request.setAttribute("mensagem", "Usuário ou senha inválidos.");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
        }
    }

    private void cadastrar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String email = request.getParameter("email");

        if (username == null || username.trim().isEmpty()
                || password == null || password.trim().isEmpty()
                || email == null || email.trim().isEmpty()) {
            request.setAttribute("mensagem", "Todos os campos são obrigatórios para o cadastro.");
            request.getRequestDispatcher("/CadastroUsuario.jsp").forward(request, response);
            return;
        }

        Usuario existente = usuarioDAO.buscarUsuarioPorNomeUsuario(username.trim());
        if (existente != null) {
            request.setAttribute("mensagem", "Nome de usuário já cadastrado. Escolha outro.");
            request.getRequestDispatcher("/CadastroUsuario.jsp").forward(request, response);
            return;
        }

        usuarioDAO.registrarUsuario(username.trim(), password, email.trim());
        request.setAttribute("mensagem", "Usuário cadastrado com sucesso! Faça seu login.");
        request.getRequestDispatcher("/login.jsp").forward(request, response);
    }

    private void esqueciSenha(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String email = request.getParameter("email");

        if (email == null || email.trim().isEmpty()) {
            request.setAttribute("mensagem", "Informe o endereço de e-mail.");
            request.getRequestDispatcher("/esqueciSenha.jsp").forward(request, response);
            return;
        }

        Usuario usuario = usuarioDAO.buscarUsuarioPorEmail(email.trim());
        if (usuario != null) {
            String token = UUID.randomUUID().toString();
            Timestamp expiracao = new Timestamp(System.currentTimeMillis() + (30 * 60 * 1000));
            usuarioDAO.salvarTokenRecuperacao(usuario.getEmail(), token, expiracao);

            String linkRecuperacao = request.getScheme() + "://" + request.getServerName() + ":"
                    + request.getServerPort() + request.getContextPath()
                    + "/redefinirSenha.jsp?token=" + token;

            boolean emailEnviado = EmailServico.enviarEmailRecuperacao(usuario.getEmail(), linkRecuperacao);

            request.setAttribute("mensagem", emailEnviado
                    ? "Link de recuperação enviado por e-mail e gerado com sucesso!"
                    : "Link de recuperação gerado. E-mail não configurado/envio falhou; use o link abaixo.");
            request.setAttribute("linkRecuperacao", linkRecuperacao);
        } else {
            request.setAttribute("mensagem", "E-mail não encontrado no sistema.");
        }
        request.getRequestDispatcher("/esqueciSenha.jsp").forward(request, response);
    }

    private void redefinirSenha(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String token = request.getParameter("token");
        String novaSenha = request.getParameter("novaSenha");
        String confirmaSenha = request.getParameter("confirmaSenha");

        if (token == null || token.trim().isEmpty()) {
            request.setAttribute("mensagem", "Token de recuperação ausente ou inválido.");
            request.getRequestDispatcher("/esqueciSenha.jsp").forward(request, response);
            return;
        }

        Usuario usuario = usuarioDAO.buscarUsuarioPorToken(token.trim());
        if (usuario == null) {
            request.setAttribute("mensagem", "Token inválido ou já utilizado.");
            request.getRequestDispatcher("/esqueciSenha.jsp").forward(request, response);
            return;
        }

        if (usuario.getTokenExpiracao() != null && usuario.getTokenExpiracao().before(new Date())) {
            request.setAttribute("mensagem", "Token expirado. Solicite uma nova recuperação.");
            request.getRequestDispatcher("/esqueciSenha.jsp").forward(request, response);
            return;
        }

        if (novaSenha == null || novaSenha.trim().isEmpty() || !novaSenha.equals(confirmaSenha)) {
            request.setAttribute("mensagem", "As senhas não coincidem ou estão vazias.");
            request.setAttribute("token", token);
            request.getRequestDispatcher("/redefinirSenha.jsp").forward(request, response);
            return;
        }

        usuarioDAO.atualizarSenhaEInvalidarToken(usuario.getId(), novaSenha);
        request.setAttribute("mensagem", "Senha redefinida com sucesso! Acesse sua conta.");
        request.getRequestDispatcher("/login.jsp").forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        logout(request, response);
    }

    private void logout(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        request.setAttribute("mensagem", "Sessão encerrada com sucesso.");
        RequestDispatcher dispatcher = request.getRequestDispatcher("/login.jsp");
        dispatcher.forward(request, response);
    }

    // Evita erro 500 ("Invalid salt version") quando a senha gravada no banco
    // nao e um hash BCrypt valido (ex.: senha inserida em texto puro).
    private boolean senhaConfere(String senhaDigitada, String hashSalvo) {
        if (hashSalvo == null || !hashSalvo.startsWith("$2a$")) {
            return false;
        }
        try {
            return BCrypt.checkpw(senhaDigitada, hashSalvo);
        } catch (IllegalArgumentException e) {
            return false;
        }
    }
}
