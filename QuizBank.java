import java.util.*;

public class QuizBank {
    private static final Map<String, List<Quiz>> questions = new HashMap<>();

    static {
        // JAVA COURSE
        questions.put("Java", List.of(
                new Quiz("What is JVM?", Map.of("Java Virtual Machine", true, "Java Visual Machine", false), "Java Virtual Machine"),
                new Quiz("Which is not a Java feature?", Map.of("Dynamic", false, "Platform Independent", true), "Dynamic"),
                new Quiz("String is mutable?", Map.of("Yes", false, "No", true), "No"),
                new Quiz("Default value of int?", Map.of("0", true, "null", false), "0"),
                new Quiz("Can we override static method?", Map.of("Yes", false, "No", true), "No"),
                new Quiz("What is final keyword?", Map.of("Cannot be changed", true, "Can be changed", false), "Cannot be changed"),
                new Quiz("ArrayList is thread-safe?", Map.of("Yes", false, "No", true), "No"),
                new Quiz("What is encapsulation?", Map.of("Data hiding", true, "Code hiding", false), "Data hiding"),
                new Quiz("Interface can have constructor?", Map.of("Yes", false, "No", true), "No"),
                new Quiz("What is polymorphism?", Map.of("Many forms", true, "One form", false), "Many forms")
        ));

        // PYTHON COURSE
        questions.put("Python", List.of(
                new Quiz("Python is compiled?", Map.of("Yes", false, "No", true), "No"),
                new Quiz("Indentation in Python is?", Map.of("Optional", false, "Mandatory", true), "Mandatory"),
                new Quiz("List is mutable?", Map.of("Yes", true, "No", false), "Yes"),
                new Quiz("What is PIP?", Map.of("Package manager", true, "IDE", false), "Package manager"),
                new Quiz("Which is not a Python data type?", Map.of("List", false, "Array", true), "Array"),
                new Quiz("How to create function?", Map.of("def", true, "function", false), "def"),
                new Quiz("Lambda is?", Map.of("Anonymous function", true, "Named function", false), "Anonymous function"),
                new Quiz("Global variable keyword?", Map.of("global", true, "var", false), "global"),
                new Quiz("File open mode for read?", Map.of("r", true, "w", false), "r"),
                new Quiz("What is __init__?", Map.of("Constructor", true, "Destructor", false), "Constructor")
        ));

        // C# COURSE
        questions.put("C#", List.of(
                new Quiz("C# is case-sensitive?", Map.of("Yes", true, "No", false), "Yes"),
                new Quiz("Namespace keyword?", Map.of("namespace", true, "package", false), "namespace"),
                new Quiz("Main method return type?", Map.of("void", true, "int", false), "void"),
                new Quiz("What is LINQ?", Map.of("Query language", true, "Loop", false), "Query language"),
                new Quiz("Can struct have methods?", Map.of("Yes", true, "No", false), "Yes"),
                new Quiz("async/await is for?", Map.of("Asynchronous", true, "Synchronous", false), "Asynchronous"),
                new Quiz("What is garbage collector?", Map.of("Memory management", true, "CPU management", false), "Memory management"),
                new Quiz("Interface methods are?", Map.of("Abstract", true, "Concrete", false), "Abstract"),
                new Quiz("What is delegate?", Map.of("Function pointer", true, "Variable", false), "Function pointer"),
                new Quiz("var keyword means?", Map.of("Implicit typing", true, "Explicit typing", false), "Implicit typing")
        ));
    }

    public static List<Quiz> getQuestions(String course) {
        return questions.getOrDefault(course, List.of());
    }
}