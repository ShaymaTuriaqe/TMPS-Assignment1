package executor;

import connections.Connection;
import connections.ConnectionPool;
import job.Job;
import model.User;

public class JobExecutorProxy {

    private final JobExecutor realExecutor;
    private final ConnectionPool pool;

    public JobExecutorProxy(JobExecutor executor, ConnectionPool pool) {
        this.realExecutor = executor;
        this.pool = pool;
    }

    public void execute(Job job) {

        User user = job.getRequestedBy();
        if (user == null || !user.hasPermission(job.getType())) {
            System.out.println("User " + (user == null ? "unknown" : user.getName()) +
                    " does not have permission for job " + job.getType());
            return;
        }

        System.out.println("[Proxy] Starting job " + job.getName() + " for user " + user.getName());
        long start = System.currentTimeMillis();

        Connection conn = pool.acquire();
        try {
            realExecutor.execute(job, conn);
        } finally {
            pool.release(conn);
            long end = System.currentTimeMillis();
            System.out.println("[Proxy] Finished job " + job.getName() + " in " + (end - start) + "ms");
        }
    }
}
