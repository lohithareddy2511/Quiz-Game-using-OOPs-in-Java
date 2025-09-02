package quiz;

public class TrueFalseQuestion extends Question {
    private final boolean correct;

    public TrueFalseQuestion(String prompt, int points, boolean correct) {
        super(prompt, points);
        this.correct = correct;
    }

    @Override
    public void display() {
        System.out.println(getPrompt() + " (true/false)");
        System.out.print("Your answer: ");
    }

    @Override
    public boolean checkAnswer(String answer) {
        if (answer == null) return false;
        String a = answer.trim().toLowerCase();
        if (!(a.equals("true") || a.equals("false"))) return false;
        return Boolean.parseBoolean(a) == correct;
    }
}
