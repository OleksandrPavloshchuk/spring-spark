package tutorial.spark.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import tutorial.spark.service.AnalyticsService;
import tutorial.spark.service.CityCountResult;

import java.io.IOException;
import java.util.List;

@RestController
public class AnalyticsController {

    private final AnalyticsService service;

    public AnalyticsController(AnalyticsService service) {
        this.service = service;
    }

    @GetMapping("/countByCity")
    public ResponseEntity<List<CityCountResult>> aggregate() throws IOException {
        return ResponseEntity.ok(service.getCountByCity());
    }
}