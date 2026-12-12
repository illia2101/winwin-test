package com.winwin.dataapi.dto;

public class TransformResponse {
    private String result;

    public TransformResponse(String text) {
        this.result = text;
    }
    public String getResult() {
        return result;
    }
    public void setResult(String result) {
        this.result = result;
    }
}
