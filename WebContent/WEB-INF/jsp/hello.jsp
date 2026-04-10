<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Hello Struts</title>
</head>
<body>
  <h1>OK - Struts 2 rodando</h1>

  <p>
    Mensagem da Action:
    <strong><s:property value="mensagem"/></strong>
  </p>

  <p>Data/hora: <%= new java.util.Date() %></p>

  <p><a href="<%= request.getContextPath() %>/">Voltar (index.jsp)</a></p>
</body>
</html>