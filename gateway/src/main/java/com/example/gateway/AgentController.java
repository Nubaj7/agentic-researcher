package com.example.gateway;

import com.example.gateway.model.GenerateRequest;
import com.example.gateway.model.GenerateResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api")
public class AgentController {
    private final AgentService service;
    public AgentController(AgentService service) { this.service = service; }

    @CrossOrigin(origins = "http://localhost:4200")
    @PostMapping("/research")
    public Mono<ResponseEntity<GenerateResponse>> research(@Validated @RequestBody GenerateRequest req)
    {
       return service.generate(req).map(ResponseEntity::ok);
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() { return ResponseEntity.ok("ok");  }

}
