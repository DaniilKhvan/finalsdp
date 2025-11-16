public class Main {
    public static void main(String[] args) {
        ConsoleHelper.print("\n SAITIK LMS – IT LEARNING PLATFORM \n");
        String name = ConsoleHelper.ask("Your name:");
        Student student = new Student(name);
        new StudentPortal().start(student);
    }
}