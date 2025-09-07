package com.sudocode.arrow.config;

import com.sudocode.arrow.infrastructure.port.McpUserRetrievePort;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class McpConfig {


    @Bean(name = "webClient")
    public WebClient webClient() {
        return WebClient.builder().baseUrl("http://localhost:8082").build();
    }

    @Bean
    public McpUserRetrievePort userRetrieve() {
        return new McpUserRetrievePort(webClient());
    }

    @Bean
    public ToolCallbackProvider toolCallbackProvider(McpUserRetrievePort userRetrieve) {
        return MethodToolCallbackProvider.builder().toolObjects(userRetrieve).build();
    }

}
