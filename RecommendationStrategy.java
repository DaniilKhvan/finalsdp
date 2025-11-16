public interface RecommendationStrategy {
    String recommend(Student student);
}

class BeginnerStrategy implements RecommendationStrategy {
    public String recommend(Student student) { return "Java Fundamentals"; }
}

class IntermediateStrategy implements RecommendationStrategy {
    public String recommend(Student student) {
        return student.getCompleted().contains("Java") ? "Spring Boot" : "Python Basics";
    }
}

class AdvancedStrategy implements RecommendationStrategy {
    public String recommend(Student student) {
        return student.getCompleted().stream().anyMatch(c -> c.contains("Spring"))
                ? "DevOps & Kubernetes" : "Microservices";
    }
}