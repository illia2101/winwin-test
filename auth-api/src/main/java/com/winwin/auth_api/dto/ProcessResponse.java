package com.winwin.auth_api.dto;

public class ProcessResponse {
    private String result;

    public ProcessResponse(String text) {
        this.result = text;
    }
    public String getResult() {
        return result;
    }
    public void setResult(String result) {
        this.result = result;
    }
}
