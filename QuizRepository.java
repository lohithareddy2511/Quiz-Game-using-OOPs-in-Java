package quiz;

import java.util.List;

public class QuizRepository {
    public static Quiz sampleJavaBasicsQuiz() {
        Quiz quiz = new Quiz("Java Basics & OOP Mixed");

        quiz.addQuestion(
            new MultipleChoiceQuestion(
                "Which access modifier makes members visible only within the same package?",
                5,
                List.of("public", "private", "protected", "default (package-private)"),
                'D'
            )
        );

        quiz.addQuestion(
            new TrueFalseQuestion(
                "In Java, a class can extend multiple classes.",
                5,
                false
            )
        );

        quiz.addQuestion(
            new FillInTheBlankQuestion(
                "Keyword used to prevent method overriding is ________.",
                5,
                "final"
            )
        );

        quiz.addQuestion(
            new MultipleChoiceQuestion(
                "Which interface is best for LIFO behavior?",
                5,
                List.of("Queue", "Deque", "Set", "Map"),
                'B'
            )
        );

        quiz.addQuestion(
            new FillInTheBlankQuestion(
                "The parent of all Java classes is ________.",
                5,
                "object"
            )
        );

        return quiz;
    }
}
