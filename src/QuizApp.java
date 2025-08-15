import java.util.*;

public class QuizApp {
    private static List<QuizQuestion> questions = QuestionsData.getQuestions();
    private static int score = 0;
    private static int correctCount = 0;
    private static int wrongCount = 0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<QuizQuestion> pool = new ArrayList<>(questions);
        if (pool.isEmpty()) {
            System.out.println("No questions available.");
            return;
        }
        Random rand = new Random();
        int qNum = 1;
        boolean quit = false;
        // Start with a random question, then continue with non-repeating randoms
        while (!quit && !pool.isEmpty()) {
            int idx = rand.nextInt(pool.size());
            QuizQuestion q = pool.remove(idx);
            quit = askQuestion(qNum, q, sc);
            if (!quit && pool.isEmpty()) {
                // If user didn't quit but no questions left, show message
                System.out.println("No more questions left!");
            }
            qNum++;
        }
        showResults();
    }

    private static boolean askQuestion(int number, QuizQuestion question, Scanner sc) {
        // Shuffle options and track correct answer index
        List<String> originalOptions = question.getOptions();
        List<String> shuffledOptions = new ArrayList<>(originalOptions);
        Collections.shuffle(shuffledOptions);
        int newCorrectIndex = shuffledOptions.indexOf(originalOptions.get(question.getCorrectOptionIndex()));

    String scoreStr = String.format("Score: %d", score);
    // Print a blank line before the question
    System.out.println();
    // Print question number, question, and right-aligned score
    System.out.print("Q" + number + ": " + question.getQuestion());
        int pad = 60 - (question.getQuestion().length() + 5); // 5 for 'Qn: '
        if (pad > 0) {
            for (int i = 0; i < pad / 8; i++) System.out.print("\t");
            for (int i = 0; i < pad % 8; i++) System.out.print(" ");
        } else {
            System.out.print("\t\t\t");
        }
        System.out.println(scoreStr);
        System.out.println(); // Add a blank line after the question
        for (int i = 0; i < shuffledOptions.size(); i++) {
            System.out.println((i + 1) + ") " + shuffledOptions.get(i));
        }
        System.out.println(); // Add a blank line after the last option

        int userAnswer = -1;
        while (true) {
            System.out.print("Your answer: ");
            String input = sc.nextLine();
            if (input.length() == 1 && input.charAt(0) >= '1' && input.charAt(0) <= '4') {
                userAnswer = input.charAt(0) - '0';
                break;
            } else {
                System.out.println("Please enter 1, 2, 3, or 4.");
            }
        }

        boolean correct = (userAnswer - 1 == newCorrectIndex);
        if (correct) {
            System.out.println("\nCorrect!\n");
            score += 10;
            correctCount++;
            System.out.println("Did you know? " + question.getFunFact() + "\n");
        } else {
            System.out.println("\nOops! The correct answer was: " + shuffledOptions.get(newCorrectIndex) + "\n");
            System.out.println("Did you know? " + question.getFunFact() + "\n");
            score -= 10;
            wrongCount++;
        }
        while (true) {
            System.out.print("Press 'n' and Enter for next, or 'q' and Enter to quit: ");
            String next = sc.nextLine().trim();
            if (next.equalsIgnoreCase("q")) {
                return true; // quit
            } else if (next.equalsIgnoreCase("n")) {
                break;
            } else {
                System.out.println("Please press 'n' and Enter for next, or 'q' and Enter to quit.");
            }
        }
        return false;
    }

    private static void showResults() {
    System.out.println();
    System.out.println("Quiz Results:\n");
    System.out.println("Total score: " + score);
    System.out.println("(Correct answers: " + correctCount + " | Wrong answers: " + wrongCount + ")");
    System.out.println("\nThanks for playing!");
    }
}
