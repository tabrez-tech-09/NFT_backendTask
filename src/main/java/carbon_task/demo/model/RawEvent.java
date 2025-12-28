package carbon_task.demo.model;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Data
public class RawEvent {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(columnDefinition = "json")
    private String rawJson;

    private LocalDateTime receivedAt;

    private String status;   // RECEIVED, FAILED, PROCESSED
}
