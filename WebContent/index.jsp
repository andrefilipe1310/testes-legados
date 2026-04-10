<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%
	// Ponto de entrada da aplicacao.
	// Redireciona para a rota de login no Struts para manter o fluxo principal.
	response.sendRedirect(request.getContextPath() + "/login");
%>