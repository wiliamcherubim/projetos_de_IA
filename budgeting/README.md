# Budgeting — Spring AI & Gemini

Projeto de estudo desenvolvido com **Java 25**, **Spring Boot 4** e **Spring AI 2.0**, integrado à API do **Google Gemini (`gemini-4-hydrogen`)** para geração e análise de registros de orçamento pessoal (_budgeting_).

---

## Tecnologias Utilizadas

- **Java:** 25 (OpenJDK 25.0.1)
- **Framework:** Spring Boot `4.0.10`
- **IA Generativa:** Spring AI `2.0.0-M4` (`spring-ai-starter-model-google-genai`)
- **Modelo:** `gemini-4-hydrogen`
- **Gerenciador de Dependências:** Gradle
- **Testes:** JUnit 5 & AssertJ

---

## Estrutura do Projeto

```text
budgeting/
├── src/
│   ├── main/
│   │   ├── java/com/spring_ai/test/
│   │   │   └── DemoApplication.java       # Classe principal da aplicação
│   │   └── resources/
│   │       └── application.properties     # Configurações do Spring AI e modelo Gemini
│   └── test/
│       └── java/com/spring_ai/test/
│           ├── DemoApplicationTests.java  # Teste de carregamento de contexto
│           └── GeminiChatModelIT.java     # Teste de integração com o Gemini
├── .env                                   # Variáveis de ambiente locais (ignorado pelo Git)
├── .gitignore                             # Arquivos bloqueados no versionamento
└── build.gradle                           # Dependências e configuração do Gradle
```

---

## Pré-requisitos

- **JDK 25** instalado e configurado no `JAVA_HOME`.
- Uma chave de API gratuita gerada no [Google AI Studio](https://google.com).

---

## Configuração do Ambiente

1. **Crie o arquivo `.env`** na raiz da pasta `budgeting` (mesmo nível do `build.gradle`):

   ```env
   GEMINI_API_KEY=sua_chave_api_aqui
   ```

   > **Nota:** O arquivo `.env` já está listado no `.gitignore` para evitar o envio acidental da chave para o GitHub.

2. **Configure sua IDE para carregar o `.env`:**
   - **VS Code:** Certifique-se de que `.vscode/launch.json` e `.vscode/settings.json` contêm `"envFile": "${workspaceFolder}/.env"`.
   - **IntelliJ IDEA:** Adicione a variável `GEMINI_API_KEY` nas configurações de execução (_Run/Debug Configurations_) e nas configurações do Gradle.

---

## Como Executar e Testar

### Rodar a aplicação

Pelo terminal, dentro da pasta `budgeting`:

```bash
./gradlew bootRun
```

### Rodar os testes (incluindo integração com o Gemini)

```bash
GEMINI_API_KEY=sua_chave_api_aqui ./gradlew test
```

_(No VS Code, basta clicar no ícone de **Play** na aba **Testing** ou na margem esquerda do arquivo `GeminiChatModelIT.java`)._
