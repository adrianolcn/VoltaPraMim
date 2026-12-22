# Declaração de IA e terceiros

Preencher antes da entrega acadêmica. Registrar ferramentas de IA utilizadas, finalidade, partes revisadas pela equipe, bibliotecas com suas versões e licenças. Não declarar revisão humana ou evidência que ainda não ocorreu.

## Registros

### 22/12/2026: CI, sessão e upload

- **Ferramenta de IA:** Claude Code (modelo Claude Opus 5.6, Anthropic).
- **Finalidade:** investigar defeitos e escrever código, testes e descrição de três PRs: workflow de testes no GitHub Actions, rastreamento de sessão somente por cookie e mensagem de limite no envio de fotos.
- **Partes geradas com IA:** `.github/workflows/ci.yml`; `tracking-mode` em `web.xml` e `ConfiguracaoSessaoTest`; tratamento de limite em `SalvarItemComando` e `SalvarItemComandoTest`; este registro.
- **Revisão humana:** pendente. A equipe deve registrar aqui quem revisou e quando.
- **Terceiros:** nenhuma biblioteca nova na aplicação. O workflow usa as ações `actions/checkout@v4` e `actions/setup-java@v4` (licença MIT).
