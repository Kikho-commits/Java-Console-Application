package exam;
import java.util.Scanner;

public class ExamPortal {
    public static void main(String[] args) {
        ExamService service = new ExamService();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("=== Welcome to Exam Portal ===");
            User user = service.login();
            if (user != null) {
                if (user.isAdmin) {
                    service.adminMenu();
                } else {
                    service.studentMenu(user);
                }
            }
        }
    }
}