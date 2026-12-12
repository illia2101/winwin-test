package com.winwin.auth_api.controller;

import com.winwin.auth_api.dto.ProcessRequest;
import com.winwin.auth_api.dto.ProcessResponse;
import com.winwin.auth_api.entity.User;
import com.winwin.auth_api.service.ProcessingService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class ProcessingController {

    private final ProcessingService processingService;

    public ProcessingController(ProcessingService processingService) {
        this.processingService = processingService;
    }

    @PostMapping("/process")
    public ResponseEntity<ProcessResponse> process(
            @Valid @RequestBody ProcessRequest request, Authentication authentication) {

        User user = (User) authentication.getPrincipal();

        ProcessResponse response = processingService.processText(
                request,
                user.getId()
        );

        return ResponseEntity.ok(response);
    }
}