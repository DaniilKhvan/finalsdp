import java.util.List;

public class StudentPortal {
    private final GradeNotifier notifier = new GradeNotifier();

    public void start(Student student) {
        ConsoleHelper.print(" Welcome, " + student.getName() + "!");
        while (true) {
            menu();
            int choice = ConsoleHelper.askInt("Option:");
            if (choice == 4) break;
            process(choice, student);
        }
        ConsoleHelper.print(" Goodbye!");
    }

    private void menu() {
        ConsoleHelper.divider();
        ConsoleHelper.print("1. Create Course");
        ConsoleHelper.print("2. Take Quiz");
        ConsoleHelper.print("3. Recommendation");
        ConsoleHelper.print("4. Exit");
    }

    private void process(int choice, Student student) {
        switch (choice) {
            case 1 -> createCourse(student);
            case 2 -> takeQuiz(student);
            case 3 -> recommend(student);
            default -> ConsoleHelper.printError("Invalid!");
        }
    }

    private void createCourse(Student student) {
        ConsoleHelper.print("Available courses:");
        ConsoleHelper.print("1. Java");
        ConsoleHelper.print("2. Python");
        ConsoleHelper.print("3. C#");
        int choice = ConsoleHelper.askInt("Choose course (1-3):");

        String courseName = switch (choice) {
            case 1 -> "Java";
            case 2 -> "Python";
            case 3 -> "C#";
            default -> { ConsoleHelper.printError("Invalid!"); yield ""; }
        };

        if (courseName.isEmpty()) return;

        Course course = new CourseBuilder()
                .setName(courseName + " Fundamentals")
                .setModule("Core concepts, syntax, OOP")
                .setQuizTopic(courseName)
                .setDurationHours(40)
                .build();

        ConsoleHelper.print(" Enrolled: " + course.getInfo());
        new VideoPath(new OnlineDelivery()).start(course.getName(), "Full video lessons");
        student.enroll(course.getName());
        notifier.subscribe(ConsoleHelper::print);
    }

    private void takeQuiz(Student student) {
        if (student.getEnrolled().isEmpty()) {
            ConsoleHelper.printError("Enroll first!");
            return;
        }

        String course = student.getEnrolled().get(student.getEnrolled().size() - 1);
        String topic = course.split(" ")[0]; // Java, Python, C#

        List<Quiz> quizList = QuizBank.getQuestions(topic);
        if (quizList.isEmpty()) {
            ConsoleHelper.printError("No questions for " + topic);
            return;
        }

        int score = 0;
        int total = quizList.size() * 10;

        ConsoleHelper.print("\n Starting 10-question test for " + course + "\n");
        for (int i = 0; i < quizList.size(); i++) {
            ConsoleHelper.print("Question " + (i + 1) + "/10");
            score += quizList.get(i).take();
            ConsoleHelper.divider();
        }

        int finalScore = (score * 100) / total;
        student.complete(course, finalScore);
        notifier.notify(course, finalScore);

        if (finalScore >= 70) {
            Certificate.issue(student, new Course(course, "", "", 0));
            ConsoleHelper.print(" Congratulations! You passed!");
        } else {
            ConsoleHelper.print(" Failed. Score: " + finalScore + "/100. Need 70+.");
            ConsoleHelper.print(" You can retake the test.");
        }
    }

    private void recommend(Student student) {
        RecommendationStrategy strategy = switch (student.getTotalEnrolled()) {
            case 0 -> new BeginnerStrategy();
            case 1, 2 -> new IntermediateStrategy();
            default -> new AdvancedStrategy();
        };
        ConsoleHelper.print(" Next: " + strategy.recommend(student));
    }
}