package com.winwin.dataapi.controller;

import com.winwin.dataapi.dto.TransformRequest;
import com.winwin.dataapi.dto.TransformResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class TransformController {
    @Value("${internal.token}")
    private String internalToken;

    @PostMapping("/transform")
    public ResponseEntity<TransformResponse> transform(
            @RequestHeader(value = "X-Internal-Token", required = false) String token,
            @RequestBody TransformRequest transformRequest) {
        if (token == null || !internalToken.equals(token)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        String reversed = new StringBuilder(transformRequest.getText()).reverse().toString();
        TransformResponse response = new TransformResponse(reversed.toUpperCase());
        return ResponseEntity.ok(response);
    }
}
