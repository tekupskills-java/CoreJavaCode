package FlowControlStatements;

public class SwitchCaseUsingString {
    public static void main(String[] args) {
        String role = "admin";

        switch (role) {
            case "admin":
                System.out.println("Full access granted.");
                break;
            case "editor":
                System.out.println("Edit access granted.");
                break;
            default:
                System.out.println("Read-only access.");
        }
    }
}
