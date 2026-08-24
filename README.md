> 📖 **Read the full article on Medium:** [From Concept to Practice: Building Your First AI Chatbot with Java, Quarkus, and Ollama](https://medium.com/@gpfaltz/from-concept-to-practice-building-your-first-ai-chatbot-with-java-quarkus-and-ollama-d91969088cd2)

# first-ai-chatbot

This project uses Quarkus, the Supersonic Subatomic Java Framework.

If you want to learn more about Quarkus, please visit its website: <https://quarkus.io/>.

## Running the application in dev mode

You can run your application in dev mode that enables live coding using:

```shell script
./mvnw quarkus:dev
```

> **_NOTE:_**  Quarkus now ships with a Dev UI, which is available in dev mode only at <http://localhost:8080/q/dev/>.

## Packaging and running the application

The application can be packaged using:

```shell script
./mvnw package
```

It produces the `quarkus-run.jar` file in the `target/quarkus-app/` directory.
Be aware that it’s not an _über-jar_ as the dependencies are copied into the `target/quarkus-app/lib/` directory.

The application is now runnable using `java -jar target/quarkus-app/quarkus-run.jar`.

If you want to build an _über-jar_, execute the following command:

```shell script
./mvnw package -Dquarkus.package.jar.type=uber-jar
```

The application, packaged as an _über-jar_, is now runnable using `java -jar target/*-runner.jar`.

## Creating a native executable

You can create a native executable using:

```shell script
./mvnw package -Dnative
```

Or, if you don't have GraalVM installed, you can run the native executable build in a container using:

```shell script
./mvnw package -Dnative -Dquarkus.native.container-build=true
```

You can then execute your native executable with: `./target/first-ai-chatbot-1.0.0-SNAPSHOT-runner`

If you want to learn more about building native executables, please consult <https://quarkus.io/guides/maven-tooling>.

## Related Guides

- REST ([guide](https://quarkus.io/guides/rest)): Build RESTful web services and APIs using Jakarta REST (formerly JAX-RS)
- SmallRye OpenAPI ([guide](https://quarkus.io/guides/openapi-swaggerui)): Generate OpenAPI schemas and serve Swagger UI for REST API documentation
- LangChain4j Ollama ([guide](https://docs.quarkiverse.io/quarkus-langchain4j/dev/guide-ollama.html)): Provides the basic integration of Ollama with LangChain4j

## Branch Overview

- **master** – Core chatbot that answers IBOVESPA stock questions using LangChain4j and Ollama. The application exposes a REST endpoint `/market-stock` that forwards user text to the AI service. The AI service is defined by `MarketStockAssistant` and is automatically implemented by LangChain4j.
- **first-ai-chatbot-without-context** – Minimal implementation that only forwards user queries to the model without any context or RAG. It demonstrates the bare‑bones LangChain4j integration.
- **first-ai-chatbot-with-context** – Adds contextual data (e.g., recent stock prices) to the prompt. The `MarketStockAssistant` implementation in this branch injects a `StockContextProvider` that supplies the latest market data, which is then concatenated to the user message before sending it to the model.
- **first-ai-chatbot-with-context-and-rag** – Extends the contextual branch with Retrieval‑Augmented Generation (RAG). A `DocumentRetriever` fetches relevant documents from an external source (e.g., a CSV of historical prices) and the assistant uses them to generate more accurate answers.


## Running Each Branch

- **master** – Checkout the branch and run the application in dev mode:
  ```shell
  git checkout master
  ./mvnw quarkus:dev
  ```
  The REST endpoint is available at `http://localhost:8080/market-stock`.

- **first-ai-chatbot-without-context** – Minimal branch. Checkout and run dev mode. No additional steps.

- **first-ai-chatbot-with-context** – The branch adds a context provider. After checking out, run the same dev command. No extra configuration is required; the context provider reads data from @SystemMessage present in the MarketStockAssistant file.

- **first-ai-chatbot-with-context-and-rag** – This branch includes a RAG component. After checking out, run dev mode. Ensure the `rag-config.yaml` is present in `src/main/resources/`. The endpoint remains the same.


## Provided Code

### REST

Easily start your REST Web Services

[Related guide section...](https://quarkus.io/guides/getting-started-reactive#reactive-jax-rs-resources)