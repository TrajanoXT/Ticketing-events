package dev.trajano.event_ticketing.service.auth;

import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class LoginAttemptService {
    private static final int MAX_ATTEMPTS = 3;
    private static final int BLOCK_MINUTES = 5;

    private final ConcurrentHashMap<String, AttemptData> attempts = new ConcurrentHashMap<>();

    public void loginFailed(String email){
        AttemptData data = attempts.getOrDefault(email, new AttemptData());
        data.increment();
        attempts.put(email, data);
    }

    public void loginSucceeded(String email){
        attempts.remove(email);
    }

    public boolean isBlocked(String email){
        AttemptData data = attempts.get(email);
        if (data == null) return false;

        if (data.blockedUntil!=null&&LocalDateTime.now().isAfter(data.blockedUntil)){
            attempts.remove(email);
            return false;
        }
        return data.count>=MAX_ATTEMPTS;
    }
    public long minutesUntilUnblock(String email){
        AttemptData data = attempts.get(email);
        if (data == null||data.blockedUntil==null) return 0;
        return Duration.between(LocalDateTime.now(), data.blockedUntil).toMinutes()+1;
    }

    private static class AttemptData {
        int count = 0;
        LocalDateTime blockedUntil = null;

        void increment() {
            count++;
            if (count >= MAX_ATTEMPTS) {
                blockedUntil = LocalDateTime.now().plusMinutes(BLOCK_MINUTES);
            }
        }
    }
}