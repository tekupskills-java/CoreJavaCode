package FlowControlStatements;

import java.util.Scanner;

public class AssessmentCheck {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int score = scanner.nextInt();
        scanner.close();

        if (score < 0 || score > 100) {
            System.out.println("Invalid Input");
        } else if (score >= 90) {
            System.out.println("Grade: A");
        } else if (score >= 75) {
            System.out.println("Grade: B");
        } else if (score >= 50) {
            System.out.println("Grade: C");
        } else {
            System.out.println("Fail");
        }
    }
}

