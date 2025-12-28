package carbon_task.demo.model;

import jakarta.persistence.Entity;
import lombok.Data;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Data
public class ProcessingLog {

    @Id
    @GeneratedValue
    private UUID id;

    private UUID eventId;
    private String stage;
    private Boolean success;
    private String error;
    private LocalDateTime time;
}
