public class Certificate {
    public static void issue(Student student, Course course) {
        ConsoleHelper.divider();
        ConsoleHelper.print(" CERTIFICATE OF COMPLETION ");
        ConsoleHelper.print(" Student: " + student.getName());
        ConsoleHelper.print(" Course: " + course.getName());
        ConsoleHelper.print(" Grade: " + student.getGrade(course.getName()) + "/100");
        ConsoleHelper.print(" Issued: November 16, 2025");
        ConsoleHelper.divider();
    }
}