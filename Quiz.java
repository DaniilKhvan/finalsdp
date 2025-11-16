import java.util.*;

public class Quiz {
    private final String question;
    private final Map<String, Boolean> options;
    private final String correct;

    public Quiz(String question, Map<String, Boolean> options, String correct) {
        this.question = question; this.options = options; this.correct = correct;
    }

    public int take() {
        ConsoleHelper.print("\n QUESTION: " + question);
        var keys = new ArrayList<>(options.keySet());
        for (int i = 0; i < keys.size(); i++) {
            ConsoleHelper.print("  " + (i + 1) + ". " + keys.get(i));
        }
        int choice = ConsoleHelper.askInt("Answer (number):") - 1;
        return options.get(keys.get(choice)) ? 100 : 0;
    }
}