package utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.Map;

public class RunTimeData {
    private static final Logger LOG = LoggerFactory.getLogger(RunTimeData.class);

    // ThreadLocal map: Each thread has its own Map<String, Object>
    private static final ThreadLocal<Map<String, Object>> runTimeData = ThreadLocal.withInitial(HashMap::new);

    public static void setData(String key, Object value) {
        runTimeData.get().put(key, value);
    }

    @SuppressWarnings("unchecked")
    public static <T> T getData(String key, Class<T> type) {
        Object value = runTimeData.get().get(key);
        if (value == null) {
            return null;
        }
        return (T) value;
    }

    public static void clearData() {
        Map<String, Object> data = runTimeData.get();
        LOG.info("Clearing runtime data : {}", data);
        data.clear();
        runTimeData.remove(); // remove ThreadLocal to avoid leaks
    }
}
