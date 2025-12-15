package com.example.gateway;

import org.springframework.beans.factory.annotation.Value;
import com.example.gateway.model.GenerateRequest;
import com.example.gateway.model.GenerateResponse;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Map;

@Service
public class AgentService {
    @Value("${agent.base-url}")
    private String agentBaseUrl;

    private final WebClient agent;

    public AgentService(WebClient agentWebClient) { this.agent = agentWebClient; }

    public Mono<GenerateResponse> generate(GenerateRequest req)
    {
          return agent.post()
          .uri(agentBaseUrl + "/generate")
          .contentType(MediaType.APPLICATION_JSON)
          .bodyValue(req)
          .retrieve()
          .bodyToMono(GenerateResponse.class);

    }
}
