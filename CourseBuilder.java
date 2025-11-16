public class CourseBuilder {
    private String name = "", module = "", quizTopic = ""; private int durationHours = 0;

    public CourseBuilder setName(String name) { this.name = name; return this; }
    public CourseBuilder setModule(String module) { this.module = module; return this; }
    public CourseBuilder setQuizTopic(String quizTopic) { this.quizTopic = quizTopic; return this; }
    public CourseBuilder setDurationHours(int hours) { this.durationHours = hours; return this; }

    public Course build() {
        if (name.isEmpty() || module.isEmpty()) throw new IllegalStateException("Name and module required!");
        return new Course(name, module, quizTopic, durationHours);
    }
}