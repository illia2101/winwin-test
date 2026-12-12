package com.winwin.auth_api.dto;

import jakarta.validation.constraints.NotBlank;

public class ProcessRequest {
    @NotBlank
    private String text;

    public ProcessRequest(String text)
    {
        this.text = text;
    }
    public ProcessRequest()
    {}
    public String getText() {
        return text;
    }
    public void setText(String text) {
        this.text = text;
    }
}
