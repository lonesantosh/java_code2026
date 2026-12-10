package interview;

import java.util.HashMap;
import java.util.Map;

public class NotificationService {

    private final int deduplicationWindow;
    private final Map<String, Long> lastSentTime;

    public NotificationService(int deduplicationWindow) {
        this.deduplicationWindow = deduplicationWindow;
        this.lastSentTime = new HashMap<>();
    }
    public boolean shouldSend(String notificationId, long timestampInSeconds) {
        if (!lastSentTime.containsKey(notificationId)) {
            lastSentTime.put(notificationId, timestampInSeconds);
            return true;
        }
        long previousTime = lastSentTime.get(notificationId);
        if (timestampInSeconds - previousTime >= deduplicationWindow) {
            lastSentTime.put(notificationId, timestampInSeconds);
            return true;
        }
        return false;
}
    static void main(String[] args) throws Exception{
        NotificationService service = new NotificationService(10);

        System.out.println(service.shouldSend("A", 100)); // true
        System.out.println(service.shouldSend("A", 105)); // false
        System.out.println(service.shouldSend("A", 109)); // false
        System.out.println(service.shouldSend("A", 110)); // true
        System.out.println(service.shouldSend("A", 115)); // false
        System.out.println(service.shouldSend("B", 115)); // true because B is different notification ID
        System.out.println(service.shouldSend("A", 120)); // true
    }
}
