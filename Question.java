package quiz;

public abstract class Question {
    private final String prompt;     // Encapsulation
    private final int points;

    protected Question(String prompt, int points) {
        this.prompt = prompt;
        this.points = points;
    }

    public String getPrompt() { return prompt; }
    public int getPoints() { return points; }

    public abstract void display();         // Polymorphic display
    public abstract boolean checkAnswer(String answer); // Polymorphic evaluation
}
