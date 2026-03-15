package analytics;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AttemptHistory implements Serializable {
    private static final long serialVersionUID = 1L;

    private final List<PerformanceRecord> records = new ArrayList<PerformanceRecord>();

    public synchronized void addRecord(PerformanceRecord record) {
        if (record != null) {
            records.add(record);
        }
    }

    public synchronized List<PerformanceRecord> getAllRecords() {
        return Collections.unmodifiableList(new ArrayList<PerformanceRecord>(records));
    }

    public synchronized int size() {
        return records.size();
    }
}
