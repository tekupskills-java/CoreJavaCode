package Operators;

public class LogicalOperatorsAssessment {

    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        int c = 10;

        // Question 1: Logical AND (&&) & Short-Circuiting
        boolean result1 = (a > b) && (++c > 10);   //false && true
        System.out.println("Q1 - result1: " + result1 + ", c: " + c);   //false

        // Question 2: Logical OR (||) & Short-Circuiting
        boolean result2 = (a == c) || (++b > 20);     //(10 == 11) || (21 > 20)  ===> true
        System.out.println("Q2 - result2: " + result2 + ", b: " + b);

        // Question 3: Logical NOT (!) & Operator Precedence
        // Note: '!' has higher precedence than '&&', which has higher precedence than '||'
        boolean result3 = !(a == b) && (b > c) || (a > b);
        System.out.println("Q3 - result3: " + result3);

        // Question 4: Combining Multiple Conditions (Real-world scenario)
        int age = 25;
        boolean hasLicense = true;
        boolean isSuspended = false;

        boolean canDrive = (age >= 18) && hasLicense && !isSuspended;
        System.out.println("Q4 - Eligible to drive: " + canDrive);
    }
}
