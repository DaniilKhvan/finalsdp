import java.util.*;

public class GradeNotifier {
    private final List<GradeObserver> observers = new ArrayList<>();

    public void subscribe(GradeObserver observer) { observers.add(observer); }
    public void notify(String course, int grade) {
        String msg = "Grade for '" + course + "': " + grade + "/100";
        observers.forEach(o -> o.update(msg));
    }
}

@FunctionalInterface
interface GradeObserver { void update(String message); }