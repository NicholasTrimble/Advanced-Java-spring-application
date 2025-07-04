package edu.wgu.d387_sample_code.rest;

import edu.wgu.d387_sample_code.service.TranslationService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/welcome")
@CrossOrigin
public class WelcomeController {

    private final TranslationService translationService;

    public WelcomeController(TranslationService translationService) {
        this.translationService = translationService;
    }

    @GetMapping
    public Map<String, String> getWelcomeMessages() {
        return translationService.getWelcomeMessages();
    }
}