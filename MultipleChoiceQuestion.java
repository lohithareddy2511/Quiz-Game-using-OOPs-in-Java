package quiz;

import java.util.List;

public class MultipleChoiceQuestion extends Question {
    private final List<String> options;  // A, B, C, D...
    private final char correctOption;    // 'A', 'B', 'C', 'D'

    public MultipleChoiceQuestion(String prompt, int points, List<String> options, char correctOption) {
        super(prompt, points);
        this.options = options;
        this.correctOption = Character.toUpperCase(correctOption);
    }

    @Override
    public void display() {
        System.out.println(getPrompt());
        char label = 'A';
        for (String opt : options) {
            System.out.println("  " + label + ") " + opt);
            label++;
        }
        System.out.print("Your answer (A/B/C/D): ");
    }

    @Override
    public boolean checkAnswer(String answer) {
        if (answer == null || answer.isBlank()) return false;
        return Character.toUpperCase(answer.trim().charAt(0)) == correctOption;
    }
}
