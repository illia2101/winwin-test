package com.winwin.auth_api.service;

import com.winwin.auth_api.dto.ProcessRequest;
import com.winwin.auth_api.dto.ProcessResponse;
import com.winwin.auth_api.dto.DataApiResponse;
import com.winwin.auth_api.entity.ProcessingLog;
import com.winwin.auth_api.entity.User;
import com.winwin.auth_api.repository.ProcessingLogRepository;
import com.winwin.auth_api.repository.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.UUID;

@Service
public class ProcessingService {

    private final RestClient restClient;
    private final String internalToken;
    private final ProcessingLogRepository processingLogRepository;
    private final UserRepository userRepository;

    public ProcessingService(
            RestClient restClient,
            @Value("${internal.token}") String internalToken, ProcessingLogRepository processingLogRepository, UserRepository userRepository) {

        this.restClient = restClient;
        this.internalToken = internalToken;
        this.processingLogRepository = processingLogRepository;
        this.userRepository = userRepository;
    }

    public ProcessResponse processText(ProcessRequest request, UUID userId) {

        DataApiResponse dataApiResponse = restClient
                .post()
                .uri("/api/transform")
                .header("X-Internal-Token", internalToken)
                .body(request)
                .retrieve()
                .body(DataApiResponse.class);
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        ProcessingLog log = new ProcessingLog();
        log.setUser(user);
        log.setInputText(request.getText());
        log.setOutputText(dataApiResponse.getResult());

        processingLogRepository.save(log);

        return new ProcessResponse(dataApiResponse.getResult());
    }
}