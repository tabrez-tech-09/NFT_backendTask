package carbon_task.demo.model;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;
import java.time.Instant;
import java.util.UUID;

@Entity
@Data
public class NormalizedEvent {

    @Id
    @GeneratedValue
    private UUID id;

    private String clientId;
    private String metric;
    private Integer amount;
    private Instant timestamp;

    @Column(unique = true)
    private String fingerprint;
}
