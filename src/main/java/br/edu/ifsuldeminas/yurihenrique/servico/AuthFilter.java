package br.edu.ifsuldeminas.yurihenrique.servico;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebFilter(urlPatterns = {"/*"})
public class AuthFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;

        String path = httpRequest.getRequestURI().substring(httpRequest.getContextPath().length());

        boolean isPublic = path.startsWith("/public/")
                || path.equalsIgnoreCase("/login.jsp")
                || path.equalsIgnoreCase(WebConstante.BASE_PATH + "/LoginControlador")
                || path.equalsIgnoreCase("/index.jsp")
                || path.equalsIgnoreCase("/")
                || path.equalsIgnoreCase("/menu.jsp")
                || path.equalsIgnoreCase("/CadastroUsuario.jsp")
                || path.equalsIgnoreCase("/esqueciSenha.jsp")
                || path.equalsIgnoreCase("/redefinirSenha.jsp")
                || path.contains("/css/")
                || path.contains("/img/")
                || path.contains("/js/")
                || path.contains("/estilo/");

        HttpSession session = httpRequest.getSession(false);
        boolean isLogged = (session != null && session.getAttribute("user") != null);

        if (isPublic || isLogged) {
            chain.doFilter(request, response);
        } else {
            httpResponse.sendRedirect(httpRequest.getContextPath() + "/login.jsp");
        }
    }

    @Override
    public void destroy() {
    }
}
