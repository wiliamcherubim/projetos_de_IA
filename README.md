# 🚀 Portfólio de Estudos — IA Generativa, Agentes e Engenharia de Software (DIO)

Este repositório reúne os projetos práticos, experimentos com agentes de Inteligência Artificial e planos de estudo desenvolvidos durante minha jornada de capacitação na **[DIO](https://dio.me)**.

O objetivo central deste portfólio é demonstrar a aplicação prática de **LLMs, Agentes de IA e Arquitetura de Software** tanto no desenvolvimento de aplicações backend quanto na aceleração do aprendizado técnico.

---

## 🗂️ Projetos e Trilhas neste Repositório

| Pasta / Projeto                               | Descrição                                                                                                                                                                 | Tecnologias e Ferramentas                                                                                                |
| :-------------------------------------------- | :------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | :----------------------------------------------------------------------------------------------------------------------- |
| **[`budgeting/`](./budgeting)**               | Assistente financeiro inteligente capaz de interpretar áudios, extrair gastos, classificar categorias e persistir transações automaticamente no banco via _Tool Calling_. | **Java 25**, **Spring Boot 4**, **Spring AI 2.0**, **Google Gemini**, **MySQL 8.0**, **Docker Compose**, **Antigravity** |
| **[`plano-estudos-qa/`](./plano-estudos-qa)** | Roteiro estruturado de 30 dias para transição de carreira em Quality Assurance (QA), conectando experiência industrial (FMEA/8D/PPAP) com testes de API e automação.      | **Google Antigravity**, **DIO Agent**, **Playwright**, **Postman**, **SQL**, **BDD**                                     |
| **[`dio-agent/`](./dio-agent)**               | Configuração e uso do mentor de estudos baseado no padrão `AGENTS.md` para planejamento e suporte técnico contínuo.                                                       | **AGENTS.md**, **Google Antigravity**, **Skills Markdown**                                                               |

---

## 💡 Destaques Técnicos

- **Independência de Provedor de IA:** No projeto [`budgeting/`](./budgeting), a arquitetura originalmente ensinada com OpenAI/ChatGPT foi adaptada para o ecossistema **Google Gemini** (`gemini-3.5-flash-lite` e `gemini-3.8-flash-lite-tts`), integrando entrada multimodal de áudio (`.opus`), execução autônoma de casos de uso via `@Tool` e persistência em MySQL.
- **Engenharia Assistida por Agentes:** Utilização prática do **Google Antigravity** e do **DIO Agent** para estruturar cronogramas de estudo, revisar arquitetura limpa e depurar integrações em Java e Docker.

---

## 🔗 Como Navegar

1. Acesse a pasta **[`budgeting/`](./budgeting)** para ver o código-fonte, arquitetura e instruções de execução da API com Spring AI e Gemini.
2. Acesse **[`plano-estudos-qa/`](./plano-estudos-qa)** para acompanhar o cronograma de 30 dias e os registros de evolução em QA.
