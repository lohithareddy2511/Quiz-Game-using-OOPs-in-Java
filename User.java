package quiz;

public class User {
    private final String username;
    private int highScore;

    public User(String username) {
        this.username = username;
        this.highScore = 0;
    }

    public String getUsername() { return username; }

    public int getHighScore() { return highScore; }

    public void updateHighScore(int score) {
        if (score > this.highScore) this.highScore = score;
    }
}

