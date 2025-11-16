interface DeliveryMode {
    void deliver(String course, String content);
}

class OnlineDelivery implements DeliveryMode {
    public void deliver(String course, String content) {
        System.out.println(" [ONLINE] " + course);
        System.out.println(" Preview: " + content.substring(0, Math.min(50, content.length())) + "...");
    }
}

class OfflineDelivery implements DeliveryMode {
    public void deliver(String course, String content) {
        System.out.println(" [OFFLINE] " + course + ".pdf");
        System.out.println(" Full: " + content);
    }
}

abstract class LearningPath {
    protected DeliveryMode mode;
    protected LearningPath(DeliveryMode mode) { this.mode = mode; }
    abstract void start(String course, String content);
}

class VideoPath extends LearningPath {
    public VideoPath(DeliveryMode mode) { super(mode); }
    void start(String course, String content) { mode.deliver(course, "Video: " + content); }
}