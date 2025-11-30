package executor;

import connections.Connection;
import job.Job;

public interface JobStrategy {
    void execute(Job job, Connection conn);
}
