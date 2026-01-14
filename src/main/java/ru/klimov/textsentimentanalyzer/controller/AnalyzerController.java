package ru.klimov.textsentimentanalyzer.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.klimov.textsentimentanalyzer.service.AnalyzerService;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class AnalyzerController {

    @GetMapping("/sentiment")
    public Map<String, String> sentiment(@RequestParam("text") String text) {
        return AnalyzerService.analyzeSentiment(text);
    }
}
