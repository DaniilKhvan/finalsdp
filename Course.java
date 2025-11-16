public class Course {
    private final String name, module, quizTopic;
    private final int durationHours;

    public Course(String name, String module, String quizTopic, int durationHours) {
        this.name = name; this.module = module; this.quizTopic = quizTopic; this.durationHours = durationHours;
    }

    public String getName() { return name; }
    public String getModule() { return module; }
    public String getQuizTopic() { return quizTopic; }
    public int getDurationHours() { return durationHours; }
    public String getInfo() { return String.format("%s | %s | Quiz: %s | %d hrs", name, module, quizTopic, durationHours); }
}