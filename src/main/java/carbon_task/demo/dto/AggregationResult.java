package carbon_task.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AggregationResult {
    private String client;
    private String metric;
    private Long totalAmount;
    private Long count;
}
