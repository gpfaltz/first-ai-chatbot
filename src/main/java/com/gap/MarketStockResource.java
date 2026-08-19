package com.gap;

import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

/**
 * REST resource exposing the market‑stock chatbot service.
 *
 * <p>
 * The resource delegates all chat interactions to {@link MarketStockAssistant}.
 * It accepts plain text messages and returns plain text responses, suitable for
 * lightweight clients such as web or mobile front‑ends.
 * </p>
 *
 * @author
 * @since 1.0
 */
@Path("/market-stock")
@Consumes(MediaType.TEXT_PLAIN)
@Produces(MediaType.TEXT_PLAIN)
public class MarketStockResource {

	@Inject
	MarketStockAssistant assistant;

	/**
	 * Handles a POST request containing a user message and returns the AI
	 * assistant’s reply.
	 *
	 * @param userMessage the raw text of the user’s query
	 * @return the assistant’s plain‑text response
	 * @throws IllegalArgumentException if {@code userMessage} is {@code null} or
	 *                                  empty
	 *
	 * @example
	 * 
	 *          <pre>
	 * POST /market-stock
	 * Content-Type: text/plain
	 *
	 * What is the dividend yield of VALE3?
	 *
	 * Response:
	 * The dividend yield of VALE3 is 4.2% as of the latest quarter.
	 *          </pre>
	 */
	@POST
	public String chat(String userMessage) {
		return assistant.chat(userMessage);
	}
}
