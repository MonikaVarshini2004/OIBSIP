package onlineexam;

public class Question {

    private String questionText;
    private String[] options;
    private int correctAnswer;

    // Constructor
    public Question(String questionText, String[] options, int correctAnswer) {

        this.questionText = questionText;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }

    // Get question
    public String getQuestionText() {
        return questionText;
    }

    // Get options
    public String[] getOptions() {
        return options;
    }

    // Get correct answer
    public int getCorrectAnswer() {
        return correctAnswer;
    }
}
