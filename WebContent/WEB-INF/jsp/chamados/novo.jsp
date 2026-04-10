<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
  <meta charset="UTF-8" />
  <title>Novo Chamado</title>
  <style>
    body {
      margin: 0;
      font-family: "Segoe UI", Tahoma, sans-serif;
      background: #f8fafc;
      color: #0f172a;
    }
    .page {
      max-width: 860px;
      margin: 0 auto;
      padding: 24px;
    }
    .header {
      display: flex;
      justify-content: space-between;
      align-items: center;
      gap: 8px;
      flex-wrap: wrap;
    }
    .header a {
      color: #0f766e;
      text-decoration: none;
      font-weight: 600;
    }
    .form-card {
      background: #ffffff;
      border: 1px solid #e2e8f0;
      border-radius: 12px;
      padding: 20px;
      margin-top: 14px;
    }
    .required-note {
      color: #475569;
      font-size: 13px;
      margin-top: 0;
      margin-bottom: 16px;
    }
    .alert {
      border-radius: 8px;
      padding: 10px 12px;
      margin: 12px 0;
      font-size: 14px;
      border: 1px solid #fecaca;
      background: #fef2f2;
      color: #991b1b;
    }
  </style>
</head>
<body>
  <main class="page">
    <div class="header">
      <h2 style="margin: 0;">Abertura de novo chamado</h2>
      <a href="<s:url value='/chamados/listar'/>">Voltar para listagem</a>
    </div>

    <section class="form-card">
      <!--
        A TicketInsertAction valida os campos obrigatorios no servidor.
        Este texto explica para o usuario o que deve ser preenchido.
      -->
      <p class="required-note">Campos obrigatorios: solicitante (nome), canal de entrada, setor, categoria, prioridade e descricao.</p>

      <!-- Erros de validacao/regra enviados pela action -->
      <s:if test="hasActionErrors()">
        <div class="alert">
          <s:actionerror />
        </div>
      </s:if>

      <!--
        Namespace /chamados + action salvar => /chamados/salvar
        O metodo execute() da TicketInsertAction grava no banco e redireciona para listar.
      -->
      <s:form action="salvar" namespace="/chamados" method="post">
        <s:textfield name="applicantName" label="Solicitante (nome)" requiredLabel="true" />
        <s:textfield name="applicantContact" label="Solicitante (contato)" />

        <s:select name="inputChannel" label="Canal de entrada" requiredLabel="true"
          list="#{'TELEFONE':'TELEFONE','WHATSAPP':'WHATSAPP','PRESENCIAL':'PRESENCIAL'}" />

        <s:textfield name="department" label="Setor" requiredLabel="true" />
        <s:textfield name="location" label="Local" />

        <s:select name="category" label="Categoria" requiredLabel="true"
          list="#{'INTERNET':'INTERNET','IMPRESSORA':'IMPRESSORA','SISTEMA':'SISTEMA','COMPUTADOR':'COMPUTADOR','OUTROS':'OUTROS'}" />

        <s:select name="priority" label="Prioridade" requiredLabel="true"
          list="#{'BAIXA':'BAIXA','MEDIA':'MEDIA','ALTA':'ALTA'}" />

        <s:textarea name="description" label="Descricao" cols="60" rows="8" requiredLabel="true"/>

        <s:submit value="Salvar chamado" />
      </s:form>
    </section>
  </main>
</body>
</html>