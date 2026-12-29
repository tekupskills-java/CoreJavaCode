package FlowControlStatements;

public class SwitchCode {

    public static void main(String[] args) {
        //days of week  1-7  8 9 0 10 11
        int dayOfWeek = 6;

        switch (dayOfWeek) {
            case 1:
                System.out.println("Today is Sunday");
                break;
            case 2:
                System.out.println("Today is Monday");
                break;
            case 3:
                System.out.println("Today is Tuesday");
                break;
            case 4:
                System.out.println("Today is Wednesday");
                break;
            case 5:
                System.out.println("Today is Thursday");
                break;
            case 6:
                System.out.println("Today is Friday");
                break;
            case 7:
                System.out.println("Today is Saturday");
                break;
            default:
                System.out.println("Please enter valid day of week");
        }
    }
}
