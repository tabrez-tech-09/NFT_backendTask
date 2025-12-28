package carbon_task.demo.service;

import java.time.Instant;
import java.util.List;

import org.springframework.stereotype.Service;

import carbon_task.demo.dto.AggregationResult;
import carbon_task.demo.repository.NormalizedEventRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AggregationService {

    private final NormalizedEventRepository repo;

    public List<AggregationResult> getStats(String client, Instant from, Instant to) {
        return repo.aggregate(client, from, to).stream()
            .map(r -> new AggregationResult(client, client, null, null
            )).toList();
    }
}
