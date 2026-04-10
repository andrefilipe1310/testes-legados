# POC Legado - Struts 2 + JSP + PostgreSQL

## 1) Objetivo desta POC

Esta POC simula a abertura web de chamados em um sistema legado com:

- Struts 2 (camada de controller)
- JSP (camada de visao)
- PostgreSQL (persistencia)
- Autenticacao por usuario/senha com BCrypt

O foco principal desta versao foi deixar **100% funcional** o fluxo de:

- Login
- Listagem de chamados
- Novo chamado
- Detalhamento de chamado (findById)
- Atualizacao de chamado
- Exclusao logica (soft delete)

E deixar as paginas e pontos criticos de backend com comentarios explicativos para estudo tecnico.

---

## 2) O que foi ajustado nesta entrega

### 2.1 Login funcional e consistente

- `LoginAction` validando campos obrigatorios.
- Busca de usuario via `UserDao`.
- Verificacao de senha via `BCrypt.checkpw(...)`.
- Persistencia de usuario logado na sessao (`usuarioLogado`).
- Mensagens de erro claras para login invalido.

### 2.2 Protecao real das rotas `/chamados/*`

- `AuthFilter` melhorado para:
  - Normalizar URI removendo context path.
  - Liberar somente rotas publicas (`/login`, `/login-autenticar`, `/logout`, `/health-db`, `/`, `/index.jsp`).
  - Bloquear acesso anonimo a `/chamados/*` redirecionando para `/login`.
- `web.xml` ajustado para garantir que `AuthFilter` rode antes do filtro do Struts.

### 2.3 Logout corrigido

- `LogoutAction` agora implementa `SessionAware` corretamente.
- Sessao e limpa de fato no logout.

### 2.4 Listagem de chamados corrigida

- A JSP de listagem foi corrigida para usar os nomes corretos vindos da action/model:
  - `tickets` (em vez de `chamados`)
  - `title`, `priority`, `category`, `createdAt`, `closedAt`
- Inclusao de link para novo chamado.
- Inclusao de mensagem de sucesso (flash) apos cadastrar chamado.

### 2.5 Tela de novo chamado robusta

- Formulario alinhado com os campos da `TicketInsertAction`.
- Validacoes server-side centralizadas:
  - campos obrigatorios
  - valores permitidos para canal/categoria/prioridade
  - limite de tamanho da descricao
- Mensagens de erro em portugues.

### 2.6 Comentarios para estudo tecnico

- Paginas JSP de login/listar/novo/detalhe/editar com comentarios em blocos.
- Actions e DAO com comentarios explicando fluxo e decisoes.

### 2.7 Detalhamento funcional com `findById`

- Foi criado `TicketDao.findById(long id)` para buscar um chamado completo.
- Foi criada a action `TicketDetailAction`.
- Foi criada a tela `detalhe.jsp` com exibicao detalhada de todos os campos relevantes.

### 2.8 Fluxo de atualizacao de chamados

- Foi criada a action `TicketUpdateAction` com dois metodos:
  - `edit()` para carregar formulario com dados atuais
  - `update()` para persistir alteracoes
- Foi criada a tela `editar.jsp`.
- Validacoes server-side para status/prioridade/categoria/canal e campos obrigatorios.

### 2.9 Fluxo de soft delete

- Foi criado `TicketDao.softDelete(long id)`.
- Foi criada a action `TicketSoftDeleteAction`.
- Exclusao logica implementada por `status = 'EXCLUIDO'` (sem remover registro do banco).
- A listagem principal (`listLatest`) passa a ignorar chamados com status `EXCLUIDO`.

---

## 3) Arquitetura e fluxo

## 3.1 Fluxo de autenticacao

1. Usuario acessa `/login`.
2. Struts chama `LoginAction.execute()` e abre `login.jsp`.
3. Usuario envia formulario para `/login-autenticar`.
4. Struts chama `LoginAction.autenticate()`.
5. Sistema valida credenciais no banco (`UserDao`) e senha BCrypt.
6. Em sucesso: grava `usuarioLogado` na sessao e redireciona para `/chamados/listar`.

## 3.2 Fluxo de listagem

1. Usuario acessa `/chamados/listar`.
2. `AuthFilter` valida sessao antes de deixar o Struts executar.
3. `TicketListAllAction` carrega ultimos chamados (`TicketDao.listLatest(50)`).
4. `listar.jsp` renderiza tabela com os tickets.

## 3.3 Fluxo de abertura de chamado

1. Usuario acessa `/chamados/novo`.
2. Preenche formulario e envia para `/chamados/salvar`.
3. `TicketInsertAction.execute()`:
   - valida sessao
   - valida entrada
   - insere no banco via `TicketDao.insert(...)`
   - grava `flashMsg` na sessao
4. Redireciona para `/chamados/listar`, que exibe a mensagem de sucesso.

## 3.4 Fluxo de logout

1. Usuario clica em `Sair`.
2. `LogoutAction.execute()` limpa sessao.
3. Redireciona para `/login`.

## 3.5 Fluxo de detalhamento (findById)

1. Usuario clica em `Detalhar` na listagem.
2. A rota `/chamados/detalhe?id=...` chama `TicketDetailAction`.
3. `TicketDetailAction` usa `TicketDao.findById(...)`.
4. `detalhe.jsp` renderiza todos os dados do chamado.

## 3.6 Fluxo de atualizacao

1. Usuario clica em `Editar` na listagem (ou no detalhe).
2. A rota `/chamados/editar?id=...` chama `TicketUpdateAction.edit()` para preencher o formulario.
3. Usuario altera campos e envia para `/chamados/atualizar`.
4. `TicketUpdateAction.update()` valida e chama `TicketDao.update(...)`.
5. Sistema redireciona para listagem com `flashMsg` de sucesso.

## 3.7 Fluxo de soft delete

1. Usuario clica em `Excluir` na listagem.
2. A rota `/chamados/excluir` chama `TicketSoftDeleteAction`.
3. A action executa `TicketDao.softDelete(...)`.
4. O registro permanece no banco, mas deixa de aparecer na listagem principal.

---

## 4) Estrutura principal do projeto

- `src/struts.xml`: mapeamento das actions e resultados
- `src/com/poc/action/*`: controllers Struts
- `src/com/poc/dao/*`: acesso a dados
- `src/com/poc/model/*`: modelos
- `src/com/poc/filter/AuthFilter.java`: protecao de rotas
- `src/com/poc/util/Db.java`: conexao JDBC
- `WebContent/WEB-INF/web.xml`: filtros e configuracao web
- `WebContent/WEB-INF/jsp/auth/login.jsp`: tela de login
- `WebContent/WEB-INF/jsp/chamados/listar.jsp`: listagem de chamados
- `WebContent/WEB-INF/jsp/chamados/novo.jsp`: abertura de chamados
- `WebContent/WEB-INF/jsp/chamados/detalhe.jsp`: detalhe de chamado
- `WebContent/WEB-INF/jsp/chamados/editar.jsp`: edicao de chamado

---

## 5) Pre-requisitos

- JDK 7+ (projeto configurado como Java 1.7)
- Apache Tomcat 7.x
- PostgreSQL (recomendado 9.4+)
- Eclipse WTP (opcional, mas recomendado para este formato de projeto)

### Dependencias (JAR) esperadas em `WebContent/WEB-INF/lib`

- `struts2-core-2.5.jar`
- `ognl-3.1.4.jar`
- `freemarker-2.3.23.jar`
- `javassist-3.20.0-GA.jar`
- `commons-fileupload-1.3.1.jar`
- `commons-io-2.4.jar`
- `commons-lang3-3.4.jar`
- `commons-logging-1.1.3.jar`
- `log4j-api-2.5.jar`
- `log4j-core-2.5.jar`
- `postgresql-9.4.1212.jar`
- `jbcrypt-0.4.jar`

---

## 6) Configuracao do banco de dados

A classe `Db.java` esta apontando para:

- URL: `jdbc:postgresql://localhost:5432/ati_poc`
- USER: `postgres`
- PASSWORD: `12345`

Se precisar alterar, ajuste `src/com/poc/util/Db.java`.

### 6.1 Script sugerido de criacao

```sql
CREATE DATABASE ati_poc;

-- conectar no banco ati_poc antes de executar o restante

CREATE TABLE usuario (
  id SERIAL PRIMARY KEY,
  login VARCHAR(60) NOT NULL UNIQUE,
  nome VARCHAR(120) NOT NULL,
  senha_hash VARCHAR(120) NOT NULL,
  ativo BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE chamado (
  id SERIAL PRIMARY KEY,
  codigo VARCHAR(30),
  descricao TEXT NOT NULL,
  status VARCHAR(20) NOT NULL DEFAULT 'ABERTO',
  prioridade VARCHAR(20) NOT NULL,
  categoria VARCHAR(40) NOT NULL,
  aberto_em TIMESTAMP NOT NULL DEFAULT NOW(),
  fechado_em TIMESTAMP NULL,
  aberto_por_usuario_id INTEGER NOT NULL REFERENCES usuario(id),
  solicitante_nome VARCHAR(120) NOT NULL,
  solicitante_contato VARCHAR(120),
  canal_entrada VARCHAR(20) NOT NULL,
  setor VARCHAR(80) NOT NULL,
  local VARCHAR(120)
);

CREATE INDEX idx_chamado_aberto_em ON chamado (aberto_em DESC);
CREATE INDEX idx_chamado_status ON chamado (status);
```

### 6.2 Usuario inicial para login

Senha de teste: `senha123`

Hash BCrypt gerado:

`$2a$10$CwYC99w3nM.umDBTOyD9F.nmRgKwwXzBOH.3kFCF8ufiSUeQQg6.S`

```sql
INSERT INTO usuario (login, nome, senha_hash, ativo)
VALUES ('admin', 'Administrador', '$2a$10$CwYC99w3nM.umDBTOyD9F.nmRgKwwXzBOH.3kFCF8ufiSUeQQg6.S', TRUE);
```

Com isso:

- Login: `admin`
- Senha: `senha123`

### 6.3 Gerar novo hash (opcional)

A classe `HashTool` foi preparada para receber senha por argumento.

Exemplo (apos compilar):

```bash
java com.poc.util.HashTool minhaSenhaForte
```

### 6.4 Convencoes de status e soft delete

- Status funcionais no fluxo: `ABERTO`, `EM_ANDAMENTO`, `RESOLVIDO`
- Soft delete: `EXCLUIDO`
- A consulta de listagem ignora status `EXCLUIDO`
- O soft delete nao remove dados fisicamente; apenas oculta da listagem principal

---

## 7) Como subir a aplicacao (Eclipse + Tomcat)

1. Importe o projeto como `Existing Projects into Workspace`.
2. Configure runtime `Apache Tomcat v7.0` no Eclipse.
3. Adicione o projeto ao servidor Tomcat.
4. Suba o servidor.
5. Acesse:
   - `http://localhost:8080/poc-legado/`
   - o `index.jsp` redireciona automaticamente para `/login`.

---

## 8) Rotas principais

- `GET /login` -> tela de login
- `POST /login-autenticar` -> autentica usuario
- `GET /logout` -> encerra sessao
- `GET /chamados/listar` -> lista chamados (protegida)
- `GET /chamados/novo` -> formulario novo chamado (protegida)
- `POST /chamados/salvar` -> grava chamado (protegida)
- `GET /chamados/detalhe?id={id}` -> detalhe completo (protegida)
- `GET /chamados/editar?id={id}` -> carrega formulario de edicao (protegida)
- `POST /chamados/atualizar` -> salva alteracoes (protegida)
- `POST /chamados/excluir` -> exclusao logica (protegida)
- `GET /health-db` -> teste de conexao com banco

---

## 9) Checklist rapido para demo

1. Abrir `/` e validar redirecionamento para `/login`.
2. Tentar acessar `/chamados/listar` sem login (deve redirecionar para login).
3. Logar com `admin/senha123`.
4. Validar listagem.
5. Abrir `Novo chamado`, preencher e salvar.
6. Clicar em `Detalhar` e validar todos os dados do chamado.
7. Clicar em `Editar`, alterar status/prioridade e salvar.
8. Confirmar mensagem de sucesso na listagem.
9. Executar `Excluir` e confirmar que o chamado some da listagem.
10. Clicar em `Sair` e testar novamente rota protegida.

---

## 10) Troubleshooting

### Erro de login mesmo com usuario existente

- Verifique se `senha_hash` esta em BCrypt valido.
- Gere novo hash com `HashTool` e atualize no banco.

### Erro de conexao com banco

- Verifique host, porta, banco, usuario e senha em `Db.java`.
- Garanta que o JAR `postgresql-9.4.1212.jar` esta em `WEB-INF/lib`.

### Tabela de chamados vazia

- Verifique se o insert foi executado sem erro.
- Consulte diretamente no banco: `SELECT * FROM chamado ORDER BY aberto_em DESC;`

### Chamado "sumiu" depois de excluir

- Isso e esperado no soft delete.
- O registro foi marcado com `status = 'EXCLUIDO'` e nao aparece na listagem principal.
- Para auditar: `SELECT * FROM chamado WHERE status = 'EXCLUIDO';`

---

## 11) Proximos passos sugeridos (evolucao)

- Adicionar validacao com framework do Struts (XML/annotations) alem da validacao manual.
- Paginar listagem de chamados.
- Adicionar CSRF token nas telas de formulario.
- Externalizar parametros de banco para arquivo de propriedades.
- Evoluir para camada de servico entre Action e DAO.

---

## 12) Arquivos alterados nesta entrega

- `WebContent/WEB-INF/web.xml`
- `WebContent/index.jsp`
- `WebContent/WEB-INF/jsp/auth/login.jsp`
- `WebContent/WEB-INF/jsp/chamados/listar.jsp`
- `WebContent/WEB-INF/jsp/chamados/novo.jsp`
- `WebContent/WEB-INF/jsp/chamados/detalhe.jsp`
- `WebContent/WEB-INF/jsp/chamados/editar.jsp`
- `src/com/poc/filter/AuthFilter.java`
- `src/com/poc/action/LoginAction.java`
- `src/com/poc/action/LogoutAction.java`
- `src/com/poc/action/TicketListAllAction.java`
- `src/com/poc/action/TicketInsertAction.java`
- `src/com/poc/action/TicketDetailAction.java`
- `src/com/poc/action/TicketUpdateAction.java`
- `src/com/poc/action/TicketSoftDeleteAction.java`
- `src/com/poc/dao/TicketDao.java`
- `src/com/poc/model/Ticket.java`
- `src/struts.xml`
- `src/com/poc/util/HashTool.java`

---

Se quiser, no proximo passo posso montar tambem um roteiro de apresentacao de 5-10 minutos para sua entrevista/desafio tecnico (com narrativa de arquitetura, seguranca, fluxo HTTP e decisoes de implementacao).


help: https://www.notion.so/Andr-para-testes-Legados-33eec0da005580c69082cae81f7ee6ae?source=copy_link