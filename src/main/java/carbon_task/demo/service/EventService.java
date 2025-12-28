package carbon_task.demo.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import carbon_task.demo.model.NormalizedEvent;
import carbon_task.demo.model.ProcessingLog;
import carbon_task.demo.model.RawEvent;
import carbon_task.demo.repository.NormalizedEventRepository;
import carbon_task.demo.repository.ProcessingLogRepository;
import carbon_task.demo.repository.RawEventRepository;
import carbon_task.demo.util.EventNormalizer;
import carbon_task.demo.util.FingerprintUtil;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EventService {

    private final RawEventRepository rawRepo;
    private final NormalizedEventRepository normRepo;
    private final ProcessingLogRepository logRepo;

    public void process(String rawJson, boolean simulateFailure) {

        RawEvent raw = new RawEvent();
        raw.setRawJson(rawJson);
        raw.setReceivedAt(LocalDateTime.now());
        raw.setStatus("RECEIVED");
        rawRepo.save(raw);

        try {
            NormalizedEvent normalized = EventNormalizer.normalize(rawJson);

            String fingerprint = FingerprintUtil.generate(normalized);
            normalized.setFingerprint(fingerprint);

            if (normRepo.findByFingerprint(fingerprint).isPresent())
                return;   // dedup

            if (simulateFailure) throw new RuntimeException("Simulated DB failure");

            normRepo.save(normalized);
            raw.setStatus("PROCESSED");
            rawRepo.save(raw);

        } catch (Exception e) {
            raw.setStatus("FAILED");
            rawRepo.save(raw);

            ProcessingLog log = new ProcessingLog();
            log.setEventId(raw.getId());
            log.setStage("PROCESSING");
            log.setSuccess(false);
            log.setError(e.getMessage());
            log.setTime(LocalDateTime.now());
            logRepo.save(log);
        }
    }
}
