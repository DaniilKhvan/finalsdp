import java.util.*;

public class LegacyQuizAdapter {
    private static class LegacySystem {
        void run(String topic) { System.out.println(" [LEGACY] Quiz: " + topic); }
    }
    private final LegacySystem legacy = new LegacySystem();

    public Quiz adapt(String topic) {
        legacy.run(topic);
        var opts = new LinkedHashMap<String, Boolean>();
        opts.put("Yes", true); opts.put("No", false);
        return new Quiz("Legacy question?", opts, "Yes");
    }
}