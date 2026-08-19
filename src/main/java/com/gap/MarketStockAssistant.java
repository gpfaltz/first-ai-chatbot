package com.gap;

/**
 * AI service contract for market‑stock queries.
 *
 * <p>The interface is annotated with {@link RegisterAiService} so that
 * LangChain4j generates a concrete implementation backed by the configured
 * language model (e.g., Ollama). The implementation is registered as a
 * CDI bean, making it injectable into the REST resource.
 */

import io.quarkiverse.langchain4j.RegisterAiService;
import jakarta.enterprise.context.ApplicationScoped;

@RegisterAiService
@ApplicationScoped
public interface MarketStockAssistant {

	String chat(String userMessage);
}
