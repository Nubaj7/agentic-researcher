package com.example.gateway.model;

import javax.validation.constraints.*;

public class GenerateRequest {
    @NotBlank @Size(min = 3, max = 200)
    private String topic;
    @Min(2) @Max(6)
    private int depth = 2;

    public String getTopic() { return topic; }
    public void setTopic(String topic) { this.topic = topic; }
    public int getDepth() { return depth; }
    public void setDepth(int depth) { this.depth = depth; }

}
