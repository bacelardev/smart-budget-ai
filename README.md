# Budgeting AI — Assistente Financeiro com Spring Boot e Spring AI

Projeto desenvolvido a partir do desafio final de Spring AI da DIO. A aplicação combina uma API REST tradicional com um assistente financeiro capaz de interpretar texto ou áudio, executar casos de uso Java por meio de **Tool Calling** e devolver respostas em texto ou voz.

## O que o projeto faz

- Registra transações financeiras.
- Lista todas as transações.
- Filtra transações por categoria.
- Calcula quantidade e total gasto por categoria.
- Recebe comandos em texto usando Spring AI.
- Recebe áudio, transcreve com OpenAI, decide qual ferramenta Java executar e gera uma resposta em MP3.
- Valida descrição, categoria e valor antes de persistir.
- Persiste os dados em MySQL.
- Possui testes unitários para domínio e casos de uso.

## Evoluções implementadas em relação ao projeto-base

1. **Resumo financeiro por categoria** com uma nova Tool (`get-category-summary`).
2. **Validações de domínio**, impedindo descrição vazia e valores menores ou iguais a zero.
3. **Mais categorias financeiras**, facilitando comandos reais.
4. **Consulta de todas as transações**.
5. **Endpoint de IA por texto**, permitindo testar Tool Calling sem precisar gravar áudio.
6. **Separação do código de IA** em `FinancialAssistantService` e `AiConfiguration`.
7. **Tratamento centralizado de erros** com `@RestControllerAdvice`.
8. **Data de criação da transação** para melhorar auditoria.
9. **Conversão correta de centavos para reais** nas respostas.
10. **Testes unitários** sem dependência de banco ou API externa.

## Tecnologias

- Java 21
- Spring Boot 4.1.1
- Spring AI 2.0.0
- Spring Web
- Spring Data JPA
- Bean Validation
- MySQL
- Docker Compose
- OpenAI Chat Model
- Whisper / Transcription
- OpenAI Text-to-Speech
- JUnit 5
- Gradle

## Arquitetura

```text
src/main/java/com/bacelar/budgetingai
├── application
│   ├── input
│   ├── output
│   ├── PersistTransactionUseCase
│   ├── ListAllTransactionsUseCase
│   ├── ListTransactionsByCategoryUseCase
│   └── GetCategorySummaryUseCase
├── domain
│   ├── Category
│   ├── Transaction
│   ├── TransactionId
│   └── TransactionRepository
└── infrastructure
    ├── ai
    │   ├── AiConfiguration
    │   └── FinancialAssistantService
    ├── http
    │   ├── request
    │   ├── response
    │   ├── TransactionController
    │   ├── AssistantController
    │   └── ApiExceptionHandler
    └── persistence
        ├── entity
        └── repository
```

O domínio não conhece MySQL, HTTP ou OpenAI. Os casos de uso dependem do contrato `TransactionRepository`, enquanto a infraestrutura implementa esse contrato usando JPA.

## Fluxo da IA

```text
Áudio
  ↓
TranscriptionModel
  ↓
Texto
  ↓
ChatClient
  ↓
Tool Calling
  ↓
Caso de uso Java
  ↓
Repository / MySQL
  ↓
Resposta textual
  ↓
TextToSpeechModel
  ↓
MP3
```

Para comandos de texto, o fluxo começa diretamente no `ChatClient`.

## Tools disponíveis para a IA

- `persist-transaction`: registra uma transação.
- `list-transactions-by-category`: lista transações de uma categoria.
- `list-all-transactions`: lista todas as transações.
- `get-category-summary`: calcula quantidade e total de uma categoria.

A IA interpreta a intenção, mas **as regras e operações reais continuam sendo executadas pelo Java**.

## Pré-requisitos

- JDK 21
- Docker Desktop (recomendado para o MySQL)
- Gradle 9.x instalado ou um Gradle Wrapper gerado localmente
- Chave da API da OpenAI para os endpoints de IA

> Os endpoints REST de transações e os testes unitários não precisam chamar a OpenAI. A aplicação completa, porém, cria os beans do Spring AI e requer `OPENAI_API_KEY` para inicialização normal.

## Configuração

No Windows PowerShell:

```powershell
$env:OPENAI_API_KEY="sua-chave"
```

No Linux/macOS:

```bash
export OPENAI_API_KEY="sua-chave"
```

As demais configurações possuem valores padrão. Consulte `.env.example`.

## Banco de dados

Suba o MySQL:

```bash
docker compose up -d
```

Configuração padrão:

- Banco: `budgeting`
- Host: `localhost`
- Porta: `3307`
- Usuário: `app`
- Senha: `app`

## Executando

### Opção 1 — Gradle local

Com Gradle instalado:

```bash
gradle bootRun
```

Para gerar o Gradle Wrapper uma vez:

```bash
gradle wrapper
```

Depois disso:

Windows:

```powershell
.\gradlew.bat bootRun
```

Linux/macOS:

```bash
./gradlew bootRun
```

### Opção 2 — Docker, sem Gradle local

Com `OPENAI_API_KEY` definida no terminal:

```bash
docker compose -f compose-full.yml up --build
```

Essa opção constrói a aplicação em uma imagem com Gradle e Java 21 e sobe também o MySQL.

## Testes

```bash
gradle test
```

Os testes atuais verificam:

- criação de transação válida;
- rejeição de valor zero ou negativo;
- rejeição de descrição vazia;
- persistência pelo caso de uso;
- conversão de centavos para reais;
- cálculo do resumo por categoria.

## Endpoints REST

### Criar transação

`POST /api/transactions`

```json
{
  "description": "Almoço no restaurante",
  "category": "FOOD",
  "amountInCents": 3590
}
```

O valor `3590` representa **R$ 35,90**.

### Listar todas

`GET /api/transactions`

### Listar por categoria

`GET /api/transactions/category/FOOD`

### Resumo da categoria

`GET /api/transactions/category/FOOD/summary`

Exemplo de resposta:

```json
{
  "category": "FOOD",
  "transactionCount": 2,
  "totalAmount": 42.50
}
```

## IA por texto

`POST /api/assistant/text`

```json
{
  "message": "Gastei 35 reais em um almoço"
}
```

Depois você pode perguntar:

```json
{
  "message": "Quanto eu gastei com alimentação?"
}
```

A IA deverá selecionar a Tool adequada e consultar os dados reais da aplicação.

## IA por áudio

`POST /api/assistant/audio`

Tipo: `multipart/form-data`

Campo:

```text
file = seu-audio.mp3
```

Exemplo com cURL:

```bash
curl -X POST http://localhost:8080/api/assistant/audio \
  -F "file=@comando.mp3" \
  --output resposta-financeira.mp3
```

O endpoint:

1. transcreve o áudio;
2. envia a mensagem ao `ChatClient`;
3. permite que o modelo execute as Tools Java;
4. gera uma resposta textual;
5. converte a resposta para MP3.

## Categorias

```text
GROCERIES
PHARMA
AUTO
FOOD
TRANSPORT
HOUSING
ENTERTAINMENT
EDUCATION
OTHER
```

## Exemplos de comandos para testar

```text
"Gastei 80 reais no supermercado."
"Paguei 32 reais em um almoço."
"Gastei 25 reais de Uber."
"Liste minhas despesas com alimentação."
"Quanto eu gastei com alimentação?"
"Quantas compras de supermercado eu tenho?"
"Mostre minhas transações."
```

## O que aprendi com o desafio

O principal aprendizado é que a IA não deve substituir a regra de negócio. O modelo interpreta a intenção do usuário e escolhe uma ferramenta, mas a validação, persistência e consulta continuam sendo responsabilidades da aplicação Java.

Também foi possível praticar separação de responsabilidades, Repository Pattern, casos de uso, REST, JPA, validação, Stream API, testes unitários e integração com modelos de IA usando Spring AI.

## Projeto-base

Este projeto foi inspirado no módulo `05-spring-ai` da trilha `dio-spring-boot-learning-track`, da Digital Innovation One, e evoluído como entrega própria do desafio.
