package com.example.gateway.model;

import java.util.List;
import java.util.Map;

public class GenerateResponse {
    private String markdown;
    private List<Map<String,Object>> citations;

    public String getMarkdown() { return markdown; }
    public void setMarkdown(String markdown) { this.markdown = markdown; }
    public List<Map<String, Object>> getCitations() { return citations; }
    public void setCitations(List<Map<String, Object>> citations) { this.citations = citations; }
}
