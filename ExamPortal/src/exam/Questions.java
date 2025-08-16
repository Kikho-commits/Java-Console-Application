package exam;

class Question {
    String questionText;
    String[] options;
    int correctAnswer; // index 1-4

    Question(String questionText, String[] options, int correctAnswer) {
        this.questionText = questionText;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }
}