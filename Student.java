import java.util.*;

public class Student {
    private final String name;
    private final List<String> enrolled = new ArrayList<>();
    private final List<String> completed = new ArrayList<>();
    private final Map<String, Integer> grades = new HashMap<>();

    public Student(String name) { this.name = name; }

    public String getName() { return name; }
    public void enroll(String course) { if (!enrolled.contains(course)) enrolled.add(course); }
    public void complete(String course, int grade) {
        if (enrolled.contains(course) && !completed.contains(course)) {
            completed.add(course);
            grades.put(course, grade);
        }
    }
    public boolean hasPassed(String course) { return grades.getOrDefault(course, 0) >= 70; }
    public List<String> getEnrolled() { return new ArrayList<>(enrolled); }
    public List<String> getCompleted() { return new ArrayList<>(completed); }
    public int getGrade(String course) { return grades.getOrDefault(course, 0); }
    public int getTotalEnrolled() { return enrolled.size(); }
}