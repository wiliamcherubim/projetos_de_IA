# 💰 Budgeting — Assistente Financeiro com Spring AI & Google Gemini

Projeto prático de backend desenvolvido em **Java 25**, **Spring Boot 4** e **Spring AI 2.0**, estruturado com **Arquitetura Limpa** e persistência relacional em **MySQL 8.0** via **Docker Compose**.

> **Adaptação de Stack (Gemini & Google Antigravity):** Diferente da abordagem original da aula (baseada na API da OpenAI/ChatGPT), este projeto foi integralmente adaptado e desenvolvido utilizando a **API do Google Gemini** (`gemini-3.5-flash-lite` e `gemini-3.8-flash-lite-tts`) para processamento multimodal, _Tool Calling_ e síntese de voz, com apoio do **Google Antigravity** e **DIO Agent** durante o desenvolvimento e depuração.

---

## 🛠️ Tecnologias e Arquitetura

- **Linguagem & Framework:** Java 25 (OpenJDK 25), Spring Boot 4.0.10, Lombok
- **IA Generativa:** Spring AI 2.0.3 (`spring-ai-starter-model-google-genai`) & Google GenAI SDK (`com.google.genai`)
- **Modelos Utilizados:**
  - `gemini-3.5-flash-lite` (Chat, _Tool Calling_ e transcrição multimodal de áudios `.opus`/`.ogg`)
  - `gemini-3.8-flash-lite-tts` (Síntese de voz em português brasileiro com voz `Aoede`)
- **Banco de Dados & Infraestrutura:** MySQL 8.0 gerenciado automaticamente via **Spring Boot Docker Compose** + Spring Data JPA
- **Arquitetura:** Separação em camadas (`domain`, `application/usecase`, `infrastructure/http`, `infrastructure/persistance`)

---

## 📂 Estrutura do Projeto

```text
budgeting/
├── compose.yaml                         # Container MySQL 8.0 gerenciado pelo Spring Boot
├── build.gradle                         # Dependências Spring Boot 4, Spring AI 2.0.3, JPA e Lombok
└── src/
    ├── main/
    │   ├── java/com/spring_ai/test/
    │   │   ├── domain/                  # Entidade Transaction, Category (Enum), TransactionId e Repository
    │   │   ├── application/             # Casos de uso com @Tool (PersistTransactionUseCase, ListTransactionsByCategoryUseCase)
    │   │   ├── infrastructure/
    │   │   │   ├── http/                # Controllers REST (TransactionController, ChatClient, TTS, Transcribe)
    │   │   │   └── persistance/         # Entidade JPA e Adaptador MySQL
    │   └── resources/
    │       ├── application.properties   # Configurações do Gemini, Hibernate e logs DEBUG
    │       └── prompts/system-message.st # Prompt de sistema para extração financeira
    └── test/                            # Testes de integração (ToolCallingIT, Transcription, Speech)
```

---

## 🚀 Como Executar e Testar

### 1. Configurar a Chave da API

Crie um arquivo `.env` na raiz da pasta `budgeting/` com a sua chave do Google AI Studio:

```env
GEMINI_API_KEY=sua_chave_aqui
```

### 2. Subir a Aplicação e o Banco MySQL

Com o Docker ativo, execute:

```bash
export \$(cat .env | xargs) && ./gradlew bootRun
```

_(O Spring Boot iniciará automaticamente o container `mysql:8.0` e criará as tabelas via Hibernate)._

### 3. Testar os Endpoints Principais

- **Registrar transação via Áudio + IA (`@Tool` + MySQL):**
  ```bash
  curl -X POST "http://localhost:8080/transactions/ai" \
    -F "file=@src/test/resources/audio/padaria.opus"
  ```
- **Consultar transações salvas por categoria (`GROCERIES`, `PHARMA`, `AUTO`, `OTHER`):**
  ```bash
  curl "http://localhost:8080/transactions/GROCERIES"
  ```
- **Registrar transação manualmente via JSON:**
  ```bash
  curl -X POST "http://localhost:8080/transactions" \
    -H "Content-Type: application/json" \
    -d '{"description": "Pão e café", "category": "GROCERIES", "amount": 15}'
  ```
