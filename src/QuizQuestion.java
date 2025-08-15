import java.util.List;

public class QuizQuestion {
    private String question;
    private List<String> options;
    private int correctOptionIndex;
    private String funFact;

    public QuizQuestion(String question, List<String> options, int correctOptionIndex, String funFact) {
        this.question = question;
        this.options = options;
        this.correctOptionIndex = correctOptionIndex;
        this.funFact = funFact;
    }

    public String getQuestion() {
        return question;
    }

    public List<String> getOptions() {
        return options;
    }

    public int getCorrectOptionIndex() {
        return correctOptionIndex;
    }

    public String getFunFact() {
        return funFact;
    }
}
