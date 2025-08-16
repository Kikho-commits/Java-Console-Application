package exam;
import java.util.*;

class ExamService {
    private List<User> users = new ArrayList<>();
    private List<Question> questions = new ArrayList<>();
    private Map<String, Integer> results = new HashMap<>();
    private Scanner sc = new Scanner(System.in);

    ExamService() {
        // Default users
        users.add(new User("admin", "admin123", true));
        users.add(new User("student", "stud123", false));

        // Default questions
        questions.add(new Question("What is the capital of India?",
                new String[]{"Mumbai", "Delhi", "Kolkata", "Chennai"}, 2));
        questions.add(new Question("2 + 2 = ?",
                new String[]{"3", "4", "5", "6"}, 2));
    }

    public User login() {
        System.out.print("Enter username: ");
        String uname = sc.nextLine();
        System.out.print("Enter password: ");
        String pass = sc.nextLine();

        for (User u : users) {
            if (u.username.equals(uname) && u.password.equals(pass)) {
                System.out.println("✅ Login successful!\n");
                return u;
            }
        }
        System.out.println("❌ Invalid credentials!\n");
        return null;
    }

    public void studentMenu(User student) {
        System.out.println("--- Student Menu ---");
        System.out.println("1. Take Exam");
        System.out.println("2. View Result");
        System.out.println("3. Logout");

        int choice = sc.nextInt();
        sc.nextLine();
        switch (choice) {
            case 1 -> takeExam(student);
            case 2 -> viewResult(student.username);
            case 3 -> System.out.println("Logging out...");
            default -> System.out.println("Invalid choice");
        }
    }

    public void adminMenu() {
        System.out.println("--- Admin Menu ---");
        System.out.println("1. Add Question");
        System.out.println("2. View All Questions");
        System.out.println("3. View Results");
        System.out.println("4. Logout");

        int choice = sc.nextInt();
        sc.nextLine();
        switch (choice) {
            case 1 -> addQuestion();
            case 2 -> viewQuestions();
            case 3 -> viewAllResults();
            case 4 -> System.out.println("Logging out...");
            default -> System.out.println("Invalid choice");
        }
    }

    private void takeExam(User student) {
        int score = 0;
        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            System.out.println("\nQ" + (i + 1) + ": " + q.questionText);
            for (int j = 0; j < q.options.length; j++) {
                System.out.println((j + 1) + ". " + q.options[j]);
            }
            System.out.print("Your answer: ");
            int ans = sc.nextInt();
            if (ans == q.correctAnswer) {
                score++;
            }
        }
        results.put(student.username, score);
        System.out.println("\n✅ Exam finished! Your score: " + score + "/" + questions.size());
    }

    private void viewResult(String username) {
        if (results.containsKey(username)) {
            System.out.println("Your score: " + results.get(username));
        } else {
            System.out.println("You haven’t taken any exam yet!");
        }
    }

    private void addQuestion() {
        System.out.print("Enter question: ");
        String qText = sc.nextLine();

        String[] opts = new String[4];
        for (int i = 0; i < 4; i++) {
            System.out.print("Enter option " + (i + 1) + ": ");
            opts[i] = sc.nextLine();
        }
        System.out.print("Enter correct option (1-4): ");
        int correct = sc.nextInt();
        sc.nextLine();

        questions.add(new Question(qText, opts, correct));
        System.out.println("✅ Question added successfully!");
    }

    private void viewQuestions() {
        int i = 1;
        for (Question q : questions) {
            System.out.println("\nQ" + i++ + ": " + q.questionText);
            for (int j = 0; j < q.options.length; j++) {
                System.out.println((j + 1) + ". " + q.options[j]);
            }
        }
    }

    private void viewAllResults() {
        if (results.isEmpty()) {
            System.out.println("No results yet!");
        } else {
            results.forEach((user, score) ->
                    System.out.println(user + " scored: " + score));
        }
    }
}
