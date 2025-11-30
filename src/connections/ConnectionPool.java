package connections;

import java.util.ArrayList;
import java.util.List;

public class ConnectionPool {
    private final int MAX = 10;
    private final List<Connection> available = new ArrayList<>();
    private final List<Connection> inUse = new ArrayList<>();
    private int counter = 0;

    public synchronized Connection acquire() {
        if (!available.isEmpty()) {
            Connection c = available.remove(0);
            inUse.add(c);
            return c;
        }

        if (counter < MAX) {
            counter++;
            Connection c = new Connection("Conn-" + counter);
            inUse.add(c);
            return c;
        }

        System.out.println("No connections available, please wait.");
        return null;
    }

    public synchronized void release(Connection c) {
        if (c != null) {
            inUse.remove(c);
            available.add(c);
        }
    }
}
