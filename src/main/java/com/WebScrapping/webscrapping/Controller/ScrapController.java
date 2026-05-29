package com.WebScrapping.webscrapping.Controller;

import com.WebScrapping.webscrapping.Service.ScraperService;
import com.WebScrapping.webscrapping.model.ScrapeResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
public class ScrapController {

    private final ScraperService scraperService;

    public ScrapController(ScraperService scraperService) {
        this.scraperService = scraperService;
    }

    @GetMapping("/api/scrape")
    public ScrapeResponse scrap(@RequestParam String url) throws IOException {
        return scraperService.webScrap(url);
    }
}