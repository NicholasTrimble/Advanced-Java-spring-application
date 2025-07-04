package edu.wgu.d387_sample_code.service;

import org.springframework.stereotype.Service;
import java.util.*;
import java.util.concurrent.*;

@Service
public class TranslationService {

    public Map<String, String> getWelcomeMessages() {
        Map<String, String> messages = new ConcurrentHashMap<>();
        ExecutorService executor = Executors.newFixedThreadPool(2);


        executor.execute(() -> {
            messages.put("english",
                    ResourceBundle.getBundle("messages", Locale.ENGLISH)
                            .getString("welcome.message"));
        });


        executor.execute(() -> {
            messages.put("french",
                    ResourceBundle.getBundle("messages", Locale.FRENCH)
                            .getString("welcome.message"));
        });

        executor.shutdown();
        try {
            executor.awaitTermination(1, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        return messages;
    }
}