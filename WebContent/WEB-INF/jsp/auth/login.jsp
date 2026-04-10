<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
  <meta charset="UTF-8" />
  <title>Login - ATI POC</title>
  <style>
    /* Layout simples e limpo para facilitar o uso durante testes da POC. */
    body {
      margin: 0;
      font-family: "Segoe UI", Tahoma, sans-serif;
      background: #f1f5f9;
      color: #0f172a;
    }
    .login-page {
      min-height: 100vh;
      display: flex;
      align-items: center;
      justify-content: center;
      padding: 24px;
      box-sizing: border-box;
    }
    .card {
      width: 100%;
      max-width: 420px;
      background: #ffffff;
      border: 1px solid #cbd5e1;
      border-radius: 12px;
      padding: 24px;
      box-shadow: 0 8px 24px rgba(15, 23, 42, 0.08);
    }
    h1 {
      margin: 0 0 8px;
      font-size: 24px;
    }
    .subtitle {
      margin: 0 0 20px;
      color: #475569;
      font-size: 14px;
    }
    .alert {
      border-radius: 8px;
      padding: 10px 12px;
      margin-bottom: 16px;
      font-size: 14px;
    }
    .alert-error {
      border: 1px solid #fecaca;
      background: #fef2f2;
      color: #991b1b;
    }
    .helper-link {
      margin-top: 14px;
      font-size: 13px;
    }
    .helper-link a {
      color: #0f766e;
      text-decoration: none;
    }
  </style>
</head>
<body>
  <main class="login-page">
    <section class="card">
      <!-- Cabecalho da tela de autenticacao -->
      <h1>Entrar no sistema</h1>
      <p class="subtitle">Use o usuario cadastrado na tabela <strong>usuario</strong> do Postgres.</p>

      <!-- Erros vindos da LoginAction (campos obrigatorios, credenciais invalidas, etc.) -->
      <s:if test="hasActionErrors()">
        <div class="alert alert-error">
          <s:actionerror />
        </div>
      </s:if>

      <!--
        O submit chama a action "login-autenticar", que executa o metodo
        LoginAction.autenticate(). Em caso de sucesso, redireciona para /chamados/listar.
      -->
      <s:form action="login-autenticar" method="post">
        <s:textfield name="login" label="Login" />
        <s:password name="password" label="Senha" />
        <s:submit value="Entrar" />
      </s:form>
    </section>
  </main>
</body>
</html>