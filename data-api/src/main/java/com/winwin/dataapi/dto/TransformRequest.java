package com.winwin.dataapi.dto;

import jakarta.validation.constraints.NotBlank;

public class TransformRequest {
    @NotBlank
    private String text;

    public TransformRequest(String text)
    {
        this.text = text;
    }
    public TransformRequest()
    {}
    public String getText() {
        return text;
    }
    public void setText(String text) {
        this.text = text;
    }
}
