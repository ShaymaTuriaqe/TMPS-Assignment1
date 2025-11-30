package executor;

import connections.Connection;
import job.Job;

public class DataProcessingStrategy implements JobStrategy {

    @Override
    public void execute(Job job, Connection conn) {
        System.out.println("[DataJob] Processing data: " + job.getName());
        conn.executeQuery("SELECT * FROM source_table WHERE job_id = '" + job.getId() + "'");
        conn.executeQuery("INSERT INTO processed_results (job_id) VALUES ('" + job.getId() + "')");
    }
}
