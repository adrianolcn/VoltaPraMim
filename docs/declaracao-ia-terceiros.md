# Declaração de IA e terceiros

Preencher antes da entrega acadêmica. Registrar ferramentas de IA utilizadas, finalidade, partes revisadas pela equipe, bibliotecas com suas versões e licenças. Não declarar revisão humana ou evidência que ainda não ocorreu.

## Registros

### 22/12/2026: CI, sessão, upload, HEAD e página de erro

- **Ferramenta de IA:** Claude Code (modelo Claude Opus 5.6, Anthropic).
- **Finalidade:** investigar defeitos e escrever código, testes e descrição de cinco PRs: workflow de testes no GitHub Actions, rastreamento de sessão somente por cookie, mensagem de limite no envio de fotos, resposta a requisições `HEAD` e página de erro.
- **Partes geradas com IA:** `.github/workflows/ci.yml`; `tracking-mode` em `web.xml` e `ConfiguracaoSessaoTest`; tratamento de limite em `SalvarItemComando` e `SalvarItemComandoTest`; tratamento de `HEAD` em `Roteador` e `RoteadorTest`; `erro.jsp`, `error-page` em `web.xml` e `PaginaDeErroTest`; este registro.
- **Revisão humana:** pendente. A equipe deve registrar aqui quem revisou e quando.
- **Terceiros:** nenhuma biblioteca nova na aplicação. O workflow usa as ações `actions/checkout@v4` e `actions/setup-java@v4` (licença MIT).
