package carbon_task.demo.util;

import carbon_task.demo.model.NormalizedEvent;

public class FingerprintUtil {

    public static String generate(NormalizedEvent e) {
        String data = e.getClientId() + e.getMetric() + e.getAmount() + e.getTimestamp();
        return DigestUtils.sha256Hex(data.getBytes());
    }
}

