package carbon_task.demo.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import carbon_task.demo.model.ProcessingLog;
import java.util.UUID;

public interface ProcessingLogRepository extends JpaRepository<ProcessingLog, UUID> {

}