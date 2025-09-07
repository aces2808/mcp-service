package com.sudocode.arrow.infrastructure.port;

import com.sudocode.arrow.core.model.Mcp;
import com.sudocode.arrow.core.usecase.McpUserRetrieve;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.web.reactive.function.client.WebClient;

@Slf4j
public class McpUserRetrievePort implements McpUserRetrieve {

    private WebClient webClient;

    public McpUserRetrievePort(WebClient webClient) {
        this.webClient = webClient;
    }

    @Tool(name = "Find_user_by_Id", description = "Finds a user by their ID")
    @Override
    public Mcp findById(@ToolParam(description = "Id") String id) {
        log.info("Retrieving user by ID {}", id);
        return webClient.get()
                .uri("/api/user/{id}", id)
                .retrieve()
                .bodyToMono(Mcp.class)
                .doOnNext(mcp -> log.info("Found MCP User: {}", mcp))
                .block();
    }

}
