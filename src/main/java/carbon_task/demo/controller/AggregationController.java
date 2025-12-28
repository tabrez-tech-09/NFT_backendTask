package carbon_task.demo.controller;

import java.time.Instant;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import carbon_task.demo.service.AggregationService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/aggregate")
@RequiredArgsConstructor
public class AggregationController {

    private final AggregationService service;

    @GetMapping
    public List<carbon_task.demo.dto.AggregationResult> aggregate(
        @RequestParam(required = false) String client,
        @RequestParam Instant from,
        @RequestParam Instant to) {

        return service.getStats(client, from, to);
    }
}

