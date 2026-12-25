package FlowControlStatements;

public class ExamResults {
  /*  marks < 35            ==> fail
    marks > 35            ==> pass
    marks > 35 && < 50    ==> second class
    marks > 50 && < 60    ==> higher second
    marks > 60 && < 75    ==> first class
    marks > 75 && < 90    ==> first class with distinction
            marks > 90 && < 100   ==> merit*/

    public static void main(String[] args) {

        int marks = 89;

        if(marks < 35){
            System.out.println("you failed in exam, try next year");
        } else if (marks >= 35 && marks <= 50) {
            System.out.println("you passed in second class");
        } else if (marks > 50 && marks <= 60) {
            System.out.println("you passed in higher second class");
        } else if (marks > 60 && marks <= 75) {
            System.out.println("you passed in first class");
        } else if (marks > 75 && marks <= 90) {
            System.out.println("you passed in first class with distinction ");
        } else if (marks > 90 && marks <= 100) {
            System.out.println("you passed in Merit");
        } else {
            System.out.println("please enter valid marks");
        }
    }
}
