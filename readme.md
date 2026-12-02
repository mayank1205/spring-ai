# Spring AI Playground

A Spring Boot REST application demonstrating chat and generative AI patterns with Spring AI. It includes OpenAI-backed chat clients, conversation memory, streaming, structured output, prompt templates, tool calls, and retrieval/web-search examples.

## What’s included

- Standard and open-ended chat, plus streamed responses
- Chat memory backed by JDBC and H2
- Structured responses as a bean, list, or map
- Prompt templates and prompt stuffing
- Help-desk and local-time tool integrations
- Qdrant-backed vector-store configuration and HR policy document
- Tavily-backed web-search chat
- Optional token-usage audit advisor

## Requirements

- Java 17 or later
- Docker Desktop (for the Qdrant and Redis services in `compose.yaml`)
- An OpenAI API key
- A Tavily API key for the web-search chat route

The project uses the Maven Wrapper, so a separate Maven installation is not required.

## Configure

The application reads its configuration from `src/main/resources/application.properties`. Provide your API keys as environment variables rather than committing secrets:

**PowerShell**

```powershell
$env:SPRING_AI_OPENAI_API_KEY = "your-openai-api-key"
$env:TAVILY_SEARCH_API_KEY = "your-tavily-api-key"
```

**macOS/Linux**

```bash
export SPRING_AI_OPENAI_API_KEY="your-openai-api-key"
export TAVILY_SEARCH_API_KEY="your-tavily-api-key"
```

The datasource URL currently points to a machine-specific Windows path. Before running on another machine or operating system, override `SPRING_DATASOURCE_URL` with a writable H2 file location (for example, `jdbc:h2:file:./data/chatmemory;AUTO_SERVER=true`) or update `spring.datasource.url` in `application.properties`. Configure the datasource username and password there as appropriate for your environment.

## Run

From the project root, start the application:

```powershell
.\mvnw.cmd spring-boot:run
```

On macOS/Linux:

```bash
./mvnw spring-boot:run
```

Spring Boot's Docker Compose integration uses `compose.yaml` to start Qdrant and Redis. The application listens on `http://localhost:8080` by default. The H2 console is available at `http://localhost:8080/h2-console`.

## API examples

All routes below are `GET` endpoints. Replace spaces in query values with URL encoding (or quote the URL in your shell).

| Route | Inputs | Purpose |
| --- | --- | --- |
| `/api/chat?message=...` | `message` | IT help-desk chat |
| `/api/open-chat?message=...` | `message` | General chat |
| `/api/chat-memory?message=...` | `message`, `username` header | Chat with conversation memory |
| `/api/stream?message=...` | `message` | Stream a chat response |
| `/api/email?customerName=...&customerMessage=...` | `customerName`, `customerMessage` | Generate an email response from a prompt template |
| `/api/prompt-stuffing?message=...` | `message` | Chat using a system prompt template |
| `/api/chat-bean?message=...` | `message` | Return structured bean output |
| `/api/chat-list?message=...` | `message` | Return structured list output |
| `/api/chat-bean-list?message=...` | `message` | Return a list of structured beans |
| `/api/chat-map?message=...` | `message` | Return structured map output |
| `/api/tools/help-desk?message=...` | `message`, `username` header | Help-desk chat with tools and conversation memory |
| `/api/tools/local-time?message=...` | `message`, `username` header | Chat with the local-time tool |
| `/api/rag/random/chat?message=...` | `message`, `username` header | Memory-enabled chat |
| `/api/rag/document/chat?message=...` | `message`, `username` header | Memory-enabled chat |
| `/api/rag/web-search/chat?message=...` | `message`, `username` header | Web-search chat with conversation memory |

Example:

```bash
curl -G "http://localhost:8080/api/chat" --data-urlencode "message=How do I reset my password?"
```

In PowerShell, use `curl.exe` to avoid the built-in `curl` alias.

Routes that require a `username` header can be called like this:

```bash
curl -G "http://localhost:8080/api/chat-memory" \
  -H "username: alex" \
  --data-urlencode "message=Remember that I prefer email updates."
```

The `/api/rag/random/chat` and `/api/rag/document/chat` routes currently use chat memory; their vector-search/retrieval sections are commented out. `/api/rag/web-search/chat` is the route configured for Tavily web search.

## Test

Run the test suite with:

```powershell
.\mvnw.cmd test
```

On macOS/Linux, use `./mvnw test`.

## Project layout

```text
src/main/java/com/mayank/springai/
  config/       Chat client, memory, vector-store, and tool configuration
  controller/   REST endpoints
  rag/          Document loading, PII masking, and web-search retrieval
  tools/        Chat tools
src/main/resources/
  prompt-templates/
  application.properties
```