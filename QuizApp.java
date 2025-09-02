package quiz;

import java.util.Scanner;

public class QuizApp {
    private final AuthService authService = new AuthService();
    private final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        new QuizApp().run();
    }

    private void run() {
        System.out.println("==== Welcome to the Java Quiz App ====");
        User user = authFlow();
        if (user == null) {
            System.out.println("Goodbye!");
            return;
        }

        boolean keepGoing = true;
        while (keepGoing) {
            System.out.println("\nHello, " + user.getUsername() + "! High Score: " + user.getHighScore());
            System.out.println("1) Take Sample Quiz");
            System.out.println("2) Show High Score");
            System.out.println("3) Logout");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    takeQuiz(user, QuizRepository.sampleJavaBasicsQuiz());
                    break;
                case "2":
                    System.out.println("Your high score: " + user.getHighScore());
                    break;
                case "3":
                    keepGoing = false;
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
        System.out.println("Logged out. Bye!");
    }

    private User authFlow() {
        while (true) {
            System.out.println("\n1) Login  2) Register  3) Exit");
            System.out.print("Select: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    return doLogin();
                case "2":
                    doRegister();
                    break;
                case "3":
                    return null;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private User doLogin() {
        System.out.print("Username: ");
        String u = scanner.nextLine().trim();
        System.out.print("Password: ");
        String p = scanner.nextLine().trim();
        User user = authService.login(u, p);
        if (user == null) {
            System.out.println("Invalid credentials.");
        } else {
            System.out.println("Login successful.");
        }
        return user;
    }

    private void doRegister() {
        System.out.print("Choose username: ");
        String u = scanner.nextLine().trim();
        System.out.print("Choose password: ");
        String p = scanner.nextLine().trim();
        if (authService.register(u, p)) {
            System.out.println("Registration successful. You can login now.");
        } else {
            System.out.println("Registration failed (username may exist or inputs invalid).");
        }
    }

    private void takeQuiz(User user, Quiz quiz) {
        System.out.println("\n=== " + quiz.getTitle() + " ===");
        int score = 0;

        int qNum = 1;
        for (Question q : quiz.getQuestions()) {
            System.out.println("\nQ" + qNum++ + ":");
            q.display();
            String ans = scanner.nextLine();
            boolean correct = q.checkAnswer(ans);
            if (correct) {
                score += q.getPoints();
                System.out.println("Correct! (+" + q.getPoints() + ")");
            } else {
                System.out.println("Incorrect.");
            }
        }

        int total = quiz.totalPoints();
        System.out.println("\nYour Score: " + score + " / " + total);
        user.updateHighScore(score);
        gradeMessage(score, total);
    }

    private void gradeMessage(int score, int total) {
        double pct = (total == 0) ? 0 : (score * 100.0 / total);
        System.out.printf("Percentage: %.2f%%\n", pct);
        if (pct >= 90) System.out.println("Grade: A");
        else if (pct >= 75) System.out.println("Grade: B");
        else if (pct >= 60) System.out.println("Grade: C");
        else System.out.println("Grade: D — keep practicing!");
    }
}
