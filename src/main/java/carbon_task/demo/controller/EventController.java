package carbon_task.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import carbon_task.demo.service.EventService;

@RestController
@RequestMapping("/api/events")
public class EventController {

    private final EventService service;

    public EventController(EventService service) {
        this.service = service;
    }

    @PostMapping("/ingest")
    public ResponseEntity<String> ingest(@RequestBody String rawJson,
                                         @RequestParam(defaultValue = "false") boolean simulateFailure) {

        service.process(rawJson, simulateFailure);
        return ResponseEntity.ok("Event received");
    }
}

