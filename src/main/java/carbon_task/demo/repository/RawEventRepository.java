package carbon_task.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import carbon_task.demo.model.RawEvent;
import java.util.UUID;

public interface RawEventRepository extends JpaRepository<RawEvent, UUID> {
    
}
