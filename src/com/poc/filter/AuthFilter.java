package com.poc.filter;

import java.io.IOException;

import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class AuthFilter implements Filter {
    private static final String SESSION_USER_KEY = "usuarioLogado";

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;

        // Normaliza o path removendo o contexto da aplicacao (ex.: /poc-legado).
        String contextPath = request.getContextPath();
        String requestUri = request.getRequestURI();
        String path = requestUri.substring(contextPath.length());

        // Rotas publicas que nao precisam de usuario autenticado.
        if (isPublicPath(path)) {
            chain.doFilter(req, res);
            return;
        }

        // Protege todo o modulo /chamados.
        if (path.startsWith("/chamados/")) {
            HttpSession session = request.getSession(false);
            Object user = (session == null) ? null : session.getAttribute(SESSION_USER_KEY);

            if (user == null) {
                response.sendRedirect(request.getContextPath() + "/login");
                return;
            }
        }

        chain.doFilter(req, res);
    }

    private boolean isPublicPath(String path) {
        return "/".equals(path)
                || "/index.jsp".equals(path)
                || "/login".equals(path)
                || "/login-autenticar".equals(path)
                || "/logout".equals(path)
                || "/health-db".equals(path);
    }

    @Override
    public void destroy() {
        // Sem recursos para liberar.
    }

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // Sem inicializacao especifica.
    }
}