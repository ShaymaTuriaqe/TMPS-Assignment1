import connections.ConnectionPool;
import executor.*;
import job.Job;
import model.User;
import templates.*;

import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== TMPS Refactored App ===");

        ConnectionPool pool = new ConnectionPool();

        JobStrategyFactory strategyFactory = new JobStrategyFactory();
        JobExecutor realExecutor = new JobExecutor(strategyFactory);
        JobExecutorProxy proxy = new JobExecutorProxy(realExecutor, pool);

        JobTemplateRegistry registry = new JobTemplateRegistry();

        registry.addTemplate("MonthlyReport",
                new ReportJobTemplate("MonthlyReport", "format=PDF;brand=TaskMaster"));

        registry.addTemplate("MonthlyEmail",
                new EmailJobTemplate("MonthlyEmail", "format=PDF;all=true"));

        registry.addTemplate("DataJobSample",
                new DataProcessingJobTemplate("DataJobSample", "source=table1"));

        User alice = new User("alice", Arrays.asList("EMAIL", "REPORT", "DATA"));

        Job r = registry.getTemplate("MonthlyReport").cloneJob();
        r.setRequestedBy(alice);

        Job e = registry.getTemplate("MonthlyEmail").cloneJob();
        e.setRequestedBy(alice);

        Job d = registry.getTemplate("DataJobSample").cloneJob();
        d.setRequestedBy(alice);

        proxy.execute(r);
        proxy.execute(e);
        proxy.execute(d);
    }
}
