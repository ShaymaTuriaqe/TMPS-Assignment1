package executor;

import connections.Connection;
import job.Job;

public class JobExecutor {

    private final JobStrategyFactory strategyFactory;

    public JobExecutor(JobStrategyFactory factory) {
        this.strategyFactory = factory;
    }

    public void execute(Job job, Connection conn) {
        JobStrategy strategy = strategyFactory.getStrategy(job.getType());
        if (strategy != null) {
            strategy.execute(job, conn);
        } else {
            System.out.println("Unknown job type: " + job.getType());
        }
    }
}
