package lab.gods.minihotel.helper;

import java.time.LocalDateTime;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.fasterxml.uuid.Generators;

import lab.gods.minihotel.entity.ActivityLog;
import lab.gods.minihotel.entity.User;
import lab.gods.minihotel.repository.ActivityLogRepository;

@Component
public class LogHelper {
    @Autowired
    private ActivityLogRepository logRepository;

    // Create UUIDv7
    public String generateUUIDv7() {
        return Generators.timeBasedEpochGenerator().generate().toString();
    }

    // Function to write Log
    public void saveLog(User user, String action, String table, String targetId, String targetName) {
        ActivityLog log = new ActivityLog();
        log.setLogID(generateUUIDv7());
        log.setUser(user);
        log.setAction(action);
        log.setTargetTable(table);
        log.setTargetID(targetId);
        log.setTargetName(targetName);
        log.setTimeStamp(LocalDateTime.now());
        logRepository.save(log);
    }
}
