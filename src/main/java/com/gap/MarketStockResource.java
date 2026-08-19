package com.gap;

/**
 * REST resource exposing the market‑stock chatbot service.
 *
 * <p>The resource delegates all chat interactions to {@link MarketStockAssistant}.
 * It accepts plain text messages and returns plain text responses, suitable for
 * lightweight clients such as web or mobile front‑ends.
 */

import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/market-stock")
@Consumes(MediaType.TEXT_PLAIN)
@Produces(MediaType.TEXT_PLAIN)
public class MarketStockResource {

	@Inject
	MarketStockAssistant assistant;

	@POST
	public String chat(String userMessage) {
		return assistant.chat(userMessage);
	}

}
