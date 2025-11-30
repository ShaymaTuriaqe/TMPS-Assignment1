package executor;

import connections.Connection;
import job.Job;

public class EmailJobStrategy implements JobStrategy {

    @Override
    public void execute(Job job, Connection conn) {
        System.out.println("[EmailJob] Sending email for: " + job.getName());
        conn.executeQuery("INSERT INTO email_sent (job, status) VALUES ('" + job.getId() + "', 'SENT')");
    }
}
