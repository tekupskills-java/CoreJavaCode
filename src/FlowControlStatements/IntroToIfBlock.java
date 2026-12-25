package FlowControlStatements;

public class IntroToIfBlock {

    public static void main(String[] args) {

        //voting age >= 18
        int age = 19;

        if(age >= 18) {
            System.out.println("you can vote and your age is "+age);
        }

        boolean isItGoingToRainToday = true;
        if(isItGoingToRainToday){
            System.out.println("carry umbrella with you ");
        }


    }
}
