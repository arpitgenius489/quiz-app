
# Online-Quiz-App

An interactive command-line quiz application written in Java. The app presents users with a series of randomly selected, non-repeating questions from a pool of 50, shuffles the answer options, and provides instant feedback, scoring, and fun facts after each question.

Designed for learning and entertainment, it features a user-friendly interface and flexible exit options.

## Features

- **Randomized Quiz Flow:** Each quiz session starts with a random question and continues with non-repeating, randomly selected questions from a pool of 50 popular questions.
- **Shuffled Options:** The answer options for each question are shuffled every time, ensuring the correct answer is always tracked.
- **Scoring System:** +10 points for each correct answer, -10 points for each wrong answer. The score is displayed after every question and in the final results.
- **Did You Know Facts:** After each question, a fun fact related to the answer is displayed to enhance learning.
- **Flexible Exit:** You can answer as many questions as you like. Enter 'q' and press Enter at any time to quit and see your results.
- **User-Friendly Interface:** Clear instructions, input validation, and a clean terminal UI with spacing for readability.

## Project Structure

```
quiz-app/
├── bin/                # Compiled .class files (ignored by git)
├── screenshots/        # Screenshots of the app features
├── src/                # Java source files
│   ├── QuizApp.java
│   ├── QuizQuestion.java
│   └── QuestionsData.java
├── .gitignore
└── README.md
```

## How to Run

1. **Ensure you have Java installed.**
	- You need Java JDK 8 or above. Check with `java -version` in your terminal.

2. **Clone or download this repository.**

3. **Open a terminal in the project root directory.**

4. **Compile the source files:**
	```sh
	javac -d bin src/*.java
	```

5. **Run the application:**
	```sh
	java -cp bin QuizApp
	```

6. **Play the quiz!**
	- Answer questions by entering 1, 2, 3, or 4 and pressing Enter.
	- After each question, enter 'n' and press Enter for the next question, or 'q' and Enter to quit and see your results.

## Screenshots

Below are screenshots demonstrating all features of the app:
<br><br>

![Question Example](screenshots/question.png)<br>
A sample question with shuffled answer options and score display.

![Correct Answer](screenshots/correct.png)<br>
Feedback for a correct answer.

![Wrong Answer](screenshots/wrong.png)<br>
Feedback for a wrong answer, showing the correct answer.

![Did You Know](screenshots/didyouknow.png)<br>
"Did you know?" fact displayed after each question to enhance learning.

![Quiz Results](screenshots/results.png)<br>
The final results screen showing your total score and answer summary.

![Complete Run](screenshots/complete-run.png)<br>
A full run of the quiz app, showing multiple questions, answers, and the final results in one session.