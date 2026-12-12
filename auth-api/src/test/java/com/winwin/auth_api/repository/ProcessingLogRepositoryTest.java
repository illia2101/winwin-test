package com.winwin.auth_api.repository;

import com.winwin.auth_api.entity.ProcessingLog;
import com.winwin.auth_api.entity.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;


@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class ProcessingLogRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ProcessingLogRepository processingLogRepository;

    @Test

    void testLogs(){
        User user = new User();
        user.setUsername("testuser");
        user.setEmail("test@example.com");
        user.setPasswordHash("hashed_password");

        userRepository.save(user);

        ProcessingLog processingLog1 = new ProcessingLog();
        processingLog1.setUser(user);
        processingLog1.setInputText("test");
        processingLog1.setOutputText("test");
        processingLogRepository.save(processingLog1);

        ProcessingLog processingLog2 = new ProcessingLog();
        processingLog2.setUser(user);
        processingLog2.setInputText("test1");
        processingLog2.setOutputText("test1");

        processingLogRepository.save(processingLog2);

        List<ProcessingLog> logs = processingLogRepository.findByUser(user);

        assertEquals(2, logs.size());
    }

}
