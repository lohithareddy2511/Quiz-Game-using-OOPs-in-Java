package quiz;

public class FillInTheBlankQuestion extends Question {
    private final String correctAnswer;

    public FillInTheBlankQuestion(String prompt, int points, String correctAnswer) {
        super(prompt, points);
        this.correctAnswer = correctAnswer.trim().toLowerCase();
    }

    @Override
    public void display() {
        System.out.println(getPrompt());
        System.out.print("Your answer: ");
    }

    @Override
    public boolean checkAnswer(String answer) {
        if (answer == null) return false;
        return answer.trim().toLowerCase().equals(correctAnswer);
    }
}
