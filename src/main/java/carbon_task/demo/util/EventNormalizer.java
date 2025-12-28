package carbon_task.demo.util;

import org.json.JSONObject;
import carbon_task.demo.model.NormalizedEvent;

public class EventNormalizer {

    public static NormalizedEvent normalize(String rawJson) {

        // 🔥 THIS LINE WAS YOUR BUG
        JSONObject obj = new JSONObject(rawJson);

        NormalizedEvent e = new NormalizedEvent();

        // Client id
        e.setClientId(obj.optString("source", "unknown"));

        // Payload may be missing or malformed
        JSONObject payload = obj.optJSONObject("payload");
        if (payload == null) payload = new JSONObject();

        // Metric
        e.setMetric(payload.optString("metric", "unknown"));

        // Amount (string, number, missing → safe)
        int amount = 0;
        try {
            Object amt = payload.opt("amount");
            if (amt != null) {
                amount = Integer.parseInt(amt.toString());
            }
        } catch (Exception ignored) {}
        e.setAmount(amount);

        // Timestamp
        String ts = payload.optString("timestamp", null);
        e.setTimestamp(DateParser.parse(ts));

        return e;
    }
}



