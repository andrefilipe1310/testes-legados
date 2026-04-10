<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
  <title>Chamados - Listar</title>
  <style>
    body {
      margin: 0;
      font-family: "Segoe UI", Tahoma, sans-serif;
      background: #f8fafc;
      color: #0f172a;
    }
    .page {
      max-width: 1180px;
      margin: 0 auto;
      padding: 24px;
    }
    .topbar {
      display: flex;
      justify-content: space-between;
      align-items: center;
      margin-bottom: 16px;
      gap: 12px;
      flex-wrap: wrap;
    }
    .actions a {
      display: inline-block;
      margin-right: 8px;
      text-decoration: none;
      color: #0f766e;
      font-weight: 600;
    }
    .alert {
      border-radius: 8px;
      padding: 10px 12px;
      margin: 10px 0;
      font-size: 14px;
    }
    .alert-error {
      border: 1px solid #fecaca;
      background: #fef2f2;
      color: #991b1b;
    }
    .alert-success {
      border: 1px solid #bbf7d0;
      background: #f0fdf4;
      color: #166534;
    }
    .row-actions {
      white-space: nowrap;
    }
    .row-actions a {
      color: #0f766e;
      text-decoration: none;
      font-weight: 600;
      margin-right: 8px;
    }
    .inline-form {
      display: inline;
      margin: 0;
      padding: 0;
    }
    .btn-danger {
      border: 1px solid #dc2626;
      background: #dc2626;
      color: #ffffff;
      border-radius: 6px;
      padding: 4px 8px;
      cursor: pointer;
      font-size: 12px;
    }
    table {
      border-collapse: collapse;
      width: 100%;
      background: #ffffff;
    }
    th, td {
      border: 1px solid #e2e8f0;
      padding: 10px;
      vertical-align: top;
    }
    th {
      background: #f1f5f9;
      text-align: left;
      white-space: nowrap;
    }
    .empty {
      text-align: center;
      color: #64748b;
      padding: 18px;
    }
  </style>
</head>
<body>
  <main class="page">
    <!--
      Esta tela eh alimentada pela TicketListAllAction, que expoe:
      1) lista tickets (List<Ticket>)
      2) successMessage (flash message apos criar novo chamado)
    -->
    <div class="topbar">
      <div>
        <h2 style="margin: 0;">Chamados ativos</h2>
        <small>Usuario: <strong><s:property value="#session.usuarioLogado.name" default="Nao identificado"/></strong></small>
      </div>
      <div class="actions">
        <a href="<s:url value='/chamados/novo'/>">+ Novo chamado</a>
        <a href="<s:url value='/logout'/>">Sair</a>
      </div>
    </div>

    <!-- Exibicao de erro de regra/infra retornado pela action -->
    <s:if test="hasActionErrors()">
      <div class="alert alert-error">
        <s:actionerror />
      </div>
    </s:if>

    <s:if test="errorMessage != null && errorMessage.trim().length() > 0">
      <div class="alert alert-error">
        <s:property value="errorMessage" />
      </div>
    </s:if>

    <!-- Exibicao de sucesso de operacao anterior (flash armazenado em sessao) -->
    <s:if test="successMessage != null && successMessage.trim().length() > 0">
      <div class="alert alert-success">
        <s:property value="successMessage" />
      </div>
    </s:if>

    <table>
      <thead>
        <tr>
          <th>ID</th>
          <th>Codigo</th>
          <th>Descricao</th>
          <th>Status</th>
          <th>Prioridade</th>
          <th>Categoria</th>
          <th>Aberto em</th>
          <th>Fechado em</th>
          <th>Acoes</th>
        </tr>
      </thead>
      <tbody>
        <!--
          CORRECAO IMPORTANTE:
          Antes a iteracao usava "chamados" e campos "titulo/criadoEm",
          mas a action/model expunham "tickets" e "title/createdAt".
          Isso fazia a tabela parecer vazia mesmo com dados no banco.
        -->
        <s:iterator value="tickets">
          <tr>
            <td><s:property value="id"/></td>
            <td><s:property value="title"/></td>
            <td><s:property value="description"/></td>
            <td><s:property value="status"/></td>
            <td><s:property value="priority"/></td>
            <td><s:property value="category"/></td>
            <td><s:date name="createdAt" format="yyyy-MM-dd HH:mm:ss"/></td>
            <td>
              <s:if test="closedAt != null">
                <s:date name="closedAt" format="yyyy-MM-dd HH:mm:ss"/>
              </s:if>
              <s:else>-</s:else>
            </td>
            <td class="row-actions">
              <!--
                Fluxo novo:
                1) Detalhar -> consulta completa via TicketDao.findById
                2) Editar -> carrega formulario com os dados atuais
                3) Excluir -> soft delete (status = EXCLUIDO)
              -->
              <s:url var="detalheUrl" value="/chamados/detalhe">
                <s:param name="id" value="%{id}"/>
              </s:url>
              <s:url var="editarUrl" value="/chamados/editar">
                <s:param name="id" value="%{id}"/>
              </s:url>

              <a href="<s:property value='#detalheUrl'/>">Detalhar</a>
              <a href="<s:property value='#editarUrl'/>">Editar</a>

              <s:form cssClass="inline-form" action="excluir" namespace="/chamados" method="post" theme="simple"
                      onsubmit="return confirm('Confirma exclusao logica do chamado ID ' + this.id.value + '?');">
                <s:hidden name="id" value="%{id}"/>
                <button class="btn-danger" type="submit">Excluir</button>
              </s:form>
            </td>
          </tr>
        </s:iterator>

        <!-- Mensagem de tabela vazia para facilitar validacao de cenarios sem dados -->
        <s:if test="tickets == null || tickets.size() == 0">
          <tr>
            <td class="empty" colspan="9">Nenhum chamado encontrado.</td>
          </tr>
        </s:if>
      </tbody>
    </table>
  </main>
</body>
</html>