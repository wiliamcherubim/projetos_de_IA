Budgeting — Spring AI & Gemini

Projeto de estudo desenvolvido com Java 25, Spring Boot 4 e Spring AI 2.0, integrado à API do Google Gemini (gemini-3.5-flash-lite) para geração de dicas de orçamento pessoal (budgeting), consumo via API REST (ChatModel e ChatClient) e execução de ferramentas Java (Tool Calling).

Tecnologias Utilizadas

• Java: 25 (OpenJDK 25)
• Framework: Spring Boot 4.0.10
• IA Generativa: Spring AI 2.0.0-M4 (spring-ai-starter-model-google-genai)
• Modelo Padrão: gemini-3.5-flash-lite (com suporte a fallback para gemini-3.8-flash ou gemini-4-hydrogen)
• Gerenciador de Dependências: Gradle
• Testes: JUnit 5 & AssertJ

Estrutura do Projeto

Ocultar código
Baixar SVG do diagrama
ASCII
budgeting/
├── .vscode/
│ ├── launch.json # Configuração de execução (F5) com injeção do .env
│ └── settings.json # Configuração do executor de testes com .env
├── src/
│ ├── main/
│ │ ├── java/com/spring_ai/test/
│ │ │ ├── BudgetingApplication.java # Classe principal e bean do ChatClient
│ │ │ ├── ChatClientController.java # Controller REST utilizando a API fluente ChatClient
│ │ │ └── ChatModelController.java # Controller REST utilizando GoogleGenAiChatModel
│ │ └── resources/
│ │ └── application.properties # Configurações do Spring AI, modelo e logs DEBUG
│ └── test/
│ └── java/com/spring_ai/test/
│ ├── BudgetingApplicationTests.java # Teste de carregamento de contexto Spring
│ ├── GeminiAiChatClientIT.java # Teste de integração com ChatClient
│ ├── GeminiChatModelIT.java # Teste de integração com GoogleGenAiChatModel
│ └── ToolCallingIT.java # Teste de integração com invocação de ferramentas (@Tool)
├── .env # Variáveis de ambiente locais (ignorado pelo Git)
├── .gitignore # Arquivos bloqueados no versionamento
└── build.gradle # Dependências e configuração do Gradle
Use o código com cuidado.

Pré-requisitos

• JDK 25 instalado e configurado no JAVA_HOME.
• Uma chave de API gratuita gerada no Google AI Studio.

Configuração do Ambiente

1. Crie o arquivo .env na raiz da pasta budgeting (mesmo nível do build.gradle):env
   GEMINI_API_KEY=sua_chave_api_aqui
   Use o código com cuidado.
   Nota: O arquivo .env está listado no .gitignore para evitar o envio acidental da chave para o GitHub.
2. Configure sua IDE para carregar o .env:
   • VS Code: Os arquivos .vscode/launch.json e .vscode/settings.json já estão configurados com "envFile": "${workspaceFolder}/.env" para rodar a aplicação (F5) e os testes automaticamente.
   • IntelliJ IDEA: Adicione a variável GEMINI_API_KEY nas configurações de execução (Run/Debug Configurations) e nas configurações do Gradle.

Endpoints Disponíveis

Com a aplicação em execução na porta 8080, você pode testar as duas abordagens do Spring AI:

1. Via ChatClient (API Fluente)

bash
curl "http://localhost:8080/chat/chat?prompt=Crie+uma+dica+de+orcamento"
Use o código com cuidado.

2. Via ChatModel (Direto no provedor)

bash
curl "http://localhost:8080/chat/chat-model?prompt=Ola+Gemini"
Use o código com cuidado.

Como Executar e Testar

Rodar a aplicação

Pelo VS Code, pressione F5 usando a configuração BudgetingApplication, ou execute via terminal dentro da pasta budgeting:
bash
export $(cat .env | xargs) && ./gradlew bootRun
Use o código com cuidado.

Rodar os testes de integração

Para executar toda a suíte de testes carregando o .env automaticamente:
bash
export $(cat .env | xargs) && ./gradlew test
Use o código com cuidado.
Para rodar um teste específico (como o de Tool Calling) com saída detalhada:
bash
export $(cat .env | xargs) && ./gradlew test --tests "com.spring_ai.test.ToolCallingIT" --info
Use o código com cuidado.
(No VS Code, você também pode clicar no ícone de Play na aba Testing ou na margem esquerda de qualquer classe de teste).
