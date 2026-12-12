package com.winwin.auth_api.repository;

import com.winwin.auth_api.entity.ProcessingLog;
import com.winwin.auth_api.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ProcessingLogRepository extends JpaRepository<ProcessingLog, UUID> {
    List<ProcessingLog> findByUser(User user);
    int countByUser(User user);
}
