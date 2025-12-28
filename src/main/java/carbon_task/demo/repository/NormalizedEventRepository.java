package carbon_task.demo.repository;

import carbon_task.demo.model.NormalizedEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface NormalizedEventRepository extends JpaRepository<NormalizedEvent, UUID> {

    Optional<NormalizedEvent> findByFingerprint(String fingerprint);

    @Query("""
        SELECT n.clientId, n.metric, SUM(n.amount), COUNT(n)
        FROM NormalizedEvent n
        WHERE (:client IS NULL OR n.clientId = :client)
          AND n.timestamp BETWEEN :from AND :to
        GROUP BY n.clientId, n.metric
    """)
    List<Object[]> aggregate(@Param("client") String client,
                             @Param("from") Instant from,
                             @Param("to") Instant to);
}

