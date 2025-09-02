package quiz;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Quiz {
    private final String title;
    private final List<Question> questions = new ArrayList<>();

    public Quiz(String title) {
        this.title = title;
    }

    public String getTitle() { return title; }
    public List<Question> getQuestions() { return Collections.unmodifiableList(questions); }

    public void addQuestion(Question q) {
        if (q != null) questions.add(q);
    }

    public int totalPoints() {
        return questions.stream().mapToInt(Question::getPoints).sum();
    }
}
