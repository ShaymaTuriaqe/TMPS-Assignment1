package executor;

import connections.Connection;
import job.Job;

public class ReportGenerationStrategy implements JobStrategy {

    @Override
    public void execute(Job job, Connection conn) {
        System.out.println("[ReportJob] Generating report: " + job.getName());
        conn.executeQuery("SELECT * FROM report_source WHERE report = '" + job.getName() + "'");
        conn.executeQuery("INSERT INTO generated_reports (job_id, path) VALUES ('" + job.getId() + "', '/reports/" + job.getId() + ".pdf')");
    }
}
