package executor;

import java.util.HashMap;
import java.util.Map;

public class JobStrategyFactory {

    private final Map<String, JobStrategy> strategies = new HashMap<>();

    public JobStrategyFactory() {
        strategies.put("EMAIL", new EmailJobStrategy());
        strategies.put("DATA", new DataProcessingStrategy());
        strategies.put("REPORT", new ReportGenerationStrategy());
    }

    public JobStrategy getStrategy(String type) {
        return strategies.get(type);
    }
}
