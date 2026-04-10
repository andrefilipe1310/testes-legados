<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
  <meta charset="UTF-8" />
  <title>Detalhe do Chamado</title>
  <style>
    body {
      margin: 0;
      font-family: "Segoe UI", Tahoma, sans-serif;
      background: #f8fafc;
      color: #0f172a;
    }
    .page {
      max-width: 980px;
      margin: 0 auto;
      padding: 24px;
    }
    .header {
      display: flex;
      justify-content: space-between;
      align-items: center;
      flex-wrap: wrap;
      gap: 8px;
    }
    .header a {
      color: #0f766e;
      text-decoration: none;
      font-weight: 600;
      margin-left: 10px;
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
    .card {
      margin-top: 14px;
      background: #ffffff;
      border: 1px solid #e2e8f0;
      border-radius: 12px;
      overflow: hidden;
    }
    .grid {
      display: grid;
      grid-template-columns: 220px 1fr;
      border-top: 1px solid #e2e8f0;
    }
    .grid:first-child {
      border-top: 0;
    }
    .label {
      background: #f8fafc;
      border-right: 1px solid #e2e8f0;
      padding: 10px;
      font-weight: 600;
    }
    .value {
      padding: 10px;
      white-space: pre-wrap;
      word-break: break-word;
    }
    @media (max-width: 720px) {
      .grid {
        grid-template-columns: 1fr;
      }
      .label {
        border-right: 0;
        border-bottom: 1px solid #e2e8f0;
      }
    }
  </style>
</head>
<body>
  <main class="page">
    <div class="header">
      <h2 style="margin: 0;">Detalhes do chamado</h2>
      <div>
        <a href="<s:url value='/chamados/listar'/>">Voltar para listagem</a>
        <s:url var="editarUrl" value="/chamados/editar">
          <s:param name="id" value="%{id}"/>
        </s:url>
        <a href="<s:property value='#editarUrl'/>">Editar este chamado</a>
      </div>
    </div>

    <!-- Erros vindos da TicketDetailAction (id invalido/chamado inexistente) -->
    <s:if test="hasActionErrors()">
      <div class="alert">
        <s:actionerror />
      </div>
    </s:if>

    <!--
      A tela usa o objeto "ticket" retornado por TicketDao.findById(id).
      Isso valida tecnicamente a necessidade do findById no fluxo de detalhamento.
    -->
    <s:if test="ticket != null">
      <section class="card">
        <div class="grid">
          <div class="label">ID</div>
          <div class="value"><s:property value="ticket.id"/></div>
        </div>
        <div class="grid">
          <div class="label">Codigo</div>
          <div class="value"><s:property value="ticket.displayCode"/></div>
        </div>
        <div class="grid">
          <div class="label">Status</div>
          <div class="value"><s:property value="ticket.status"/></div>
        </div>
        <div class="grid">
          <div class="label">Prioridade</div>
          <div class="value"><s:property value="ticket.priority"/></div>
        </div>
        <div class="grid">
          <div class="label">Categoria</div>
          <div class="value"><s:property value="ticket.category"/></div>
        </div>
        <div class="grid">
          <div class="label">Solicitante</div>
          <div class="value"><s:property value="ticket.applicantName"/></div>
        </div>
        <div class="grid">
          <div class="label">Contato</div>
          <div class="value"><s:property value="ticket.applicantContact" default="-"/></div>
        </div>
        <div class="grid">
          <div class="label">Canal</div>
          <div class="value"><s:property value="ticket.inputChannel"/></div>
        </div>
        <div class="grid">
          <div class="label">Setor</div>
          <div class="value"><s:property value="ticket.department"/></div>
        </div>
        <div class="grid">
          <div class="label">Local</div>
          <div class="value"><s:property value="ticket.location" default="-"/></div>
        </div>
        <div class="grid">
          <div class="label">Aberto em</div>
          <div class="value"><s:date name="ticket.createdAt" format="yyyy-MM-dd HH:mm:ss"/></div>
        </div>
        <div class="grid">
          <div class="label">Fechado em</div>
          <div class="value">
            <s:if test="ticket.closedAt != null">
              <s:date name="ticket.closedAt" format="yyyy-MM-dd HH:mm:ss"/>
            </s:if>
            <s:else>-</s:else>
          </div>
        </div>
        <div class="grid">
          <div class="label">Descricao</div>
          <div class="value"><s:property value="ticket.description"/></div>
        </div>
      </section>
    </s:if>
  </main>
</body>
</html>
